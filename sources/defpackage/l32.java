package defpackage;

import com.json.ev;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l32 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ev b;

    public /* synthetic */ l32(ev evVar, int i) {
        this.a = i;
        this.b = evVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        ev evVar = this.b;
        switch (i) {
            case 0:
                ev.b(evVar);
                break;
            default:
                ev.a(evVar);
                break;
        }
    }
}
