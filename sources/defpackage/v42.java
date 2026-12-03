package defpackage;

import com.json.ol;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v42 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ol b;

    public /* synthetic */ v42(ol olVar, int i) {
        this.a = i;
        this.b = olVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        ol olVar = this.b;
        switch (i) {
            case 0:
                ol.a(olVar);
                break;
            default:
                ol.b(olVar);
                break;
        }
    }
}
