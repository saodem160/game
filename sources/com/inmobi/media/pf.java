package com.inmobi.media;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pf implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ C2759w5 b;

    public /* synthetic */ pf(C2759w5 c2759w5, int i) {
        this.a = i;
        this.b = c2759w5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        C2759w5 c2759w5 = this.b;
        switch (i) {
            case 0:
                C2759w5.b(c2759w5);
                break;
            case 1:
                C2759w5.c(c2759w5);
                break;
            case 2:
                C2759w5.d(c2759w5);
                break;
            default:
                C2759w5.e(c2759w5);
                break;
        }
    }
}
