package com.pgl.ssdk;

import com.pgl.ssdk.y0;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public class z0<T extends y0> {
    private int a;
    private BlockingQueue<T> b = new LinkedBlockingQueue();

    private z0(int i) {
        this.a = i;
    }

    public T a() {
        return this.b.poll();
    }

    public static z0 a(int i) {
        return new z0(i);
    }
}
