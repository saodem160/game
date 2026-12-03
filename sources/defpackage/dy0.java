package defpackage;

import com.vungle.ads.NativeAd;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dy0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ NativeAd b;

    public /* synthetic */ dy0(NativeAd nativeAd, int i) {
        this.a = i;
        this.b = nativeAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        NativeAd nativeAd = this.b;
        switch (i) {
            case 0:
                NativeAd.b.m88onAdImpression$lambda1(nativeAd);
                break;
            case 1:
                NativeAd.b.m87onAdEnd$lambda2(nativeAd);
                break;
            case 2:
                NativeAd.b.m90onAdStart$lambda0(nativeAd);
                break;
            case 3:
                NativeAd.b.m89onAdLeftApplication$lambda4(nativeAd);
                break;
            default:
                NativeAd.b.m86onAdClick$lambda3(nativeAd);
                break;
        }
    }
}
