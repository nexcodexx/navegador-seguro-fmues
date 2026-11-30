package sv.edu.ues.fm.navegadorseguro;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import java.net.URI;
import java.util.Locale;

/**
 * Interruptores de las restricciones del examen.
 *
 * true  = la restricción está activa (como en la versión 12.0 repartida).
 * false = la restricción está apagada.
 *
 * Se activan de a una, un PR por restricción, partiendo del PR #2 (todas en false):
 *   PR #3: SALIDA_CON_CONTRASENA.
 * Con TODAS en true el comportamiento es el de la 12.0 repartida.
 *
 * Lo que NO depende de estos interruptores (y por lo tanto sigue funcionando siempre):
 * - Integración Moodle/SEB: detección de config.php, descarga del .seb, Config Key,
 *   validate_quiz_access, lista blanca de parámetros de URL (y2).
 * - (El bloqueo del intento sin configuración SEB ahora tiene su propio interruptor.)
 * - "Recuperar examen", monitor de conexión, bitácora técnica y diagnóstico.
 * - Descargas bloqueadas (salvo el .seb) y diálogos de contraseña protegidos contra capturas.
 *
 * Para pruebas internas se pueden apagar; la versión que se reparte las lleva encendidas.
 */
public final class Restricciones {

    /**
     * Fijación de pantalla (lock task) durante el intento, la pantalla blanca
     * "Para continuar el examen, activa la fijación de pantalla" y el registro de
     * "salidas forzadas" cuando el alumno quita la fijación.
     */
    public static final boolean FIJAR_PANTALLA = false;

    /** Bloquea capturas y grabación de pantalla (FLAG_SECURE) durante el intento. */
    public static final boolean BLOQUEAR_CAPTURAS = false;

    /**
     * Cuenta como incidencia salir de la app o mandarla al fondo durante el intento,
     * y muestra el aviso rojo de incidencia.
     */
    public static final boolean INCIDENCIAS = false;

    /** Espera obligatoria tras cada incidencia (30 s, 30 s, 1 min, 2 min, 5 min...). */
    public static final boolean PENALIZACIONES = false;

    /** Alarma sonora (3 pitidos) al volver a la app tras quitar la fijación. */
    public static final boolean ALARMA = false;

    /** Botón Atrás bloqueado durante el intento. */
    public static final boolean BLOQUEAR_ATRAS = false;

    /**
     * Solo deja abrir https://campus.ues.edu.sv. Apagado: permite cualquier sitio https
     * (http sigue sin funcionar porque la app no permite tráfico sin cifrar).
     */
    public static final boolean SOLO_DOMINIO_CAMPUS = false;

    /** Desactiva la pulsación larga en la página (seleccionar y copiar texto). */
    public static final boolean BLOQUEAR_COPIAR = false;

    /**
     * No deja abrir el intento (startattempt/attempt/processattempt/summary) hasta que se
     * cargue la configuración SEB del cuestionario con contraseña de salida. Muestra la
     * página "Falta la configuración del examen" o el aviso "Carga la configuración...".
     * Apagado: el intento se abre aunque no se haya cargado la configuración. Si el
     * cuestionario exige SEB en Moodle, Moodle sigue pidiendo su validación: eso no cambia.
     */
    public static final boolean EXIGIR_CONFIG_SEB = false;

    /**
     * No deja que los enlaces abran otras apps (Play Store, correo, teléfono, WhatsApp...),
     * por ejemplo los enlaces intent:// o market://. Apagado: se abre la app que corresponda.
     * Los enlaces web (https) no dependen de este interruptor sino de SOLO_DOMINIO_CAMPUS.
     */
    public static final boolean BLOQUEAR_ENLACES_A_APPS = false;

    /** Pide la contraseña de salida de Moodle para salir después de entregar el examen. */
    public static final boolean SALIDA_CON_CONTRASENA = true;

    private Restricciones() {
    }

    /** ¿Se permite cargar esta URL en el navegador? */
    public static boolean navegacionPermitida(String url) {
        if (SOLO_DOMINIO_CAMPUS) {
            return defpackage.o2.a(url);
        }
        if (url == null) {
            return false;
        }
        try {
            URI uri = new URI(url.trim());
            String scheme = uri.getScheme();
            return scheme != null && scheme.toLowerCase(Locale.ROOT).equals("https") && uri.getHost() != null;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Si BLOQUEAR_ENLACES_A_APPS está apagado, intenta abrir un enlace que no es web
     * (intent:, market:, mailto:, tel:, whatsapp:...) en la app que corresponda.
     * Devuelve true si se abrió.
     */
    public static boolean abrirEnOtraApp(Activity activity, String url) {
        if (BLOQUEAR_ENLACES_A_APPS || url == null) {
            return false;
        }
        String limpio = url.trim();
        String lower = limpio.toLowerCase(Locale.ROOT);
        // Enlaces web y esquemas internos del navegador: nunca se mandan a otra app.
        if (lower.startsWith("http:") || lower.startsWith("https:") || lower.startsWith("javascript:")
                || lower.startsWith("file:") || lower.startsWith("content:") || lower.startsWith("about:")
                || lower.startsWith("data:") || lower.startsWith("blob:") || lower.isEmpty()) {
            return false;
        }
        try {
            Intent intent;
            if (lower.startsWith("intent:")) {
                intent = Intent.parseUri(limpio, Intent.URI_INTENT_SCHEME);
                // Solo apps que aceptan enlaces desde el navegador; nunca un componente fijo.
                intent.setComponent(null);
                intent.setSelector(null);
            } else {
                intent = new Intent(Intent.ACTION_VIEW, Uri.parse(limpio));
            }
            intent.addCategory(Intent.CATEGORY_BROWSABLE);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            activity.startActivity(intent);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
