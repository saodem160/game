package com.xsolla.android.mobile;

import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class u6 implements Consumer {
    public final /* synthetic */ int a;

    public /* synthetic */ u6(int i) {
        this.a = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        String str = (String) obj;
        switch (this.a) {
            case 0:
                XsollaPurchaseManagerInventory.lambda$queryVirtualBalance$19(str);
                break;
            default:
                BillingClientImplXsolla.lambda$consumeAsync$52(str);
                break;
        }
    }
}
