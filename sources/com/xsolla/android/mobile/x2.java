package com.xsolla.android.mobile;

import java.util.Locale;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x2 implements Function {
    public final /* synthetic */ int a;
    public final /* synthetic */ CurrencyFormatter.Cache b;

    public /* synthetic */ x2(CurrencyFormatter.Cache cache, int i) {
        this.a = i;
        this.b = cache;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.a;
        CurrencyFormatter.Cache cache = this.b;
        switch (i) {
            case 0:
                return cache.lambda$getNearestFormatterForCurrencyCode$3((String) obj);
            default:
                return cache.get((Locale) obj);
        }
    }
}
