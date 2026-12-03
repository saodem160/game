package defpackage;

import com.xsolla.android.mobile.ConfigWithoutIntegration;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class xp implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ xp(boolean z, int i) {
        this.a = i;
        this.b = z;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.a;
        boolean z = this.b;
        ConfigWithoutIntegration.Payments.Activity.EmbeddedBrowser.ProxyState proxyState = (ConfigWithoutIntegration.Payments.Activity.EmbeddedBrowser.ProxyState) obj;
        switch (i) {
            case 0:
                proxyState.internalTWAProviderBlacklistEnabled = z;
                break;
            case 1:
                proxyState.internalProviderBlacklistEnabled = z;
                break;
            case 2:
                proxyState.fallbackToFirstAvailableTWAProvider = z;
                break;
            case 3:
                proxyState.internalProviderBlacklistEnabled = z;
                break;
            case 4:
                proxyState.internalTWAProviderBlacklistEnabled = z;
                break;
            default:
                proxyState.fallbackToFirstAvailableTWAProvider = z;
                break;
        }
    }
}
