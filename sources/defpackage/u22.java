package defpackage;

import com.applovin.impl.b8;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u22 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ b8 b;

    public /* synthetic */ u22(b8 b8Var, int i) {
        this.a = i;
        this.b = b8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        b8 b8Var = this.b;
        switch (i) {
            case 0:
                b8Var.b();
                break;
            default:
                b8Var.a();
                break;
        }
    }
}
