package defpackage;

import com.applovin.impl.e0;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i32 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ e0 b;

    public /* synthetic */ i32(e0 e0Var, int i) {
        this.a = i;
        this.b = e0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        e0 e0Var = this.b;
        switch (i) {
            case 0:
                e0Var.c();
                break;
            default:
                e0Var.a();
                break;
        }
    }
}
