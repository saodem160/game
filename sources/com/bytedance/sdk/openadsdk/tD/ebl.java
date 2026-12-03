package com.bytedance.sdk.openadsdk.tD;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class ebl {
    private static Lxb Lxb;

    /* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
    public interface Lxb {
        void Lxb(String str, String str2, Throwable th);
    }

    public static void Lxb(String str, String str2, Throwable th) {
        if (Lxb == null) {
            return;
        }
        if (th == null) {
            th = new Throwable();
        }
        Lxb.Lxb(str, str2, th);
    }

    public static boolean Lxb() {
        return Lxb != null;
    }

    public static void Lxb(Lxb lxb) {
        Lxb = lxb;
    }
}
