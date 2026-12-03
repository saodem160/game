package com.xsolla.android.mobile;

import android.content.IntentFilter;
import java.util.Currency;
import java.util.Locale;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class y2 implements Predicate {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ y2(String str, int i) {
        this.a = i;
        this.b = str;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.a;
        String str = this.b;
        switch (i) {
            case 0:
                return CurrencyFormatter.Cache.lambda$isMatchingCurrency$7(str, (Currency) obj);
            case 1:
                return CurrencyFormatter.Cache.lambda$getNearestFormatterForCurrencyCode$0(str, (Locale) obj);
            case 2:
                return CurrencyFormatter.Cache.lambda$getNearestFormatterForCurrencyCode$1(str, (Locale) obj);
            case 3:
                return CustomTrustedWebActivitySystemBarColorPredictor.lambda$hasCategory$3(str, (IntentFilter) obj);
            case 4:
                return LocaleInfo.Cache.lambda$getLocaleByISOCode$0(str, (Locale) obj);
            default:
                return XsollaPurchaseManagerEvents.lambda$consume$10(str, (String) obj);
        }
    }
}
