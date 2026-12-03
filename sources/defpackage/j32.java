package defpackage;

import android.webkit.WebView;
import com.applovin.impl.e8;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j32 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ WebView b;
    public final /* synthetic */ String c;

    public /* synthetic */ j32(WebView webView, String str, int i) {
        this.a = i;
        this.b = webView;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        String str = this.c;
        WebView webView = this.b;
        switch (i) {
            case 0:
                webView.loadUrl(str);
                break;
            default:
                e8.b(webView, str);
                break;
        }
    }
}
