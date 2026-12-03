package com.xsolla.android.mobile;

import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h4 implements Function {
    public final /* synthetic */ int a;
    public final /* synthetic */ Class b;
    public final /* synthetic */ Class c;

    public /* synthetic */ h4(Class cls, Class cls2, int i) {
        this.a = i;
        this.b = cls;
        this.c = cls2;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                return GooglePlayBillingClientReflector.lambda$create$8(this.b, this.c, (Class) obj);
            default:
                return GooglePlayBillingClientReflector.lambda$create$4(this.b, this.c, (Class) obj);
        }
    }
}
