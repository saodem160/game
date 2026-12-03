package com.bytedance.adsdk.LD.lc;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class ZU {
    private int LD;
    private float Lxb;

    public void Lxb(float f) {
        float f2 = this.Lxb + f;
        this.Lxb = f2;
        int i = this.LD + 1;
        this.LD = i;
        if (i == Integer.MAX_VALUE) {
            this.Lxb = f2 / 2.0f;
            this.LD = i / 2;
        }
    }
}
