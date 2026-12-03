package com.inmobi.media;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yd implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ D5 b;

    public /* synthetic */ yd(D5 d5, int i) {
        this.a = i;
        this.b = d5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        D5 d5 = this.b;
        switch (i) {
            case 0:
                D5.b(d5);
                break;
            case 1:
                D5.c(d5);
                break;
            default:
                D5.a(d5);
                break;
        }
    }
}
