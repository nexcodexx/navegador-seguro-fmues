package sv.edu.ues.fm.navegadorseguro;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Privacidad del registro técnico ("Ayuda y diagnóstico → Ver registro técnico").
 *
 * Solo se anotan direcciones del Campus (https://campus.ues.edu.sv). Las demás páginas que
 * se abran, los enlaces a otras apps, las descargas y los errores SSL de otros sitios no
 * quedan registrados. Los eventos sin dirección (ciclo de vida, recuperación, SEB...) se
 * siguen anotando igual, porque sirven para diagnosticar problemas con Moodle.
 */
public final class Bitacora {

    /** false = volver a registrar todas las páginas (comportamiento de la versión 12.0). */
    public static final boolean SOLO_CAMPUS = true;

    private static final String CAMPUS = "campus.ues.edu.sv";
    private static final String[] ETIQUETAS_CON_URL = {"START", "FINISH", "SSL", "BLOCKED", "EXTERNAL_APP", "DOWNLOAD"};
    private static final Pattern HOST = Pattern.compile("(?i)\\b[a-z][a-z0-9+.-]*://([^/\\s?#:]+)");

    private Bitacora() {
    }

    /** ¿Se puede anotar esta dirección en el registro técnico? */
    public static boolean registrar(String url) {
        return !SOLO_CAMPUS || defpackage.o2.a(url);
    }

    /**
     * Borra del registro guardado las líneas con direcciones que no son del Campus
     * (por ejemplo, las que se anotaron antes de esta versión).
     */
    public static void limpiar(SharedPreferences prefs) {
        if (!SOLO_CAMPUS || prefs == null) {
            return;
        }
        String log = prefs.getString("log", null);
        if (log == null || log.isEmpty()) {
            return;
        }
        String[] lineas = log.split("\n", -1);
        List<String> quedan = new ArrayList<>(lineas.length);
        for (String linea : lineas) {
            if (!esDeOtraPagina(linea)) {
                quedan.add(linea);
            }
        }
        if (quedan.size() != lineas.length) {
            prefs.edit().putString("log", String.join("\n", quedan)).apply();
        }
    }

    static boolean esDeOtraPagina(String linea) {
        // Formato: "HH:mm:ss  ETIQUETA   detalle"
        String resto = linea.length() > 10 ? linea.substring(10).trim() : "";
        for (String etiqueta : ETIQUETAS_CON_URL) {
            if (resto.startsWith(etiqueta + " ")) {
                String url = resto.substring(etiqueta.length()).trim();
                return !url.toLowerCase(Locale.ROOT).startsWith("https://" + CAMPUS + "/")
                        && !url.equalsIgnoreCase("https://" + CAMPUS);
            }
        }
        Matcher m = HOST.matcher(linea);
        while (m.find()) {
            if (!m.group(1).equalsIgnoreCase(CAMPUS)) {
                return true;
            }
        }
        return false;
    }
}
