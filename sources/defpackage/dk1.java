package defpackage;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final class dk1 extends Writer {
    public final Appendable a;
    public final ck1 b = new ck1();

    public dk1(Appendable appendable) {
        this.a = appendable;
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i, int i2) throws IOException {
        ck1 ck1Var = this.b;
        ck1Var.a = cArr;
        this.a.append(ck1Var, i, i2 + i);
    }

    @Override // java.io.Writer
    public final void write(int i) throws IOException {
        this.a.append((char) i);
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
    }
}
