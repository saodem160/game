package com.fyber.inneractive.sdk.model.vast;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.model.vast.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class C2276a {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;

    public C2276a(String str, String str2, String str3) {
        String strTrim = str != null ? str.trim() : null;
        this.a = strTrim;
        String strTrim2 = str2 != null ? str2.trim() : null;
        this.b = strTrim2;
        String strTrim3 = str3 != null ? str3.trim() : null;
        this.c = strTrim3;
        this.d = (TextUtils.isEmpty(strTrim) || TextUtils.isEmpty(strTrim2) || TextUtils.isEmpty(strTrim3) || !strTrim3.contains("[TIME]")) ? false : true;
    }
}
