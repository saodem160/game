package com.inmobi.media;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class P7 {
    public static Q7 a() {
        synchronized (Q7.d) {
            Q7 q7 = Q7.e;
            if (q7 == null) {
                return new Q7();
            }
            Q7.e = q7.c;
            q7.c = null;
            Q7.f--;
            return q7;
        }
    }
}
