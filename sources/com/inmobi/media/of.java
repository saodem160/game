package com.inmobi.media;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class of implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ C2748v8 b;

    public /* synthetic */ of(C2748v8 c2748v8, int i) {
        this.a = i;
        this.b = c2748v8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        C2748v8 c2748v8 = this.b;
        switch (i) {
            case 0:
                C2748v8.a(c2748v8);
                break;
            default:
                C2748v8.b(c2748v8);
                break;
        }
    }
}
