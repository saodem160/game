package com.xsolla.android.mobile;

import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i4 implements Function {
    public final /* synthetic */ int a;
    public final /* synthetic */ Class b;

    public /* synthetic */ i4(Class cls, int i) {
        this.a = i;
        this.b = cls;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.a;
        Class cls = this.b;
        Class cls2 = (Class) obj;
        switch (i) {
            case 0:
                return GooglePlayBillingClientReflector.lambda$create$9(cls, cls2);
            default:
                return GooglePlayBillingClientReflector.lambda$create$5(cls, cls2);
        }
    }
}
