package com.xsolla.android.mobile;

import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s2 implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ Integer b;

    public /* synthetic */ s2(Integer num, int i) {
        this.a = i;
        this.b = num;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.a;
        Integer num = this.b;
        switch (i) {
            case 0:
                ((ConfigWithoutIntegration.Common.ProxyState) obj).maxItemsPerProductRequest = num;
                break;
            case 1:
                ((ConfigWithoutIntegration.Common.ProxyState) obj).maxParallelProductRequests = num;
                break;
            case 2:
                ((ConfigWithoutIntegration.Payments.ProxyState) obj).activityOrientationLock = num;
                break;
            case 3:
                ((ConfigWithoutIntegration.Payments.ProxyState) obj).redirectTimeoutSecs = num;
                break;
            case 4:
                ((ConfigWithoutIntegration.Payments.ProxyState) obj).redirectCondition = num;
                break;
            default:
                ((StoreApi.PaymentOptions.ProjectSettings.ProxyState) obj).paymentMethodId = num;
                break;
        }
    }
}
