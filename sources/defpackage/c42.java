package defpackage;

import com.applovin.impl.i3;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c42 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ i3 b;

    public /* synthetic */ c42(i3 i3Var, int i) {
        this.a = i;
        this.b = i3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        i3 i3Var = this.b;
        switch (i) {
            case 0:
                i3Var.h();
                break;
            default:
                i3Var.d();
                break;
        }
    }
}
