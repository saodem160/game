package com.inmobi.media;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ee implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ E0 b;

    public /* synthetic */ ee(E0 e0, int i) {
        this.a = i;
        this.b = e0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        E0 e0 = this.b;
        switch (i) {
            case 0:
                E0.d(e0);
                break;
            case 1:
                C2768x0.b(e0);
                break;
            default:
                C2768x0.a(e0);
                break;
        }
    }
}
