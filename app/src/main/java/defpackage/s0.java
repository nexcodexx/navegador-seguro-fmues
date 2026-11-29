package defpackage;

/**
 * Fase de la navegación dentro del Campus (estado del examen).
 * Reconstruido: el enum original no pudo restaurarse automáticamente.
 * Los alias a..e conservan los nombres que usa el resto del código.
 */
public enum s0 {
    NAVIGATION,
    QUIZ_READY,
    EXAM_ACTIVE,
    SUBMISSION_SUMMARY,
    COMPLETED_REVIEW;

    public static final s0 a = NAVIGATION;
    public static final s0 b = QUIZ_READY;
    public static final s0 c = EXAM_ACTIVE;
    public static final s0 d = SUBMISSION_SUMMARY;
    public static final s0 e = COMPLETED_REVIEW;
}
