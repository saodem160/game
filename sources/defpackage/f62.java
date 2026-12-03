package defpackage;

import com.applovin.impl.z3;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f62 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ z3 b;

    public /* synthetic */ f62(z3 z3Var, int i) {
        this.a = i;
        this.b = z3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        z3 z3Var = this.b;
        switch (i) {
            case 0:
                z3Var.f();
                break;
            default:
                z3Var.g();
                break;
        }
    }
}
