package com.inmobi.media;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class he implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ M5 b;

    public /* synthetic */ he(M5 m5, int i) {
        this.a = i;
        this.b = m5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        M5 m5 = this.b;
        switch (i) {
            case 0:
                M5.c(m5);
                break;
            case 1:
                M5.a(m5);
                break;
            default:
                M5.b(m5);
                break;
        }
    }
}
