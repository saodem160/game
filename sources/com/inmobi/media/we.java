package com.inmobi.media;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class we implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ C2539g8 b;

    public /* synthetic */ we(C2539g8 c2539g8, int i) {
        this.a = i;
        this.b = c2539g8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        C2539g8 c2539g8 = this.b;
        switch (i) {
            case 0:
                C2539g8.a(c2539g8);
                break;
            case 1:
                C2539g8.c(c2539g8);
                break;
            default:
                C2539g8.b(c2539g8);
                break;
        }
    }
}
