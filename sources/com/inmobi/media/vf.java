package com.inmobi.media;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vf implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ C2783y1 b;

    public /* synthetic */ vf(C2783y1 c2783y1, int i) {
        this.a = i;
        this.b = c2783y1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        C2783y1 c2783y1 = this.b;
        switch (i) {
            case 0:
                C2783y1.d(c2783y1);
                break;
            case 1:
                C2783y1.g(c2783y1);
                break;
            case 2:
                C2783y1.e(c2783y1);
                break;
            case 3:
                C2783y1.f(c2783y1);
                break;
            default:
                C2783y1.c(c2783y1);
                break;
        }
    }
}
