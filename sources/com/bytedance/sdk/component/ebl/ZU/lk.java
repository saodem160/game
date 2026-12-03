package com.bytedance.sdk.component.ebl.ZU;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class lk {
    private LD LD;
    private Lxb Lxb;

    /* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
    public interface LD {
    }

    /* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
    public enum Lxb {
        DEBUG,
        INFO,
        ERROR,
        OFF
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.ebl.ZU.lk$lk, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
    public static class C0078lk {
        private static final lk Lxb = new lk();
    }

    private lk() {
        this.Lxb = Lxb.OFF;
        this.LD = new com.bytedance.sdk.component.ebl.ZU.LD();
    }

    public static void Lxb(Lxb lxb) {
        synchronized (lk.class) {
            C0078lk.Lxb.Lxb = lxb;
        }
    }
}
