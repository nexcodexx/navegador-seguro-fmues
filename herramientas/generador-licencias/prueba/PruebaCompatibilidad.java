package sv.edu.ues.fm.navegadorseguro;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Comprueba que la app Android (Licencia.java) acepta las licencias firmadas por el
 * Generador de Windows. La ejecuta GitHub Actions con los archivos de "--autoprueba".
 * Uso: java PruebaCompatibilidad <carpeta con pub.xml, ok.safelicense, sinvence.safelicense>
 */
public final class PruebaCompatibilidad {
    public static void main(String[] args) throws Exception {
        Path dir = Paths.get(args[0]);
        String pub = leer(dir.resolve("pub.xml"));
        String ok = leer(dir.resolve("ok.safelicense"));
        String sinVence = leer(dir.resolve("sinvence.safelicense"));
        int fallos = 0;

        Licencia.Datos d = Licencia.verificar(ok, pub);
        if (d.vence == null || d.vencida(System.currentTimeMillis())) {
            System.out.println("FALLO: la licencia de 1 año no tiene vencimiento correcto");
            fallos++;
        }
        System.out.println("OK  firma Windows aceptada: " + d.institucion + " / " + d.correo + " / vence " + d.vence);

        Licencia.Datos d2 = Licencia.verificar(sinVence, pub);
        if (d2.vence != null) {
            System.out.println("FALLO: 'sin-vencimiento' no se interpretó");
            fallos++;
        } else {
            System.out.println("OK  licencia sin vencimiento aceptada");
        }

        try {
            Licencia.verificar(ok.replace("evaluaciones@", "otro@"), pub);
            System.out.println("FALLO: se aceptó una licencia alterada");
            fallos++;
        } catch (Licencia.Invalida e) {
            System.out.println("OK  licencia alterada rechazada");
        }

        try {
            Licencia.verificar(ok.replace("\n", "\r\n"), pub);
            System.out.println("OK  saltos de línea de Windows aceptados");
        } catch (Licencia.Invalida e) {
            System.out.println("FALLO: no aceptó saltos de línea CRLF: " + e.getMessage());
            fallos++;
        }
        if (fallos > 0) {
            System.exit(1);
        }
    }

    private static String leer(Path p) throws Exception {
        return new String(Files.readAllBytes(p), StandardCharsets.UTF_8);
    }
}
