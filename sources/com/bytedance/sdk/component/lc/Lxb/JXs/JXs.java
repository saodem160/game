package com.bytedance.sdk.component.lc.Lxb.JXs;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public abstract class JXs implements Comparable<JXs>, Runnable {
    private String lk;
    private int Lxb = 5;
    private String LD = UUID.randomUUID().toString() + "-" + String.valueOf(System.nanoTime());

    public JXs(String str) {
        this.lk = str;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: Lxb, reason: merged with bridge method [inline-methods] */
    public int compareTo(JXs jXs) {
        if (Lxb() < jXs.Lxb()) {
            return 1;
        }
        return Lxb() >= jXs.Lxb() ? -1 : 0;
    }

    public int Lxb() {
        return this.Lxb;
    }

    public void Lxb(int i) {
        this.Lxb = i;
    }
}
