package com.bytedance.adsdk.LD.ebl;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class lk {
    private float LD;
    private float Lxb;

    public lk(float f, float f2) {
        this.Lxb = f;
        this.LD = f2;
    }

    public boolean LD(float f, float f2) {
        return this.Lxb == f && this.LD == f2;
    }

    public void Lxb(float f, float f2) {
        this.Lxb = f;
        this.LD = f2;
    }

    public String toString() {
        return Lxb() + "x" + LD();
    }

    public float Lxb() {
        return this.Lxb;
    }

    public lk() {
        this(1.0f, 1.0f);
    }

    public float LD() {
        return this.LD;
    }
}
