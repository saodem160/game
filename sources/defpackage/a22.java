package defpackage;

import android.webkit.WebView;
import com.applovin.impl.e8;
import com.inmobi.media.C2449a2;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a22 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ WebView b;

    public /* synthetic */ a22(WebView webView, int i) {
        this.a = i;
        this.b = webView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        WebView webView = this.b;
        switch (i) {
            case 0:
                webView.setVisibility(0);
                break;
            case 1:
                webView.destroy();
                break;
            case 2:
                C2449a2.a(webView);
                break;
            default:
                e8.a(webView);
                break;
        }
    }
}
