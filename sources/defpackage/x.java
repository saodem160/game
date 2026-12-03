package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final class x {
    public static final x d = new x();
    public final Runnable a;
    public final Executor b;
    public x c;

    public x() {
        this.a = null;
        this.b = null;
    }

    public x(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
