package com.bytedance.sdk.openadsdk.component.OY;

import com.json.b9;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class Lxb {
    private long LD;
    private float Lxb;

    public long LD() {
        return this.LD;
    }

    public void Lxb(float f) {
        StringBuilder sb = new StringBuilder("setTotalTime() called with: time = [");
        sb.append(f);
        sb.append(b9.i.e);
        this.Lxb = f;
    }

    public float Lxb() {
        return this.Lxb;
    }

    public void Lxb(long j) {
        this.LD = j;
    }
}
