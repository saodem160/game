package com.bytedance.sdk.component.OY;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public abstract class OY implements Comparable<OY>, Runnable {
    private String LD;
    private int Lxb;

    public OY(String str, int i) {
        this.Lxb = 0;
        this.Lxb = i == 0 ? 5 : i;
        this.LD = str;
    }

    @Override // java.lang.Comparable
    public int compareTo(OY oy) {
        if (getPriority() < oy.getPriority()) {
            return 1;
        }
        return getPriority() >= oy.getPriority() ? -1 : 0;
    }

    public String getName() {
        return this.LD;
    }

    public int getPriority() {
        return this.Lxb;
    }

    public void setPriority(int i) {
        this.Lxb = i;
    }

    public OY(String str) {
        this.Lxb = 5;
        this.LD = str;
    }
}
