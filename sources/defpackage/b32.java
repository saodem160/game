package defpackage;

import com.applovin.impl.sdk.d;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b32 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ d b;

    public /* synthetic */ b32(d dVar, int i) {
        this.a = i;
        this.b = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        d dVar = this.b;
        switch (i) {
            case 0:
                dVar.c();
                break;
            default:
                dVar.d();
                break;
        }
    }
}
