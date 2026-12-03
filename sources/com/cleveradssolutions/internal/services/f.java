package com.cleveradssolutions.internal.services;

import defpackage.ul;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class f {
    public final int a;
    public final byte[] b;
    public final Throwable c;

    public /* synthetic */ f(int i, byte[] bArr, Throwable th, int i2) {
        this(i, (i2 & 2) != 0 ? null : bArr, (i2 & 4) != 0 ? null : th);
    }

    public final JSONObject a() {
        byte[] bArr = this.b;
        if (bArr == null) {
            return null;
        }
        try {
            if (bArr.length == 0) {
                return new JSONObject();
            }
            Object objNextValue = new JSONTokener(new String(bArr, ul.a)).nextValue();
            return objNextValue instanceof JSONObject ? (JSONObject) objNextValue : new JSONObject().put("data", objNextValue);
        } catch (Throwable unused) {
            return null;
        }
    }

    public f(int i, byte[] bArr, Throwable th) {
        this.a = i;
        this.b = bArr;
        this.c = th;
    }
}
