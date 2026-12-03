package com.inmobi.media;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hf implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AbstractC2696rc b;
    public final /* synthetic */ Map c;

    public /* synthetic */ hf(AbstractC2696rc abstractC2696rc, Map map, int i) {
        this.a = i;
        this.b = abstractC2696rc;
        this.c = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Map map = this.c;
        AbstractC2696rc abstractC2696rc = this.b;
        switch (i) {
            case 0:
                AbstractC2696rc.b(abstractC2696rc, map);
                break;
            default:
                AbstractC2696rc.a(abstractC2696rc, map);
                break;
        }
    }
}
