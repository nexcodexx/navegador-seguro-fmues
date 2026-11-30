# Cómo tu app habla con Moodle como si fuera Safe Exam Browser

Informe para entender la parte del código que integra la app con SEB/Moodle.
Todo esto ocurre dentro del Campus (`https://campus.ues.edu.sv`).

## Idea general

El Safe Exam Browser (SEB) oficial solo existe para Windows, macOS e iOS; no hay versión
Android. Tu app **no es SEB**: es un navegador propio que **se comunica con Moodle igual
que SEB**, para que Moodle le deje abrir los cuestionarios que exigen SEB.

El "truco" es un número llamado **Config Key**: una huella SHA-256 de la configuración del
examen. Moodle calcula ese número por su lado; si el navegador le envía el mismo, Moodle
confía en que está bien configurado y abre el examen. Tu app calcula ese número a partir
del archivo `.seb` del cuestionario y se lo entrega a Moodle.

## El recorrido, paso a paso

```
   Alumno abre el cuestionario en el Campus
            │
            ▼
  [n2]  ¿Esta página es un cuestionario que pide SEB?  ── detecta config.php?cmid=N
            │ sí
            ▼
  [m2]  Descarga la configuración .seb del cuestionario
            │
            ▼
  [e2.l + e2.n]  Lee el .seb y calcula el Config Key (SHA-256)
            │
            ▼
  [JS inyectado]  Le pasa el Config Key a Moodle y llama a validate_quiz_access
            │
            ▼
  Moodle compara el Config Key. ¿Coincide?  ── sí → abre el examen
                                              └─ no → bloquea el examen
```

## Clase por clase

### `n2` — detección y validación
- Reconoce cuándo la URL del Campus es un cuestionario con SEB, buscando el enlace a
  `/mod/quiz/accessrule/seb/config.php?cmid=N` (N = número del cuestionario).
- Arma la dirección de descarga de la configuración.
- Lleva la cuenta de reintentos (`j`) y si ya se abrió un intento (`k`), para no entrar en
  un bucle de recargas.

### `m2` — descarga de la configuración
- Baja el archivo `.seb` desde el Campus.
- Comprueba que la dirección sea del host correcto, con `https` y sin usuario incrustado en
  la URL (seguridad).

### `e2.l` — leer el `.seb` y sacar el Config Key
Es el corazón. Recibe los bytes del `.seb` y hace, en orden:
1. **Descomprime** si viene en gzip o con el prefijo `plnd` (formato sin cifrar de Moodle).
2. **Exige XML sin cifrar**: si no empieza con `<`, o si trae `<!ENTITY`, lo rechaza
   (evita ataques de entidades XML). El `.seb` cifrado no se admite en este piloto.
3. **Convierte el plist XML a datos** con `e2.n` (ver abajo).
4. **Verifica que `startURL`** sea exactamente el cuestionario pedido
   (`.../mod/quiz/view.php?id=N`). Si no, rechaza "no corresponde al cuestionario".
5. **Rechaza** configuraciones con filtro de URL, SEB Server, cámara o micrófono (este
   piloto no las admite).
6. **Lee la contraseña de salida** (`hashedQuitPassword`): debe ser un hash de 64 hex.
7. **Calcula el Config Key**: quita `originatorVersion`, convierte a "SEB-JSON" (`e2.b`) y
   le aplica SHA-256 (`e2.q`).
8. Devuelve un objeto `k2` con: dirección del cuestionario, Config Key, contraseña de
   salida y si se permite recargar.

### `e2.n` — plist XML → datos Java
Convierte cada nodo del `.seb` (que es un *plist* de Apple) al tipo que corresponde:
`integer→Long`, `real→Double`, `true/false→Boolean`, `string/date→texto`,
`data→Base64`, `array→lista`, `dict→mapa` (conservando el orden original). jadx no pudo
descompilar este método; está reconstruido instrucción por instrucción del bytecode.

### `e2.b` — el formato "SEB-JSON"
Convierte el mapa a texto siguiendo las **reglas oficiales del Config Key**
(safeexambrowser.org/developer/seb-config-key.html): sin espacios, claves ordenadas
alfabéticamente sin distinguir mayúsculas, recursivo. Ese texto exacto es lo que se
hashea; por eso cualquier diferencia mínima cambia el Config Key y Moodle lo rechaza.

### `y2` — lista blanca de parámetros de URL
Al navegar dentro del examen, limpia la URL dejando solo los parámetros permitidos. Evita
que se cuelen parámetros que podrían sacar al alumno del flujo del cuestionario.

### El JavaScript inyectado (en `d`)
Cuando la página del Campus es la correcta, la app inyecta un pequeño script que:
1. Comprueba que la página de verdad pide validación SEB (busca el enlace `config.php?cmid`).
2. Define `window.SafeExamBrowser.security.configKey` con el Config Key calculado.
3. Llama a `require(['quizaccess_seb/validate_quiz_access'], ...)`, el módulo de Moodle que
   valida el acceso. Así Moodle recibe el Config Key y, si coincide, abre el examen.

Esto imita la **JavaScript API** del SEB moderno de macOS/iOS, donde Moodle lee
`SafeExamBrowser.security.configKey` en lugar de una cabecera HTTP.

## En qué se diferencia del SEB oficial

| | SEB oficial | Tu app |
|---|---|---|
| Plataforma | Windows, macOS, iOS | Android |
| Config Key | Sí | Sí |
| Browser Exam Key (BEK) | Sí | No (lo envía vacío) |
| Se identifica como | `SEB_<SO>_<versión>` | `FMUES_Android_PILOT` |
| Aplica las opciones del `.seb` | Sí (filtros, procesos, etc.) | No: usa sus propias reglas Android |
| Config cifrada | Sí | No (solo sin cifrar) |

Consecuencia: si un cuestionario está configurado como **"Usar configuración del cliente
SEB"** o con **claves BEK**, tu app no entra. Funciona con cuestionarios de
**"Subir mi propia configuración"**, que es el modo que usa el Config Key.

Importante: **Moodle no distingue tu app del SEB oficial**. Si el Config Key coincide, la
acepta. Por eso toda la seguridad real del examen la ponen las restricciones de la app
(fijación de pantalla, incidencias, contraseña de salida...), no la validación SEB.

## Hallazgos durante el análisis

1. **Bug de cuelgue (grave).** La comprobación que busca `<!ENTITY` en el `.seb` usa un
   método de búsqueda (`m3.x`) al que, en el código recuperado, le falta el fin de bucle:
   si el texto no aparece, nunca termina. Con cualquier configuración normal, **la carga
   de la configuración se cuelga**. Afecta a todas las compilaciones hechas desde este
   código. Corregido en una rama de trabajo (reescrito con la misma semántica de
   `indexOf` de Kotlin), pendiente de tu visto bueno para integrarlo.

2. **Diccionarios vacíos.** La regla oficial dice que los diccionarios vacíos se quitan
   antes de calcular el Config Key; el código recuperado los incluía. Con configuraciones
   que los tengan, el Config Key no coincidiría y Moodle rechazaría la app. Corrección
   lista, pendiente de integrarse en la versión con restricciones.

## Cómo probar esto sin Moodle

En la PC se puede correr el propio código de la app sobre un `.seb` de ejemplo y ver el
Config Key que calcula, comparándolo con el que exige la regla oficial. Es la forma segura
de verificar y de aprender el flujo, sin repartir ningún APK. (Banco de pruebas aparte.)
