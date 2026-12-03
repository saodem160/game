package defpackage;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class uf implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ vf b;

    public /* synthetic */ uf(vf vfVar, int i) {
        this.a = i;
        this.b = vfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        vf vfVar = this.b;
        switch (i) {
            case 0:
                vf.a.m384onAdClick$lambda3(vfVar);
                break;
            case 1:
                vf.a.m387onAdLeftApplication$lambda4(vfVar);
                break;
            case 2:
                vf.a.m385onAdEnd$lambda2(vfVar);
                break;
            case 3:
                vf.a.m386onAdImpression$lambda1(vfVar);
                break;
            default:
                vf.a.m388onAdStart$lambda0(vfVar);
                break;
        }
    }
}
