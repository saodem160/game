package defpackage;

import com.json.nk;
import com.json.v3;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r52 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ nk b;

    public /* synthetic */ r52(nk nkVar, int i) {
        this.a = i;
        this.b = nkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        nk nkVar = this.b;
        switch (i) {
            case 0:
                v3.c(nkVar);
                break;
            default:
                v3.d(nkVar);
                break;
        }
    }
}
