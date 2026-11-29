package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-9cc6501c2dbfc7b43b300bb663b43ddb7db4145d8581b9804754d0ff2c2fa178 */
/* JADX INFO: loaded from: classes.dex */
public final class k0 implements Iterator {
    public int a = -1;
    public int b;
    public int c;
    public d2 d;
    public int e;
    public final /* synthetic */ l0 f;

    public k0(l0 l0Var) {
        this.f = l0Var;
        int iE = e2.e(0, l0Var.a.length());
        this.b = iE;
        this.c = iE;
    }

    /**
     * calcNext() de kotlin.text.DelimitedRangesSequence (usado por String.split con
     * delimitadores de tipo char). Reescrito porque jadx no pudo reconstruirlo.
     * Campos: a=nextState, b=currentStartIndex, c=nextSearchIndex, d=nextItem, e=counter.
     */
    public final void a() {
        l0 l0Var = this.f;
        CharSequence input = l0Var.a;
        if (this.c < 0) {
            this.a = 0;
            this.d = null;
            return;
        }
        int limit = l0Var.b;
        boolean limitReached = false;
        if (limit > 0) {
            int counter = this.e + 1;
            this.e = counter;
            limitReached = counter >= limit;
        }
        if (limitReached || this.c > input.length()) {
            this.d = new d2(this.b, input.length() - 1, 1);
            this.c = -1;
        } else {
            int index = indexOfAny(input, (char[]) l0Var.c.a, this.c);
            if (index < 0) {
                this.d = new d2(this.b, input.length() - 1, 1);
                this.c = -1;
            } else {
                int matchLength = 1;
                this.d = e2.u(this.b, index);
                this.b = index + matchLength;
                this.c = this.b + (matchLength == 0 ? 1 : 0);
            }
        }
        this.a = 1;
    }

    /** indexOfAny(chars, startIndex, ignoreCase = false) de Kotlin. */
    private static int indexOfAny(CharSequence input, char[] chars, int startIndex) {
        if (chars.length == 1 && (input instanceof String)) {
            return ((String) input).indexOf(chars[0], startIndex);
        }
        int from = Math.max(startIndex, 0);
        int last = input.length() - 1;
        for (int i = from; i <= last; i++) {
            char ch = input.charAt(i);
            for (char c : chars) {
                if (e2.g(c, ch, false)) {
                    return i;
                }
            }
        }
        return -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a == -1) {
            a();
        }
        return this.a == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.a == -1) {
            a();
        }
        if (this.a == 0) {
            throw new NoSuchElementException();
        }
        d2 d2Var = this.d;
        d2Var.getClass();
        this.d = null;
        this.a = -1;
        return d2Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
