package com.json;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public class rt {
    private final JSONObject a;

    public rt(JSONObject jSONObject) {
        this.a = jSONObject == null ? new JSONObject() : jSONObject;
    }

    public boolean a() {
        return this.a.optBoolean("uxt", false);
    }

    public boolean b() {
        return this.a.optBoolean(b9.a.o, false);
    }

    public boolean c() {
        return this.a.optBoolean(b9.a.p, false);
    }

    public boolean d() {
        return this.a.optBoolean(b9.a.l, false);
    }

    public boolean e() {
        return this.a.optBoolean(b9.a.n, false);
    }
}
