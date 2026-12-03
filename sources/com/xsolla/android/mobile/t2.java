package com.xsolla.android.mobile;

import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t2 implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ t2(boolean z, int i) {
        this.a = i;
        this.b = z;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.a;
        boolean z = this.b;
        switch (i) {
            case 0:
                ((ConfigWithoutIntegration.Common.ProxyState) obj).skipNonExistentProductsOnQuery = z;
                break;
            case 1:
                ((ConfigWithoutIntegration.Common.ProxyState) obj).deferredAuthenticationEnabled = z;
                break;
            case 2:
                ((ConfigWithoutIntegration.Common.ProxyState) obj).fallbackToDeviceLocale = z;
                break;
            case 3:
                ((ConfigWithoutIntegration.Common.ProxyState) obj).sandboxEnabled = z;
                break;
            case 4:
                ((ConfigWithoutIntegration.Common.ProxyState) obj).debugEnabled = z;
                break;
            case 5:
                ((ConfigWithoutIntegration.Common.ProxyState) obj).fetchPersonalizedProductsOnly = z;
                break;
            case 6:
                ((ConfigWithoutIntegration.Common.ProxyState) obj).allowBundlesAsInApp = z;
                break;
            case 7:
                ((ConfigWithoutIntegration.Common.ProxyState) obj).allowVirtualCurrencyAsInApp = z;
                break;
            case 8:
                ((ConfigWithoutIntegration.Common.ProxyState) obj).collapseRestoredMultiUnitPurchases = z;
                break;
            case 9:
                ((ConfigWithoutIntegration.Common.ProxyState) obj).useGeoLocaleOnProductQuery = z;
                break;
            case 10:
                ((ConfigWithoutIntegration.Payments.ProxyState) obj).invokePurchasesUpdatedIfOrderIdMissing = z;
                break;
            case 11:
                ((ConfigWithoutIntegration.Payments.ProxyState) obj).emailCollectionConsentOptInEnabled = z;
                break;
            case 12:
                ((ConfigWithoutIntegration.Payments.ProxyState) obj).buyButtonSolutionEnabled = z;
                break;
            case 13:
                ((ConfigWithoutIntegration.Payments.ProxyState) obj).redirectAppRelaunch = z;
                break;
            case 14:
                ((ConfigWithoutIntegration.Payments.ProxyState) obj).queryCancellationReasonEnabled = z;
                break;
            case 15:
                StoreApi.PaymentOptions.lambda$withSandbox$3(z, (StoreApi.PaymentOptions.ProxyState) obj);
                break;
            case 16:
                StoreApi.PaymentOptions.DesktopHeader.lambda$withNameVisible$2(z, (StoreApi.PaymentOptions.DesktopHeader.ProxyState) obj);
                break;
            case 17:
                StoreApi.PaymentOptions.DesktopHeader.lambda$withLogoVisible$1(z, (StoreApi.PaymentOptions.DesktopHeader.ProxyState) obj);
                break;
            case 18:
                StoreApi.PaymentOptions.DesktopHeader.lambda$withCloseButtonShown$5(z, (StoreApi.PaymentOptions.DesktopHeader.ProxyState) obj);
                break;
            case 19:
                StoreApi.PaymentOptions.DesktopHeader.lambda$withPurchaseVisible$3(z, (StoreApi.PaymentOptions.DesktopHeader.ProxyState) obj);
                break;
            case 20:
                StoreApi.PaymentOptions.DesktopHeader.lambda$withVisible$0(z, (StoreApi.PaymentOptions.DesktopHeader.ProxyState) obj);
                break;
            case 21:
                StoreApi.PaymentOptions.MobileHeader.lambda$withCloseButtonShown$0(z, (StoreApi.PaymentOptions.MobileHeader.ProxyState) obj);
                break;
            default:
                StoreApi.PaymentOptions.ProjectSettings.lambda$withEmailConsent$7(z, (StoreApi.PaymentOptions.ProjectSettings.ProxyState) obj);
                break;
        }
    }
}
