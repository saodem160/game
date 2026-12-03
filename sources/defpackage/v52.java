package defpackage;

import com.json.vu;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v52 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ vu b;

    public /* synthetic */ v52(vu vuVar, int i) {
        this.a = i;
        this.b = vuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        vu vuVar = this.b;
        switch (i) {
            case 0:
                vu.b(vuVar);
                break;
            default:
                vu.a(vuVar);
                break;
        }
    }
}
