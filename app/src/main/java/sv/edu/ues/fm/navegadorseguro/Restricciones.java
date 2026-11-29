package sv.edu.ues.fm.navegadorseguro;

import java.net.URI;
import java.util.Locale;

/**
 * Interruptores de las restricciones del examen.
 *
 * true  = la restricción está activa (como en la versión 12.0 repartida).
 * false = la restricción está apagada.
 *
 * PR #2 ("navegador limpio") deja TODAS en false. El código de cada restricción sigue en
 * su lugar; solo se salta cuando su interruptor está apagado.
 *
 * Lo que NO depende de estos interruptores (y por lo tanto sigue funcionando siempre):
 * - Integración Moodle/SEB: detección de config.php, descarga del .seb, Config Key,
 *   validate_quiz_access, lista blanca de parámetros de URL (y2).
 * - (El bloqueo del intento sin configuración SEB ahora tiene su propio interruptor.)
 * - "Recuperar examen", monitor de conexión, bitácora técnica y diagnóstico.
 * - Descargas bloqueadas (salvo el .seb) y diálogos de contraseña protegidos contra capturas.
 *
 * Esta versión con todo apagado es solo para pruebas: NO se reparte a los alumnos.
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

    /** Pide la contraseña de salida de Moodle para salir después de entregar el examen. */
    public static final boolean SALIDA_CON_CONTRASENA = false;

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
}
