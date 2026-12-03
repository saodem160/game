package com.xsolla.android.mobile;

import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c6 implements Predicate {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;

    public /* synthetic */ c6(long j, int i) {
        this.a = i;
        this.b = j;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.a) {
            case 0:
                return XsollaOrderStatusCache.CacheEntry.a(this.b, (XsollaOrderStatusCache.CacheEntry) obj);
            default:
                return XsollaPurchaseManagerEvents.lambda$consume$6(this.b, (Long) obj);
        }
    }
}
