package com.xsolla.android.mobile;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ CompletableFuture b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ ExecutorService d;

    public /* synthetic */ s3(CompletableFuture completableFuture, Runnable runnable, ExecutorService executorService, int i) {
        this.a = i;
        this.b = completableFuture;
        this.c = runnable;
        this.d = executorService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                FutureUtils.lambda$scheduleTimeout$41(this.b, this.c, this.d);
                break;
            default:
                FutureUtils.lambda$timeout$42(this.b, this.c, this.d);
                break;
        }
    }
}
