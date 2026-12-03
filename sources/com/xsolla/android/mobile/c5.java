package com.xsolla.android.mobile;

import java.util.function.BinaryOperator;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c5 implements BinaryOperator {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ c5(String str, int i) {
        this.a = i;
        this.b = str;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        int i = this.a;
        String str = (String) obj;
        String str2 = (String) obj2;
        String str3 = this.b;
        switch (i) {
            case 0:
                return ListUtils.lambda$reduceToString$2(str3, str, str2);
            default:
                return ListUtils.lambda$reduceToString$1(str3, str, str2);
        }
    }
}
