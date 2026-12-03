package com.xsolla.android.mobile;

import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ AsyncRetryScheduler.Canceller b;
    public final /* synthetic */ CompletableFuture c;
    public final /* synthetic */ Supplier d;
    public final /* synthetic */ AsyncRetryScheduler.IRetryAttempt e;

    public /* synthetic */ a(AsyncRetryScheduler.Canceller canceller, CompletableFuture completableFuture, Supplier supplier, AsyncRetryScheduler.IRetryAttempt iRetryAttempt) {
        this.b = canceller;
        this.c = completableFuture;
        this.d = supplier;
        this.e = iRetryAttempt;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        AsyncRetryScheduler.IRetryAttempt iRetryAttempt = this.e;
        Supplier supplier = this.d;
        CompletableFuture completableFuture = this.c;
        AsyncRetryScheduler.Canceller canceller = this.b;
        switch (i) {
            case 0:
                AsyncRetryScheduler.lambda$runImpl$0(iRetryAttempt, canceller, supplier, completableFuture);
                break;
            default:
                AsyncRetryScheduler.lambda$runImpl$5(canceller, completableFuture, supplier, iRetryAttempt);
                break;
        }
    }

    public /* synthetic */ a(AsyncRetryScheduler.IRetryAttempt iRetryAttempt, AsyncRetryScheduler.Canceller canceller, Supplier supplier, CompletableFuture completableFuture) {
        this.e = iRetryAttempt;
        this.b = canceller;
        this.d = supplier;
        this.c = completableFuture;
    }
}
