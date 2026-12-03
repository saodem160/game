package defpackage;

import com.json.vl;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t52 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ vl b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ t52(vl vlVar, Runnable runnable, int i) {
        this.a = i;
        this.b = vlVar;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Runnable runnable = this.c;
        vl vlVar = this.b;
        switch (i) {
            case 0:
                vl.b(vlVar, runnable);
                break;
            default:
                vl.a(vlVar, runnable);
                break;
        }
    }
}
