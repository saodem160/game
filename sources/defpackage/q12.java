package defpackage;

import com.inmobi.media.K9;
import com.xsolla.android.mobile.XsollaEvent;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q12 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ JSONObject b;

    public /* synthetic */ q12(JSONObject jSONObject, int i) {
        this.a = i;
        this.b = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        JSONObject jSONObject = this.b;
        switch (i) {
            case 0:
                XsollaEvent.lambda$parseEventOrderPaid$10(jSONObject);
                break;
            default:
                K9.b(jSONObject);
                break;
        }
    }
}
