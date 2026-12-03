package com.bytedance.sdk.openadsdk.eK.LD;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class Lxb {
    private final int LD;
    private final int Lxb;
    private final float lk;

    public Lxb(int i, int i2, float f) {
        this.Lxb = i;
        this.LD = i2;
        this.lk = f;
    }

    public static JSONObject Lxb(Lxb lxb) throws Throwable {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", lxb.Lxb);
        jSONObject.put("height", lxb.LD);
        jSONObject.put("alpha", lxb.lk);
        return jSONObject;
    }
}
