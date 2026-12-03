package com.xsolla.android.mobile;

import java.io.Serializable;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k5 implements InvocationHandler {
    public final /* synthetic */ int a;
    public final /* synthetic */ Serializable b;

    public /* synthetic */ k5(int i, Serializable serializable) {
        this.a = i;
        this.b = serializable;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return ReflectionProxyUtils.lambda$newNoOpProxy$1((Class[]) obj2, obj, method, objArr);
            default:
                return ReflectionProxyUtils.lambda$newNoOpProxy$0((Class) obj2, obj, method, objArr);
        }
    }
}
