package com.inmobi.media;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class wf implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ C2787y5 b;

    public /* synthetic */ wf(C2787y5 c2787y5, int i) {
        this.a = i;
        this.b = c2787y5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        C2787y5 c2787y5 = this.b;
        switch (i) {
            case 0:
                C2787y5.b(c2787y5);
                break;
            case 1:
                C2787y5.a(c2787y5);
                break;
            default:
                C2787y5.c(c2787y5);
                break;
        }
    }
}
