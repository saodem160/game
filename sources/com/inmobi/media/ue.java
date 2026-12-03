package com.inmobi.media;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ue implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ C2513ea b;

    public /* synthetic */ ue(C2513ea c2513ea, int i) {
        this.a = i;
        this.b = c2513ea;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        C2513ea c2513ea = this.b;
        switch (i) {
            case 0:
                C2513ea.a(c2513ea);
                break;
            default:
                C2513ea.b(c2513ea);
                break;
        }
    }
}
