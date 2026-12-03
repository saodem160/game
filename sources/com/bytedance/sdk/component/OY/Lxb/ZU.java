package com.bytedance.sdk.component.OY.Lxb;

import com.bytedance.sdk.component.OY.Lxb.lk;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class ZU<T extends lk> {
    private BlockingQueue<T> LD = new LinkedBlockingQueue();
    private int Lxb;

    private ZU(int i) {
        this.Lxb = i;
    }

    public boolean Lxb(T t) {
        if (t == null) {
            return false;
        }
        t.Lxb();
        if (this.LD.size() >= this.Lxb) {
            return false;
        }
        return this.LD.offer(t);
    }

    public T Lxb() {
        return this.LD.poll();
    }

    public static ZU Lxb(int i) {
        return new ZU(i);
    }
}
