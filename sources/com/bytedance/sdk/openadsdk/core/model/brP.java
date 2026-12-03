package com.bytedance.sdk.openadsdk.core.model;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class brP {
    private long Lxb = 10000;
    private long LD = 10000;
    private long lk = 10;
    private long ZU = 20;
    private String JXs = "";

    public String JXs() {
        return this.JXs;
    }

    public void LD(long j) {
        if (j < 0) {
            this.LD = 20L;
        } else {
            this.LD = j;
        }
    }

    public void Lxb(long j) {
        if (j <= 0) {
            this.Lxb = 10L;
        } else {
            this.Lxb = j;
        }
    }

    public void ZU(long j) {
        if (j < 0) {
            this.ZU = 20L;
        } else {
            this.ZU = j;
        }
    }

    public void lk(long j) {
        if (j <= 0) {
            this.lk = 10L;
        } else {
            this.lk = j;
        }
    }

    public long LD() {
        return this.LD;
    }

    public long Lxb() {
        return this.Lxb;
    }

    public long ZU() {
        return this.ZU;
    }

    public long lk() {
        return this.lk;
    }

    public void Lxb(String str) {
        this.JXs = str;
    }
}
