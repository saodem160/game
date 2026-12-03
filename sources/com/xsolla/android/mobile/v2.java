package com.xsolla.android.mobile;

import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v2 implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ v2(String str, int i) {
        this.a = i;
        this.b = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.a;
        String str = this.b;
        switch (i) {
            case 0:
                ((ConfigWithoutIntegration.Payments.ProxyState) obj).redirectButtonText = str;
                break;
            case 1:
                ((ConfigWithoutIntegration.Payments.ProxyState) obj).customUserId = str;
                break;
            case 2:
                ((ConfigWithoutIntegration.Payments.DomainOverrideConfig.ProxyState) obj).productionDomain = str;
                break;
            case 3:
                ((ConfigWithoutIntegration.Payments.DomainOverrideConfig.ProxyState) obj).sandboxDomain = str;
                break;
            case 4:
                ((StoreApi.PaymentOptions.ProxyState) obj).currency = str;
                break;
            case 5:
                ((StoreApi.PaymentOptions.ProxyState) obj).country = str;
                break;
            case 6:
                ((StoreApi.PaymentOptions.ProxyState) obj).locale = str;
                break;
            case 7:
                ((StoreApi.PaymentOptions.DesktopHeader.ProxyState) obj).type = str;
                break;
            case 8:
                ((StoreApi.PaymentOptions.DesktopHeader.ProxyState) obj).closeButtonIcon = str;
                break;
            case 9:
                ((StoreApi.PaymentOptions.MobileHeader.ProxyState) obj).closeButtonIcon = str;
                break;
            case 10:
                ((StoreApi.PaymentOptions.ProjectSettings.ProxyState) obj).externalId = str;
                break;
            case 11:
                ((StoreApi.PaymentOptions.ProjectSettings.ProxyState) obj).returnUrl = str;
                break;
            case 12:
                ((StoreApi.PaymentOptions.RedirectPolicy.ProxyState) obj).redirectButtonCaption = str;
                break;
            case 13:
                ((StoreApi.PaymentOptions.RedirectPolicy.ProxyState) obj).statusForManualRedirection = str;
                break;
            case 14:
                ((StoreApi.PaymentOptions.RedirectPolicy.ProxyState) obj).redirectConditions = str;
                break;
            case 15:
                ((StoreApi.PaymentOptions.SdkTokenSettings.ProxyState) obj).externalTransactionToken = str;
                break;
            case 16:
                ((StoreApi.PaymentOptions.Ui.ProxyState) obj).theme = str;
                break;
            default:
                ((StoreApi.PaymentOptions.Ui.ProxyState) obj).size = str;
                break;
        }
    }
}
