package com.bytedance.sdk.component.QAg.Lxb;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class Lxb {
    private static volatile Lxb LD;
    private volatile LD Lxb;

    private Lxb() {
    }

    public static Lxb Lxb() {
        if (LD == null) {
            synchronized (Lxb.class) {
                try {
                    if (LD == null) {
                        LD = new Lxb();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return LD;
    }

    public LD LD() {
        return this.Lxb;
    }

    public void Lxb(LD ld) {
        this.Lxb = ld;
    }
}
