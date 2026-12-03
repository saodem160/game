package com.xsolla.android.mobile;

import java.util.Locale;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class w2 implements Predicate {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w2(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                return CurrencyFormatter.lambda$format$0((Locale) obj3, (String) obj2, (CurrencyFormatter) obj);
            default:
                return ((XsollaEventManager) obj3).lambda$createJob$17((Long) obj2, (XsollaEventManager.QueryProfileHolder) obj);
        }
    }
}
