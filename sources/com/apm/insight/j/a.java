package com.apm.insight.j;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Runnable {
    private Handler a;
    private final long b = 0;
    private final long c;

    public a(Handler handler, long j) {
        this.a = handler;
        this.c = j;
    }

    public final void a(long j) {
        Handler handler = this.a;
        if (j > 0) {
            handler.postDelayed(this, j);
        } else {
            handler.post(this);
        }
    }

    public final long b() {
        return this.c;
    }

    public final void a() {
        this.a.post(this);
    }
}
