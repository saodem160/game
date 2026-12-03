package com.xsolla.android.mobile;

import java.util.List;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n2 implements Supplier {
    public final /* synthetic */ int a;
    public final /* synthetic */ List b;

    public /* synthetic */ n2(List list, int i) {
        this.a = i;
        this.b = list;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i = this.a;
        List list = this.b;
        switch (i) {
            case 0:
                return BrowserUtils.lambda$pickCustomTabsBrowserPackageNameAsync$0(list);
            case 1:
                return ListUtils.lambda$collect$9(list);
            case 2:
                return ListUtils.lambda$ejectFirst$4(list);
            default:
                return PagedFetcher.lambda$fetch$1(list);
        }
    }
}
