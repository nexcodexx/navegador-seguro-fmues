# Contexto del proyecto: Navegador Seguro FMUES (Android)

Responde siempre en español.

## Qué es
App Android de navegador seguro para exámenes de Moodle (Safe Exam Browser) del Campus
de la Universidad de El Salvador (`https://campus.ues.edu.sv`). Soy el desarrollador; el
cliente es la institución. Perdí el código fuente original (Kotlin) y este proyecto fue
recuperado por descompilación del APK y verificado contra el bytecode original.

## Datos fijos (NO cambiar)
- applicationId: `sv.edu.ues.fm.navegadorseguro2` (cambiarlo obliga a los alumnos a reinstalar)
- namespace / paquete Java: `sv.edu.ues.fm.navegadorseguro`
- versionName mostrado: "12.0" (texto fijo en `StartActivity`: "Versión 12.0")
- minSdk 26, targetSdk 37, compileSdk 37
- Firma: `C:\Users\ADMIN\Documents\NavegadorSeguro-firma\navegadorseguro.jks` (alias `navegadorseguro`, CN=FMUES).
  Las contraseñas están en `keystore.properties` de esa carpeta y `app/build.gradle` las lee.
  NO abras, muestres ni copies ese archivo ni las contraseñas.
- SHA-256 del certificado: `9F:5A:DA:A6:AB:3A:5B:D3:94:77:0B:C8:F7:62:0E:B1:B8:36:B3:E3:53:53:D1:BB:F0:FC:BB:36:15:B6:03:16`

## Reglas para cada actualización
1. Subir `versionCode` en `app/build.gradle` (la última repartida es 52; la próxima es 53, luego 54...).
2. Mantener el mismo applicationId y la misma llave, para que se instale encima sin desinstalar.
3. No cambiar la interfaz visual salvo que yo lo pida (la institución quiere que se vea igual).
4. No modificar la integración con Moodle/SEB sin avisarme y explicar el riesgo:
   `n2` (detección de config.php?cmid=N), `m2` (descarga de la config), `e2.l` y `e2.n`
   (lectura del .seb y cálculo de la Config Key SHA-256), `y2` (lista blanca de parámetros
   de URL) y el JavaScript inyectado que llama a `quizaccess_seb/validate_quiz_access`.
   Si eso se rompe, Moodle bloquea el acceso a los exámenes.
5. No cambiar las claves de SharedPreferences (romperían "Recuperar examen" a mitad de un intento).
6. Después de cada cambio: compilar, y al final recordarme probar en un teléfono con un
   cuestionario de prueba en Moodle antes de repartir.

## Cómo compilar (Windows, PowerShell)
```powershell
$env:JAVA_HOME = "C:\Users\ADMIN\Downloads\apk\herramientas\jdk21"
cd C:\Users\ADMIN\Downloads\apk\NavegadorSeguro-recuperado
.\gradlew.bat assembleRelease
# Salida firmada: app\build\outputs\apk\release\app-release.apk
```
- Gradle 9.9.3 (wrapper), Android Gradle Plugin 9.4.0, Java 21 (en `herramientas\jdk21`).
- Android SDK: `C:\Users\ADMIN\AppData\Local\Packages\OpenAI.Codex_2p2nqsd0c76g0\LocalCache\Local\DeliveryUrcuqui\tools\android-sdk`
  (build-tools 37.0.0 tiene `apksigner` y `aapt2` para verificar el APK).

## Estructura del código
El código es Java descompilado: los nombres de clases y métodos son los de R8 (`a`, `e2`, `u0`...).
Al modificar algo, primero lee y entiende la clase; puedes renombrar a nombres legibles si me lo propones.
Ver `LEEME.md` para la tabla completa. Lo principal:
- `sv/edu/ues/fm/navegadorseguro/StartActivity.java`: pantalla de inicio.
- `sv/edu/ues/fm/navegadorseguro/BrowserActivity.java`: WebView del examen, fijación de pantalla,
  incidencias. `q(...)` = máquina de estados del examen según la URL de Moodle.
- `defpackage/s0.java`: fases (NAVIGATION, QUIZ_READY, EXAM_ACTIVE, SUBMISSION_SUMMARY, COMPLETED_REVIEW).
- `defpackage/u0.java`: almacén de recuperación del examen + fase actual (R8 fusionó clases).
- `defpackage/r0, z0, y0`: protección, incidencias y penalizaciones.
- `defpackage/i0, j0`: detección de examen enviado.
- `defpackage/q2, p2`: monitor de conexión. `x1`: alarma sonora. `w0`: bitácora técnica.
- `defpackage/SneakyThrow.java`: relanza excepciones sin declararlas (el original era Kotlin).
- Recursos (layouts, colores, textos, íconos) en `app/src/main/res`.

## Cuidados con el código descompilado
- Varias clases son "fusionadas" por R8: un campo `byte a` elige qué acción ejecutar según el
  constructor (ej. `q`, `k`, `d`, `e`). No cambies esos valores ni el orden de los constructores.
- `e2.r("x"); throw null;` es la comprobación `lateinit` de Kotlin (e2.r siempre lanza excepción).
- Helpers: `e2.a` = equals seguro, `e2.j` = isWhitespace, `m3.D` = trim, `m3.z` = isBlank,
  `m3.A` = split, `e2.q` = SHA-256 en hex.
- La carpeta `C:\Users\ADMIN\Downloads\apk\Navegador.apk` es el APK original de referencia.
  Si dudas de qué hacía algo, se puede desensamblar con apktool (`herramientas\apktool.jar`) y comparar.

## Archivos de referencia
- `C:\Users\ADMIN\Downloads\apk\NavegadorSeguro-12.0-v2.apk`: versión repartida a los alumnos (versionCode 52).
- `C:\Users\ADMIN\Downloads\apk\Navegador.apk`: APK original (llave antigua perdida).
