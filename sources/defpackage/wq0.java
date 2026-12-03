package defpackage;

import com.unity3d.services.ads.operation.load.LoadModuleDecoratorTimeout;
import com.unity3d.services.ads.operation.load.LoadOperationState;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class wq0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ LoadOperationState b;

    public /* synthetic */ wq0(LoadOperationState loadOperationState, int i) {
        this.a = i;
        this.b = loadOperationState;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        LoadOperationState loadOperationState = this.b;
        switch (i) {
            case 0:
                LoadModuleDecoratorTimeout.lambda$onOperationTimeout$0(loadOperationState);
                break;
            default:
                loadOperationState.lambda$onUnityAdsAdLoaded$1();
                break;
        }
    }
}
