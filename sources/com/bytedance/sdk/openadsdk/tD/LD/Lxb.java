package com.bytedance.sdk.openadsdk.tD.LD;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class Lxb {
    private List<C0132Lxb> LD;
    private String Lxb;
    private List<C0132Lxb> lk;

    public static Lxb LD(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Lxb lxb = new Lxb();
            lxb.Lxb(jSONObject.optString("version"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("resources");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    C0132Lxb c0132LxbLxb = C0132Lxb.Lxb(jSONArrayOptJSONArray.optJSONObject(i));
                    if (c0132LxbLxb != null) {
                        if (c0132LxbLxb.lk == 1) {
                            arrayList.add(c0132LxbLxb);
                        } else if (c0132LxbLxb.lk == 2 && arrayList2.size() < 10) {
                            arrayList2.add(c0132LxbLxb);
                        }
                    }
                }
            }
            lxb.Lxb(arrayList);
            lxb.LD(arrayList2);
            return lxb;
        } catch (JSONException unused) {
            return null;
        }
    }

    public void Lxb(String str) {
        this.Lxb = str;
    }

    public List<C0132Lxb> lk() {
        return this.lk;
    }

    public void Lxb(List<C0132Lxb> list) {
        this.LD = list;
    }

    public String Lxb() {
        return this.Lxb;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.tD.LD.Lxb$Lxb, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
    public static class C0132Lxb {
        private String LD;
        private String Lxb;
        private int lk;

        public static C0132Lxb Lxb(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            C0132Lxb c0132Lxb = new C0132Lxb();
            c0132Lxb.Lxb = jSONObject.optString("url");
            c0132Lxb.LD = jSONObject.optString("md5");
            c0132Lxb.lk = jSONObject.optInt("type");
            return c0132Lxb;
        }

        public boolean equals(Object obj) {
            String str;
            if (!(obj instanceof C0132Lxb)) {
                return this == obj;
            }
            String str2 = this.Lxb;
            if (str2 != null) {
                C0132Lxb c0132Lxb = (C0132Lxb) obj;
                if (str2.equals(c0132Lxb.Lxb) && (str = this.LD) != null && str.equals(c0132Lxb.LD)) {
                    return true;
                }
            }
            return false;
        }

        public String Lxb() {
            return this.Lxb;
        }
    }

    public List<C0132Lxb> LD() {
        return this.LD;
    }

    public void LD(List<C0132Lxb> list) {
        this.lk = list;
    }
}
