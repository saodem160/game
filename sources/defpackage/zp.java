package defpackage;

import com.xsolla.android.mobile.ConfigWithoutIntegration;
import java.util.Set;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zp implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ Set b;

    public /* synthetic */ zp(int i, Set set) {
        this.a = i;
        this.b = set;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.a;
        Set set = this.b;
        switch (i) {
            case 0:
                ((ConfigWithoutIntegration.Payments.Activity.EmbeddedBrowser.ProxyState) obj).blacklistedProviders = set;
                break;
            case 1:
                ((ConfigWithoutIntegration.Payments.Activity.EmbeddedBrowser.ProxyState) obj).blacklistedTWAProviders = set;
                break;
            case 2:
                ((ConfigWithoutIntegration.Payments.Activity.EmbeddedBrowser.ProxyState) obj).blacklistedProviders = set;
                break;
            case 3:
                ((ConfigWithoutIntegration.Payments.Activity.EmbeddedBrowser.ProxyState) obj).blacklistedTWAProviders = set;
                break;
            default:
                set.add((Long) obj);
                break;
        }
    }
}
