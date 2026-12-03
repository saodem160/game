package defpackage;

import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ VungleThreadPoolExecutor b;

    public /* synthetic */ q6(VungleThreadPoolExecutor vungleThreadPoolExecutor, int i) {
        this.a = i;
        this.b = vungleThreadPoolExecutor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        VungleThreadPoolExecutor vungleThreadPoolExecutor = this.b;
        switch (i) {
            case 0:
                AnalyticsClient.m79init$lambda1(vungleThreadPoolExecutor);
                break;
            case 1:
                VungleThreadPoolExecutor.m101submit$lambda2(vungleThreadPoolExecutor);
                break;
            case 2:
                VungleThreadPoolExecutor.m99execute$lambda0(vungleThreadPoolExecutor);
                break;
            default:
                VungleThreadPoolExecutor.m100submit$lambda1(vungleThreadPoolExecutor);
                break;
        }
    }
}
