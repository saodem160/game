package defpackage;

import com.applovin.impl.l2;
import com.applovin.sdk.AppLovinBidTokenCollectionListener;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o42 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AppLovinBidTokenCollectionListener b;
    public final /* synthetic */ String c;

    public /* synthetic */ o42(AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener, String str, int i) {
        this.a = i;
        this.b = appLovinBidTokenCollectionListener;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        String str = this.c;
        AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener = this.b;
        switch (i) {
            case 0:
                l2.c(appLovinBidTokenCollectionListener, str);
                break;
            default:
                l2.d(appLovinBidTokenCollectionListener, str);
                break;
        }
    }
}
