package com.xsolla.android.mobile;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j5 implements InvocationHandler {
    public final /* synthetic */ int a;
    public final /* synthetic */ Class b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j5(Class cls, Object obj, int i) {
        this.a = i;
        this.b = cls;
        this.c = obj;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        switch (this.a) {
            case 0:
                return ReflectionProxyUtils.lambda$newProxy$3(this.b, (InvocationHandler) this.c, obj, method, objArr);
            default:
                return ReflectionProxyUtils.lambda$newVoidListenerProxy$2(this.b, (Map) this.c, obj, method, objArr);
        }
    }
}
