package com.inmobi.media;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gf implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AbstractC2696rc b;

    public /* synthetic */ gf(AbstractC2696rc abstractC2696rc, int i) {
        this.a = i;
        this.b = abstractC2696rc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        AbstractC2696rc abstractC2696rc = this.b;
        switch (i) {
            case 0:
                AbstractC2696rc.c(abstractC2696rc);
                break;
            case 1:
                AbstractC2696rc.a(abstractC2696rc);
                break;
            default:
                AbstractC2696rc.b(abstractC2696rc);
                break;
        }
    }
}
