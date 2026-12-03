package com.xsolla.android.mobile;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.function.BinaryOperator;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z3 implements BinaryOperator {
    public final /* synthetic */ int a;
    public final /* synthetic */ ExecutorService b;

    public /* synthetic */ z3(ExecutorService executorService, int i) {
        this.a = i;
        this.b = executorService;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        int i = this.a;
        CompletableFuture completableFuture = (CompletableFuture) obj;
        CompletableFuture completableFuture2 = (CompletableFuture) obj2;
        ExecutorService executorService = this.b;
        switch (i) {
            case 0:
                return FutureUtils.lambda$join$27(executorService, completableFuture, completableFuture2);
            default:
                return FutureUtils.lambda$sequence$31(executorService, completableFuture, completableFuture2);
        }
    }
}
