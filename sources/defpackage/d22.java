package defpackage;

import com.applovin.impl.a1;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d22 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ a1 b;

    public /* synthetic */ d22(a1 a1Var, int i) {
        this.a = i;
        this.b = a1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        a1 a1Var = this.b;
        switch (i) {
            case 0:
                a1Var.j();
                break;
            case 1:
                a1Var.i();
                break;
            default:
                a1Var.e();
                break;
        }
    }
}
