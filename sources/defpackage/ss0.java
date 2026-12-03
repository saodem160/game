package defpackage;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ss0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ts0 b;

    public /* synthetic */ ss0(ts0 ts0Var, int i) {
        this.a = i;
        this.b = ts0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        ts0 ts0Var = this.b;
        switch (i) {
            case 0:
                ts0.m371closeView$lambda3(ts0Var);
                break;
            case 1:
                ts0.m377processCommand$lambda7(ts0Var);
                break;
            case 2:
                ts0.m373processCommand$lambda11(ts0Var);
                break;
            case 3:
                ts0.m375processCommand$lambda13(ts0Var);
                break;
            default:
                ts0.m372prepare$lambda16(ts0Var);
                break;
        }
    }
}
