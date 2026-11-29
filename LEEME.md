# Navegador Seguro FMUES — código recuperado

Proyecto reconstruido a partir del APK publicado (versión 12.0, versionCode 51),
porque el código fuente original se perdió. El código original era Kotlin y estaba
minificado con R8; este proyecto es Java equivalente, verificado contra el bytecode.

## Datos de la app

| Dato | Valor |
|---|---|
| applicationId | `sv.edu.ues.fm.navegadorseguro2` (la versión vieja usaba `...navegadorseguro`, con una llave perdida) |
| versionCode / versionName | 52 / 12.0 |
| minSdk / targetSdk / compileSdk | 26 / 37 / 37 |
| Servidor | `https://campus.ues.edu.sv` (Moodle + regla de acceso SEB) |

## Firma (MUY IMPORTANTE)

- Llave: `C:\Users\ADMIN\Documents\NavegadorSeguro-firma\navegadorseguro.jks` (alias `navegadorseguro`, CN=FMUES)
- Contraseñas: `C:\Users\ADMIN\Documents\NavegadorSeguro-firma\keystore.properties` (fuera del proyecto a propósito)
- SHA-256 del certificado: `9F:5A:DA:A6:AB:3A:5B:D3:94:77:0B:C8:F7:62:0E:B1:B8:36:B3:E3:53:53:D1:BB:F0:FC:BB:36:15:B6:03:16`
- Sin esa llave no se puede publicar ninguna actualización. Mantener copias en USB, nube y correo.

## Cómo compilar

Con Android Studio: abrir esta carpeta y ejecutar *Build > Generate Signed App Bundle / APK*,
o desde terminal:

```powershell
$env:JAVA_HOME = "C:\Users\ADMIN\Downloads\apk\herramientas\jdk21"
.\gradlew.bat assembleRelease
# APK firmado: app\build\outputs\apk\release\app-release.apk
```

En cada actualización: subir `versionCode` en `app/build.gradle` (53, 54, ...) y
mantener el mismo `applicationId` y la misma llave.

## Estructura del código

Los nombres de clases y métodos son los que dejó R8 (`a`, `e2`, `u0`...), porque
los originales no se guardan en el APK. Las piezas principales:

| Clase | Qué hace |
|---|---|
| `sv...StartActivity` | Pantalla de inicio (Ingresar al Campus / Recuperar examen / Ayuda) |
| `sv...BrowserActivity` | Navegador del examen: WebView, fijación de pantalla, incidencias |
| `BrowserActivity.q(...)` | Máquina de estados del examen según la página de Moodle |
| `n2` | Integración Moodle SEB: detecta `config.php?cmid=N` e importa la configuración |
| `m2` | Descarga la configuración SEB (HTTPS, cookie de sesión) |
| `e2.l` / `e2.n` | Lee el archivo `.seb` (plist XML, gzip) y calcula la Config Key (SHA-256) |
| `y2` | Lista blanca de parámetros de URL del intento (`attempt`, `cmid`, `page`, `preview`) |
| `i0` / `j0` | Detecta que el examen fue enviado (tarjetas, ids de intento, "finished") |
| `s0` | Fases: NAVIGATION, QUIZ_READY, EXAM_ACTIVE, SUBMISSION_SUMMARY, COMPLETED_REVIEW |
| `u0` | Almacén de recuperación del examen (SharedPreferences) + fase actual |
| `r0`, `z0`, `y0` | Protección: fijación de pantalla, incidencias, penalizaciones |
| `q2` / `p2` | Monitor de conexión a internet |
| `x1` | Alarma sonora de incidente |
| `w0` | Registro técnico (bitácora) |
| `SneakyThrow` | Ayudante: relanza excepciones igual que Kotlin (sin "checked exceptions") |

## Correcciones hechas sobre el código descompilado

jadx produjo varias partes incorrectas que se corrigieron comparando con el bytecode:

- `e2.n` (lector del plist SEB): jadx no pudo descompilarlo; reconstruido completo.
- `BrowserActivity.q`: la fase del examen nunca cambiaba (faltaban `break`).
- `BrowserActivity.B`: dos comprobaciones de nulo invertidas y un mensaje perdido.
- `BrowserActivity.d`: bloque duplicado; registro de fallo de sonido fuera de lugar.
- `i0`: condición de "examen enviado" invertida (`review`).
- `y2.a`: el validador aceptaba cualquier valor (faltaban `return false`).
- `m2.run`: el error de descarga de configuración no llegaba a la pantalla.
- `q`: selector fijo que anulaba la autorización docente y la salida tras terminar.
- `d.a`: bucle infinito (faltaban `break`).
- `k0`: iterador de `split` de Kotlin reescrito.
- Valores por defecto de variables en `A`, `C`, `n2.a`, `q2.a`, `f2`.
- Recursos: se usa la clase `R` generada (no IDs numéricos fijos).

Comprobaciones globales: los 589 textos y los 392 métodos del APK original
están presentes en el APK compilado desde este código.

**Pendiente:** probar en un teléfono con un cuestionario de prueba en Moodle antes de distribuir.
