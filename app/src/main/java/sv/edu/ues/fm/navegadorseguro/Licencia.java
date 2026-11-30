package sv.edu.ues.fm.navegadorseguro;

import android.content.Context;
import android.content.SharedPreferences;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.RSAPublicKeySpec;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Licencia de uso de la app (una por institución).
 *
 * Formato del archivo .safelicense (texto):
 *
 *   NAVEGADOR-SEGURO-FMUES-LICENCIA-V1
 *   institucion: Facultad de Medicina UES
 *   correo: cliente@ues.edu.sv
 *   emitida: 2026-11-29T21:00:00Z
 *   vence: 2027-11-30T23:59:59Z        (o "sin-vencimiento")
 *   id: 6f0c3b1e-...
 *   firma: BASE64
 *
 * La firma es RSA PKCS#1 v1.5 con SHA-256 sobre las 6 primeras líneas unidas con "\n".
 * La firma la hace el Generador de licencias (Windows) con la llave PRIVADA, que solo
 * existe en la PC del desarrollador. Aquí solo va la llave PÚBLICA: sirve para comprobar,
 * no para fabricar licencias.
 */
public final class Licencia {

    /** Cambiar a false solo para pruebas internas: la app no pedirá licencia. */
    public static final boolean EXIGIR_LICENCIA = true;

    public static final String CABECERA = "NAVEGADOR-SEGURO-FMUES-LICENCIA-V1";

    /**
     * Llave pública del Generador de licencias (botón "Copiar llave pública").
     * Formato <RSAKeyValue><Modulus>…</Modulus><Exponent>…</Exponent></RSAKeyValue>.
     */
    static final String LLAVE_PUBLICA_XML =
            "<RSAKeyValue><Modulus>3YY9xtndvx6bMd0wMs+WCN+hEnTmDPwFP2m7YhGOvGTz3rlJgJzunnhDg8kIrVJcOpgFm+RRpiHujl/JKbcJkUP8HNGnszN5tTLoeOUQ+SepBAH4h/XccCTR163xkbj5Sa0izRC0EjtTkznFW3+f/NTwxadSN4cr0qoZcdgPsSB8BfIfqFwBx1ULkRZ4HSHijZINMHEmK4udkheqaJyM65IRDXan9cAmbXsQA6tcWAORiD1tJkCXAA6KAjrjHEnG1SgWmNWClmk8e0qZCF1D7ym3s6gZOXTlO/esJakSN9RwXdmPpwa6goYELxsFXathPaeGF8wHccXgtCUH5QWHdBpmzgy16qdIKwJUJkHWWblRtIoJqy3Rcm9FUsyZun4HnhAwtjtHW8WAghesEz3FdOBIfryQ5VWKeW2VgKZnWpk+WC4wv3Dx2ejOKSHz3t9feaqFnJin3ufloJXjwF/RTaW9mNadA3vZGgIgvAsZOZeqNfoOj0ayp/QqW1gsz9kl</Modulus><Exponent>AQAB</Exponent></RSAKeyValue>";

    private static final String PREFS = "licencia_fmues_v1";
    private static final String CLAVE_TEXTO = "texto";
    private static final String CLAVE_ULTIMA_HORA = "ultima_hora_vista";
    /** Margen para cambios de hora normales (zona horaria, ajuste automático). */
    private static final long TOLERANCIA_RELOJ_MS = 48L * 60 * 60 * 1000;

    private static final String[] CAMPOS = {"institucion", "correo", "emitida", "vence", "id"};

    /** Datos de una licencia ya verificada. */
    public static final class Datos {
        public final String institucion;
        public final String correo;
        public final Date emitida;
        /** null = sin vencimiento. */
        public final Date vence;
        public final String id;

        Datos(String institucion, String correo, Date emitida, Date vence, String id) {
            this.institucion = institucion;
            this.correo = correo;
            this.emitida = emitida;
            this.vence = vence;
            this.id = id;
        }

        public boolean vencida(long ahora) {
            return vence != null && ahora > vence.getTime();
        }

        public String venceTexto() {
            if (vence == null) {
                return "Sin vencimiento";
            }
            SimpleDateFormat f = new SimpleDateFormat("d 'de' MMMM 'de' yyyy", new Locale("es"));
            return f.format(vence);
        }
    }

