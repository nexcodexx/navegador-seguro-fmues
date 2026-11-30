# Generador de licencias — Navegador Seguro FMUES

Programa de Windows para emitir las licencias `.safelicense` que activan la app.
**Es solo para el administrador: no se entrega a clientes.**

## Primera vez

1. Abre `GeneradorLicencias.exe` (Windows puede mostrar "Windows protegió su PC":
   *Más información → Ejecutar de todas formas*; el .exe no está firmado).
2. Elige **Sí** para crear llaves nuevas. Se guardan en
   `Documentos\NavegadorSeguro-licencias\`:
   - `llave-privada.xml` — **secreta**. Con ella se fabrican licencias. Haz copia de
     seguridad (USB, nube); si se pierde, hay que crear llaves nuevas y publicar otra
     versión de la app.
   - `llave-publica.txt` — se puede compartir. Va dentro de la app.
3. Pulsa **Copiar llave pública** y envíala al desarrollador para ponerla en
   `Licencia.java` (`LLAVE_PUBLICA_XML`). La huella que muestra el generador
   (abajo a la derecha) debe coincidir con la de la app.

En otra PC: abre el generador, elige **No** e importa tu `llave-privada.xml`.

## Emitir una licencia

1. Institución y correo del cliente (cualquier correo: Gmail, Hotmail, etc.).
2. Vigencia: fecha, atajos (6 meses, 1 año, 2 años) o *Sin vencimiento*.
   La licencia vale hasta el final de ese día.
3. **Generar licencia** → guarda el `.safelicense` (por defecto en
   `licencias-emitidas`). También puedes **Copiar código** para pegarlo en un correo.
4. Cada licencia queda en `historial.csv` y en la lista de la ventana.

Para renovar: emitir otra licencia con nueva fecha. No hay suspensión remota.

## En el teléfono

Al abrir la app sin licencia aparece la pantalla **Activación**:
*Cargar archivo de licencia* (elige el `.safelicense`) o *Pegar código de licencia*.
Si vence, la app vuelve a pedirla. Un examen que quedó a medias siempre se puede
recuperar, aunque la licencia haya vencido. Para ver o cambiar la licencia:
*Ayuda y diagnóstico → Licencia*.

## Formato

```
NAVEGADOR-SEGURO-FMUES-LICENCIA-V1
institucion: …
correo: …
emitida: 2026-11-29T21:00:00Z
vence: 2027-11-30T05:59:59Z      (o sin-vencimiento)
id: <GUID>
firma: <RSA-3072 PKCS#1 v1.5 SHA-256, Base64, sobre las 6 líneas anteriores>
```
