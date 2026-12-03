package defpackage;

import com.json.x5;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z52 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ x5 b;

    public /* synthetic */ z52(x5 x5Var, int i) {
        this.a = i;
        this.b = x5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        x5 x5Var = this.b;
        switch (i) {
            case 0:
                x5.a(x5Var);
                break;
            case 1:
                x5.c(x5Var);
                break;
            case 2:
                x5.e(x5Var);
                break;
            case 3:
                x5.b(x5Var);
                break;
            default:
                x5.d(x5Var);
                break;
        }
    }
}
