package sv.edu.ues.fm.navegadorseguro;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/**
 * Pantalla de activación: se muestra antes de la pantalla de inicio cuando no hay una
 * licencia válida y vigente. También se abre desde "Ayuda y diagnóstico" para renovarla.
 */
public final class LicenciaActivity extends Activity {

    /** Abierta desde Ayuda para ver o reemplazar la licencia (la app ya está activada). */
    public static final String EXTRA_GESTION = "gestion";

    private static final int PEDIR_ARCHIVO = 41;
    private static final int TAMANO_MAXIMO = 64 * 1024;

    private View cajaEstado;
    private TextView tituloEstado;
    private TextView cuerpoEstado;
    private TextView titulo;
    private TextView intro;
    private Button botonArchivo;
    private Button botonPegar;
    private boolean activada;

    @Override
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_licencia);
        View raiz = findViewById(R.id.licenseRoot);
        if (Build.VERSION.SDK_INT >= 30) {
            raiz.setOnApplyWindowInsetsListener((v, insets) -> {
                android.graphics.Insets i = insets.getInsets(android.view.WindowInsets.Type.systemBars());
                v.setPadding(i.left, i.top, i.right, i.bottom);
                return insets;
            });
            raiz.requestApplyInsets();
        } else {
            raiz.setFitsSystemWindows(true);
        }
        cajaEstado = findViewById(R.id.licenseStatusBox);
        tituloEstado = findViewById(R.id.txtLicenseStatusTitle);
        cuerpoEstado = findViewById(R.id.txtLicenseStatusBody);
        titulo = findViewById(R.id.txtLicenseTitle);
        intro = findViewById(R.id.txtLicenseIntro);
        botonArchivo = findViewById(R.id.btnLoadLicenseFile);
        botonPegar = findViewById(R.id.btnPasteLicense);
        botonArchivo.setOnClickListener(v -> {
            if (activada) {
                continuar();
            } else {
                elegirArchivo();
            }
        });
        botonPegar.setOnClickListener(v -> {
            if (activada) {
                // La licencia actual sigue valiendo; si la nueva falla, se puede seguir con Continuar.
                elegirArchivo();
            } else {
                pedirCodigo();
            }
        });

        if (recibirCompartido(getIntent())) {
            return;
        }
        Licencia.Estado estado = Licencia.estado(this);
        boolean gestion = getIntent().getBooleanExtra(EXTRA_GESTION, false);
        if (estado.valida() && gestion) {
            mostrarActiva(estado.datos, "Licencia actual");
        } else if (estado.valida()) {
            continuar();
        } else {
            mostrarPedirLicencia(estado.problema);
        }
    }

    private void mostrarPedirLicencia(String problema) {
        titulo.setText("Licencia de uso");
        intro.setText("Para usar el Navegador Seguro activa la licencia que te enviaron.\n\nLo más fácil: abre el archivo de la licencia en WhatsApp o en el correo, toca Compartir y elige \"Navegador Seguro\". También puedes buscar el archivo o pegar su código aquí abajo.");
        botonArchivo.setText("Cargar archivo de licencia");
        botonPegar.setText("Pegar código de licencia");
        if (problema == null) {
            cajaEstado.setVisibility(View.GONE);
        } else {
            mostrarError("Licencia no válida", problema);
        }
    }

    private void mostrarError(String tituloTexto, String detalle) {
        cajaEstado.setBackgroundResource(R.drawable.license_status_error);
        tituloEstado.setTextColor(getColor(R.color.fmues_red));
        tituloEstado.setText(tituloTexto);
        cuerpoEstado.setText(detalle);
        cajaEstado.setVisibility(View.VISIBLE);
    }

    private void mostrarActiva(Licencia.Datos d, String tituloTexto) {
        activada = true;
        titulo.setText(tituloTexto);
        intro.setText("El Navegador Seguro está activado en este teléfono.");
        cajaEstado.setBackgroundResource(R.drawable.license_status_ok);
        tituloEstado.setTextColor(0xFF1B7F4B);
        tituloEstado.setText("✓  Licencia activa");
        cuerpoEstado.setText("Institución: " + d.institucion
                + "\nCorreo: " + d.correo
                + "\nVigencia: " + (d.vence == null ? "sin vencimiento" : "hasta el " + d.venceTexto()));
        cajaEstado.setVisibility(View.VISIBLE);
        botonArchivo.setText("Continuar");
        botonPegar.setText("Cargar otra licencia");
    }

    private void continuar() {
        if (getIntent().getBooleanExtra(EXTRA_GESTION, false)) {
            // Abierta desde Ayuda: la pantalla de inicio sigue debajo.
            finish();
            return;
        }
        // Sin CLEAR_TOP: si la app ya estaba abierta (por ejemplo con un examen en curso),
        // se trae al frente tal como estaba, sin cerrar nada.
        Intent i = new Intent(this, StartActivity.class);
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(i);
        finish();
    }

    private void elegirArchivo() {
        Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        i.addCategory(Intent.CATEGORY_OPENABLE);
        i.setType("*/*");
        try {
            startActivityForResult(i, PEDIR_ARCHIVO);
        } catch (Exception e) {
            mostrarError("No se pudo abrir el selector de archivos", "Usa la opción \"Pegar código de licencia\".");
        }
    }

    @Override
    protected void onActivityResult(int codigo, int resultado, Intent datos) {
        super.onActivityResult(codigo, resultado, datos);
        if (codigo != PEDIR_ARCHIVO || resultado != RESULT_OK || datos == null || datos.getData() == null) {
            return;
        }
        String texto;
        try {
            texto = leer(datos.getData());
        } catch (Exception e) {
            mostrarError("No se pudo leer el archivo", "Comprueba que sea el archivo .safelicense completo.");
            return;
        }
        activar(texto);
    }

    private String leer(Uri uri) throws Exception {
        try (InputStream in = getContentResolver().openInputStream(uri)) {
            if (in == null) {
                throw new IllegalStateException("sin datos");
            }
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buf = new byte[4096];
            int n;
            while ((n = in.read(buf)) > 0) {
                out.write(buf, 0, n);
                if (out.size() > TAMANO_MAXIMO) {
                    throw new IllegalStateException("muy grande");
                }
            }
            return new String(out.toByteArray(), StandardCharsets.UTF_8);
        }
    }

    private void pedirCodigo() {
        EditText campo = new EditText(this);
        campo.setHint("Pega aquí el texto completo de la licencia");
        campo.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_MULTI_LINE | InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS);
        campo.setMinLines(5);
        campo.setMaxLines(9);
        campo.setGravity(Gravity.TOP | Gravity.START);
        campo.setTextSize(13f);
        String copiado = licenciaEnPortapapeles();
        if (copiado != null) {
            campo.setText(copiado);
        }
        LinearLayout marco = new LinearLayout(this);
        int p = (int) (20 * getResources().getDisplayMetrics().density);
        marco.setPadding(p, p / 2, p, 0);
        marco.addView(campo, new LinearLayout.LayoutParams(-1, -2));
        new AlertDialog.Builder(this)
                .setTitle("Código de licencia")
                .setMessage("Copia todo el texto de la licencia (desde la primera línea hasta la firma) y pégalo aquí.")
                .setView(marco)
                .setNegativeButton("Cancelar", null)
                .setPositiveButton("Activar", (d, w) -> activar(campo.getText().toString()))
                .show();
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        recibirCompartido(intent);
    }

    /**
     * Licencia recibida desde otra app: "Compartir → Navegador Seguro" (archivo o texto)
     * o "Abrir con". Devuelve true si el intent traía una licencia.
     */
    private boolean recibirCompartido(Intent intent) {
        if (intent == null || intent.getAction() == null) {
            return false;
        }
        String accion = intent.getAction();
        try {
            if (Intent.ACTION_SEND.equals(accion)) {
                @SuppressWarnings("deprecation")
                Uri archivo = intent.getParcelableExtra(Intent.EXTRA_STREAM);
                if (archivo != null) {
                    activar(leer(archivo));
                    return true;
                }
                CharSequence texto = intent.getCharSequenceExtra(Intent.EXTRA_TEXT);
                if (texto != null) {
                    activar(texto.toString());
                    return true;
                }
            } else if (Intent.ACTION_VIEW.equals(accion) && intent.getData() != null) {
                activar(leer(intent.getData()));
                return true;
            }
        } catch (Exception e) {
            mostrarPedirLicencia(null);
            mostrarError("No se pudo leer la licencia", "Vuelve a compartir el archivo .safelicense o usa \"Pegar código de licencia\".");
            return true;
        }
        return false;
    }

    private boolean portapapelesRevisado;

    @Override
    public void onWindowFocusChanged(boolean conFoco) {
        super.onWindowFocusChanged(conFoco);
        // El portapapeles solo se puede leer con la ventana enfocada (Android 10+).
        if (!conFoco || activada || portapapelesRevisado) {
            return;
        }
        portapapelesRevisado = true;
        String copiado = licenciaEnPortapapeles();
        if (copiado == null) {
            return;
        }
        new AlertDialog.Builder(this)
                .setTitle("Licencia encontrada")
                .setMessage("Copiaste un código de licencia del Navegador Seguro. ¿Quieres activarlo?")
                .setNegativeButton("No", null)
                .setPositiveButton("Activar", (d, w) -> activar(copiado))
                .show();
    }

    private String licenciaEnPortapapeles() {
        try {
            ClipboardManager cm = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
            if (cm == null || !cm.hasPrimaryClip()) {
                return null;
            }
            ClipData clip = cm.getPrimaryClip();
            if (clip == null || clip.getItemCount() == 0) {
                return null;
            }
            CharSequence t = clip.getItemAt(0).coerceToText(this);
            return t != null && t.toString().contains(Licencia.CABECERA) ? t.toString() : null;
        } catch (Exception e) {
            return null;
        }
    }

    private void activar(String texto) {
        try {
            Licencia.Datos d = Licencia.activar(this, texto);
            mostrarActiva(d, "¡Listo!");
        } catch (Licencia.Invalida e) {
            mostrarError("Licencia no válida", e.getMessage());
        }
    }
}
