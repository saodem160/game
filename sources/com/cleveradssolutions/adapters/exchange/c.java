package com.cleveradssolutions.adapters.exchange;

import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public String a;
    public String b;
    public Integer c;
    public HashMap d;

    public static c a(String str) {
        HashMap map;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.has("source") ? jSONObject.optString("source") : null;
            String strOptString2 = jSONObject.has("id") ? jSONObject.optString("id") : null;
            Integer numValueOf = jSONObject.has("atype") ? Integer.valueOf(jSONObject.optInt("atype")) : null;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ext");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                map = null;
                while (itKeys.hasNext()) {
                    map = new HashMap();
                    String next = itKeys.next();
                    map.put(next, jSONObjectOptJSONObject.getString(next));
                }
            } else {
                map = null;
            }
            c cVar = new c();
            cVar.a = strOptString;
            cVar.b = strOptString2;
            cVar.c = numValueOf;
            cVar.d = map;
            return cVar;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public final String toString() {
        HashMap map = this.d;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("source", this.a);
            jSONObject.put("id", this.b);
            jSONObject.put("atype", this.c);
            if (map != null && !map.isEmpty()) {
                jSONObject.put("ext", new JSONObject(map));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }
}
