package com.cleveradssolutions.mediation;

import defpackage.ed;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends JSONObject {
    @Override // org.json.JSONObject
    public final int getInt(String str) throws ed {
        str.getClass();
        int iOptInt = optInt(str, 0);
        if (iOptInt != 0) {
            return iOptInt;
        }
        throw new ed(str);
    }

    @Override // org.json.JSONObject
    public final long getLong(String str) throws ed {
        str.getClass();
        long jOptLong = optLong(str, 0L);
        if (jOptLong != 0) {
            return jOptLong;
        }
        throw new ed(str);
    }

    @Override // org.json.JSONObject
    public final String getString(String str) throws ed {
        str.getClass();
        String strOptString = optString(str);
        strOptString.getClass();
        if (strOptString.length() != 0) {
            return strOptString;
        }
        throw new ed(str);
    }

    @Override // org.json.JSONObject
    public final Object opt(String str) {
        if (str == null) {
            return null;
        }
        return super.opt(str);
    }
}
