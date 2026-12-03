package defpackage;

import com.applovin.impl.v3;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s52 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ v3 b;

    public /* synthetic */ s52(v3 v3Var, int i) {
        this.a = i;
        this.b = v3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        v3 v3Var = this.b;
        switch (i) {
            case 0:
                v3Var.d();
                break;
            case 1:
                v3Var.b();
                break;
            default:
                v3Var.c();
                break;
        }
    }
}
