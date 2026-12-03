package defpackage;

import com.applovin.impl.t1;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e52 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ t1 b;

    public /* synthetic */ e52(t1 t1Var, int i) {
        this.a = i;
        this.b = t1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        t1 t1Var = this.b;
        switch (i) {
            case 0:
                t1Var.G();
                break;
            case 1:
                t1Var.H();
                break;
            case 2:
                t1Var.E();
                break;
            case 3:
                t1Var.I();
                break;
            case 4:
                t1Var.M();
                break;
            case 5:
                t1Var.F();
                break;
            default:
                t1Var.K();
                break;
        }
    }
}
