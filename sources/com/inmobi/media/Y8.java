package com.inmobi.media;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final class Y8 {
    private int maxBatchSize;
    private int minBatchSize;
    private long retryInterval;

    public final boolean a(int i) {
        int i2;
        int i3 = this.maxBatchSize;
        return i3 <= i && this.retryInterval > 0 && i3 > 0 && (i2 = this.minBatchSize) > 0 && i2 <= i3;
    }

    public final int b() {
        return this.minBatchSize;
    }

    public final long c() {
        return this.retryInterval;
    }

    public final void b(int i) {
        this.maxBatchSize = i;
    }

    public final void c(int i) {
        this.minBatchSize = i;
    }

    public final int a() {
        return this.maxBatchSize;
    }

    public final void a(long j) {
        this.retryInterval = j;
    }
}
