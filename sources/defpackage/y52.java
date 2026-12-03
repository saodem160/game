package defpackage;

import com.json.wu;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y52 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ wu b;

    public /* synthetic */ y52(wu wuVar, int i) {
        this.a = i;
        this.b = wuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        wu wuVar = this.b;
        switch (i) {
            case 0:
                wu.a(wuVar);
                break;
            default:
                wu.b(wuVar);
                break;
        }
    }
}
