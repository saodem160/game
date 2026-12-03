package com.xsolla.android.mobile;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q3 implements Function {
    public final /* synthetic */ int a;
    public final /* synthetic */ CompletableFuture b;
    public final /* synthetic */ ExecutorService c;

    public /* synthetic */ q3(CompletableFuture completableFuture, ExecutorService executorService, int i) {
        this.a = i;
        this.b = completableFuture;
        this.c = executorService;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                return FutureUtils.lambda$concat$23(this.b, this.c, (List) obj);
            case 1:
                return FutureUtils.lambda$append$25(this.b, this.c, (List) obj);
            default:
                return FutureUtils.lambda$join$29(this.b, this.c, obj);
        }
    }
}
