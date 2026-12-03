package com.xsolla.android.mobile;

import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class u2 implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ Boolean b;

    public /* synthetic */ u2(int i, Boolean bool) {
        this.a = i;
        this.b = bool;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.a;
        Boolean bool = this.b;
        switch (i) {
            case 0:
                ((ConfigWithoutIntegration.Payments.ProxyState) obj).showLogoEnabled = bool;
                break;
            default:
                ((StoreApi.PaymentOptions.Ui.ProxyState) obj).googlePayQuickPaymentButtonEnabled = bool;
                break;
        }
    }
}
