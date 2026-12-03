package com.inmobi.media;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class se implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ C2482c7 b;

    public /* synthetic */ se(C2482c7 c2482c7, int i) {
        this.a = i;
        this.b = c2482c7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        C2482c7 c2482c7 = this.b;
        switch (i) {
            case 0:
                C2482c7.a(c2482c7);
                break;
            case 1:
                C2482c7.d(c2482c7);
                break;
            case 2:
                C2482c7.b(c2482c7);
                break;
            default:
                C2482c7.e(c2482c7);
                break;
        }
    }
}
