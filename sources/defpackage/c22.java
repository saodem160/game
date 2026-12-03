package defpackage;

import com.json.a0;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c22 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ a0 b;

    public /* synthetic */ c22(a0 a0Var, int i) {
        this.a = i;
        this.b = a0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        a0 a0Var = this.b;
        switch (i) {
            case 0:
                a0.c(a0Var);
                break;
            case 1:
                a0.e(a0Var);
                break;
            default:
                a0.d(a0Var);
                break;
        }
    }
}
