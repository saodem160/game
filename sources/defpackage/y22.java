package defpackage;

import com.applovin.impl.c2;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y22 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ c2 b;

    public /* synthetic */ y22(c2 c2Var, int i) {
        this.a = i;
        this.b = c2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        c2 c2Var = this.b;
        switch (i) {
            case 0:
                c2Var.c();
                break;
            default:
                c2Var.d();
                break;
        }
    }
}
