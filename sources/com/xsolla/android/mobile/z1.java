package com.xsolla.android.mobile;

import android.content.Context;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z1 implements Supplier {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;

    public /* synthetic */ z1(Context context, int i) {
        this.a = i;
        this.b = context;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i = this.a;
        Context context = this.b;
        switch (i) {
            case 0:
                return BillingClientImplXsolla.lambda$makePaymentRedirectUrl$168(context);
            case 1:
                return BrowserUtils.lambda$getPlainBrowsers$6(context);
            default:
                return BrowserUtils.lambda$getCustomTabsCapableBrowsersAsync$3(context);
        }
    }
}
