package defpackage;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class hx1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ix1 b;

    public /* synthetic */ hx1(ix1 ix1Var, int i) {
        this.a = i;
        this.b = ix1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        ix1 ix1Var = this.b;
        switch (i) {
            case 0:
                ix1.m335init$lambda3(ix1Var);
                break;
            default:
                ix1.m337onInitSuccess$lambda14(ix1Var);
                break;
        }
    }
}
