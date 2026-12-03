package defpackage;

import com.json.p6;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z42 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ p6 b;

    public /* synthetic */ z42(p6 p6Var, int i) {
        this.a = i;
        this.b = p6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        p6 p6Var = this.b;
        switch (i) {
            case 0:
                p6.c(p6Var);
                break;
            case 1:
                p6.a(p6Var);
                break;
            default:
                p6.b(p6Var);
                break;
        }
    }
}