    /** Licencia rechazada; el mensaje se muestra tal cual al usuario. */
    public static final class Invalida extends Exception {
        public Invalida(String mensaje) {
            super(mensaje);
        }
    }

    /** Estado de la licencia guardada en el teléfono. */
    public static final class Estado {
        /** null si no hay licencia válida. */
        public final Datos datos;
        /** Motivo para mostrar cuando no hay licencia válida (null si no hay ninguna guardada). */
        public final String problema;

        Estado(Datos datos, String problema) {
            this.datos = datos;
            this.problema = problema;
        }

        public boolean valida() {
            return datos != null;
        }
    }

    private Licencia() {
    }

    // ---------------------------------------------------------------------------------
    // Uso desde las pantallas
    // ---------------------------------------------------------------------------------

    /** Revisa la licencia guardada (firma, vencimiento y reloj del teléfono). */
    public static Estado estado(Context context) {
        SharedPreferences prefs = prefs(context);
        String texto = prefs.getString(CLAVE_TEXTO, null);
        if (texto == null) {
            return new Estado(null, null);
        }
        long ahora = System.currentTimeMillis();
        long ultima = prefs.getLong(CLAVE_ULTIMA_HORA, 0L);
        try {
            Datos datos = verificar(texto);
            if (datos.vence == null) {
                // Licencia sin vencimiento: queda activada para siempre, sin revisar el reloj.
                return new Estado(datos, null);
            }
            if (ultima > 0 && ahora < ultima - TOLERANCIA_RELOJ_MS) {
                return new Estado(null, "La fecha del teléfono está atrasada. Activa \"Fecha y hora automáticas\" en los ajustes y vuelve a intentarlo.");
            }
            if (datos.vencida(ahora)) {
                return new Estado(null, "La licencia venció el " + datos.venceTexto() + ". Solicita una renovación.");
            }
            if (ahora > ultima) {
                prefs.edit().putLong(CLAVE_ULTIMA_HORA, ahora).apply();
            }
            return new Estado(datos, null);
        } catch (Invalida e) {
            return new Estado(null, e.getMessage());
        }
    }

    /** ¿Puede usarse la app? Siempre se deja recuperar un examen que quedó a medias. */
    public static boolean puedeEntrar(Context context, boolean hayExamenPendiente) {
        return !EXIGIR_LICENCIA || hayExamenPendiente || estado(context).valida();
    }

    /** Texto corto para "Ayuda y diagnóstico". */
    public static String resumen(Context context) {
        if (!EXIGIR_LICENCIA) {
            return "no requerida (versión interna)";
        }
        Estado e = estado(context);
        if (!e.valida()) {
            return "no activada";
        }
        return e.datos.institucion + " · " + (e.datos.vence == null ? "sin vencimiento" : "vence el " + e.datos.venceTexto());
    }

    /** Verifica y, si es válida y vigente, guarda la licencia en el teléfono. */
    public static Datos activar(Context context, String texto) throws Invalida {
        Datos datos = verificar(texto);
        long ahora = System.currentTimeMillis();
        if (datos.vencida(ahora)) {
            throw new Invalida("Esta licencia venció el " + datos.venceTexto() + ". Solicita una renovación.");
        }
        SharedPreferences prefs = prefs(context);
        long ultima = Math.max(prefs.getLong(CLAVE_ULTIMA_HORA, 0L), ahora);
        prefs.edit().putString(CLAVE_TEXTO, normalizar(texto)).putLong(CLAVE_ULTIMA_HORA, ultima).commit();
        return datos;
    }

    private static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    // ---------------------------------------------------------------------------------
    // Verificación (sin Android: se puede probar con Java normal)
    // ---------------------------------------------------------------------------------

    /** Comprueba formato y firma. No revisa el vencimiento. */
    public static Datos verificar(String texto) throws Invalida {
        return verificar(texto, LLAVE_PUBLICA_XML);
    }

