package defpackage;

import com.applovin.impl.b4;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r22 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ b4 b;

    public /* synthetic */ r22(b4 b4Var, int i) {
        this.a = i;
        this.b = b4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        b4 b4Var = this.b;
        switch (i) {
            case 0:
                b4Var.l();
                break;
            case 1:
                b4Var.s();
                break;
            case 2:
                b4Var.m();
                break;
            case 3:
                b4Var.p();
                break;
            case 4:
                b4Var.o();
                break;
            case 5:
                b4Var.n();
                break;
            case 6:
                b4Var.t();
                break;
            case 7:
                b4Var.k();
                break;
            case 8:
                b4Var.q();
                break;
            case 9:
                b4Var.r();
                break;
            default:
                b4Var.u();
                break;
        }
    }
}
