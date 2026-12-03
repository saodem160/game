package com.xsolla.android.mobile;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e5 implements Function {
    public final /* synthetic */ int a;
    public final /* synthetic */ Optional b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ ExecutorService e;
    public final /* synthetic */ PagedFetcher.ICallback f;

    public /* synthetic */ e5(Optional optional, int i, int i2, ExecutorService executorService, PagedFetcher.ICallback iCallback, int i3) {
        this.a = i3;
        this.b = optional;
        this.c = i;
        this.d = i2;
        this.e = executorService;
        this.f = iCallback;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                return PagedFetcher.lambda$fetch$2(this.b, this.c, this.d, this.e, this.f, (List) obj);
            default:
                return PagedFetcher.lambda$fetch$4(this.b, this.c, this.d, this.e, this.f, (PagedFetcher.FetchResult) obj);
        }
    }
}