    static Datos verificar(String texto, String llavePublicaXml) throws Invalida {
        if (llavePublicaXml == null || llavePublicaXml.trim().isEmpty()) {
            throw new Invalida("Esta versión de la app no tiene configurada la llave de licencias.");
        }
        if (texto == null) {
            throw new Invalida("El archivo está vacío.");
        }
        List<String> lineas = new ArrayList<>();
        for (String l : texto.replace("﻿", "").replace("\r", "\n").split("\n")) {
            String t = l.trim();
            if (!t.isEmpty()) {
                lineas.add(t);
            }
        }
        if (lineas.size() < 7 || !lineas.get(0).equals(CABECERA)) {
            throw new Invalida("El archivo no es una licencia del Navegador Seguro.");
        }
        String[] valores = new String[CAMPOS.length];
        StringBuilder firmado = new StringBuilder(CABECERA);
        for (int i = 0; i < CAMPOS.length; i++) {
            String valor = valor(lineas.get(i + 1), CAMPOS[i]);
            valores[i] = valor;
            firmado.append('\n').append(CAMPOS[i]).append(": ").append(valor);
        }
        String firmaB64 = valor(lineas.get(6), "firma");
        // Si el texto se pegó desde un chat, la firma puede venir partida en varias líneas.
        StringBuilder firmaCompleta = new StringBuilder(firmaB64);
        for (int i = 7; i < lineas.size(); i++) {
            firmaCompleta.append(lineas.get(i));
        }
        byte[] firma;
        try {
            firma = java.util.Base64.getMimeDecoder().decode(firmaCompleta.toString().replaceAll("\\s", ""));
        } catch (IllegalArgumentException e) {
            throw new Invalida("La licencia está dañada (firma ilegible).");
        }
        if (!firmaValida(firmado.toString().getBytes(StandardCharsets.UTF_8), firma, llavePublicaXml)) {
            throw new Invalida("La licencia no es auténtica o fue modificada.");
        }
        Date emitida = fecha(valores[2], "emitida");
        Date vence = valores[3].equalsIgnoreCase("sin-vencimiento") ? null : fecha(valores[3], "vence");
        return new Datos(valores[0], valores[1], emitida, vence, valores[4]);
    }

    private static String valor(String linea, String campo) throws Invalida {
        String prefijo = campo + ":";
        if (!linea.regionMatches(true, 0, prefijo, 0, prefijo.length())) {
            throw new Invalida("La licencia está incompleta (falta \"" + campo + "\").");
        }
        return linea.substring(prefijo.length()).trim();
    }

    private static Date fecha(String texto, String campo) throws Invalida {
        SimpleDateFormat f = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        f.setTimeZone(TimeZone.getTimeZone("UTC"));
        f.setLenient(false);
        try {
            return f.parse(texto);
        } catch (ParseException e) {
            throw new Invalida("La licencia tiene una fecha inválida (" + campo + ").");
        }
    }

    private static boolean firmaValida(byte[] datos, byte[] firma, String llaveXml) throws Invalida {
        try {
            BigInteger modulo = new BigInteger(1, java.util.Base64.getMimeDecoder().decode(etiqueta(llaveXml, "Modulus")));
            BigInteger exponente = new BigInteger(1, java.util.Base64.getMimeDecoder().decode(etiqueta(llaveXml, "Exponent")));
            PublicKey llave = KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(modulo, exponente));
            Signature s = Signature.getInstance("SHA256withRSA");
            s.initVerify(llave);
            s.update(datos);
            return s.verify(firma);
        } catch (Exception e) {
            return false;
        }
    }

    private static String etiqueta(String xml, String nombre) throws Invalida {
        Matcher m = Pattern.compile("<" + nombre + ">\\s*([^<]+?)\\s*</" + nombre + ">").matcher(xml);
        if (!m.find()) {
            throw new Invalida("La llave de licencias de la app está mal configurada.");
        }
        return m.group(1);
    }

    private static String normalizar(String texto) {
        return texto.replace("﻿", "").replace("\r\n", "\n").trim();
    }

    /** Huella corta de la llave pública, para comparar con la que muestra el generador. */
    public static String huellaLlave() {
        try {
            byte[] modulo = java.util.Base64.getMimeDecoder().decode(etiqueta(LLAVE_PUBLICA_XML, "Modulus"));
            byte[] h = java.security.MessageDigest.getInstance("SHA-256").digest(modulo);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 8; i++) {
                if (i > 0 && i % 2 == 0) {
                    sb.append('-');
                }
                sb.append(String.format(Locale.US, "%02X", h[i]));
            }
            return sb.toString();
        } catch (Exception e) {
            return "sin llave";
        }
    }
}
