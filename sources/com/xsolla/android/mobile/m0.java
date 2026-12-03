package com.xsolla.android.mobile;

import java.util.concurrent.CompletableFuture;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ CompletableFuture b;

    public /* synthetic */ m0(CompletableFuture completableFuture, int i) {
        this.a = i;
        this.b = completableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        CompletableFuture completableFuture = this.b;
        switch (i) {
            case 0:
                completableFuture.complete(null);
                break;
            default:
                BillingClientImplXsolla.lambda$createOrderAsync$193(completableFuture);
                break;
        }
    }
}
