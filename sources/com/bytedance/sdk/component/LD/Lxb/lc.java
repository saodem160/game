package com.bytedance.sdk.component.LD.Lxb;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class lc {
    private final String[] Lxb;

    public lc(String[] strArr) {
        this.Lxb = strArr;
    }

    public String LD(int i) {
        return this.Lxb[(i * 2) + 1];
    }

    public String Lxb(int i) {
        return this.Lxb[i * 2];
    }

    public int Lxb() {
        return this.Lxb.length / 2;
    }
}
