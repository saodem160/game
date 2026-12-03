package defpackage;

import com.applovin.impl.t5;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g52 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ t5 b;

    public /* synthetic */ g52(t5 t5Var, int i) {
        this.a = i;
        this.b = t5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        t5 t5Var = this.b;
        switch (i) {
            case 0:
                t5Var.e();
                break;
            default:
                t5Var.f();
                break;
        }
    }
}
