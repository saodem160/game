package com.bytedance.sdk.component.OY;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class ebl<V> extends FutureTask<V> implements Comparable<ebl<V>> {
    private int LD;
    private int Lxb;

    public ebl(Callable<V> callable, int i, int i2) {
        super(callable);
        this.Lxb = i == -1 ? 5 : i;
        this.LD = i2;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: Lxb, reason: merged with bridge method [inline-methods] */
    public int compareTo(ebl eblVar) {
        if (Lxb() < eblVar.Lxb()) {
            return 1;
        }
        return Lxb() > eblVar.Lxb() ? -1 : 0;
    }

    public ebl(Runnable runnable, V v, int i, int i2) {
        super(runnable, v);
        this.Lxb = i == -1 ? 5 : i;
        this.LD = i2;
    }

    public int Lxb() {
        return this.Lxb;
    }
}
