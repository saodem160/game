package defpackage;

import com.xsolla.android.mobile.ConfigWithoutIntegration;
import java.util.Map;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class yp implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ Map b;

    public /* synthetic */ yp(Map map, int i) {
        this.a = i;
        this.b = map;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.a;
        Map map = this.b;
        ConfigWithoutIntegration.Payments.Activity.EmbeddedBrowser.ProxyState proxyState = (ConfigWithoutIntegration.Payments.Activity.EmbeddedBrowser.ProxyState) obj;
        switch (i) {
            case 0:
                proxyState.providerWeights = map;
                break;
            default:
                proxyState.providerWeights = map;
                break;
        }
    }
}
