package defpackage;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ig implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ jg b;

    public /* synthetic */ ig(jg jgVar, int i) {
        this.a = i;
        this.b = jgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        jg jgVar = this.b;
        switch (i) {
            case 0:
                jg.a.m343onAdStart$lambda0(jgVar);
                break;
            case 1:
                jg.a.m341onAdLeftApplication$lambda5(jgVar);
                break;
            case 2:
                jg.a.m338onAdClick$lambda3(jgVar);
                break;
            case 3:
                jg.a.m339onAdEnd$lambda2(jgVar);
                break;
            case 4:
                jg.a.m342onAdRewarded$lambda4(jgVar);
                break;
            default:
                jg.a.m340onAdImpression$lambda1(jgVar);
                break;
        }
    }
}
