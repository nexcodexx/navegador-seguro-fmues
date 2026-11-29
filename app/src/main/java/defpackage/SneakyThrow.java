package defpackage;

/**
 * Relanza cualquier excepción sin obligar a declararla.
 * El código original estaba en Kotlin, que no tiene excepciones "checked";
 * esto permite que el Java recuperado se comporte igual sin cambiar la lógica.
 */
public final class SneakyThrow {
    private SneakyThrow() {
    }

    public static RuntimeException of(Throwable t) {
        SneakyThrow.<RuntimeException>raise(t);
        return null; // inalcanzable
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void raise(Throwable t) throws T {
        throw (T) t;
    }
}
