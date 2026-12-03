package com.json;

import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public class pv {
    private int b = 4;
    private int c = 4;
    private HashMap<String, Boolean> a = new a();

    /* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
    public class a extends HashMap<String, Boolean> {
        public a() {
            put(ug.k, Boolean.valueOf(pv.this.b == 0));
            put(ug.l, Boolean.valueOf(pv.this.c == 0));
            Boolean bool = Boolean.FALSE;
            put(ug.m, bool);
            put(ug.n, bool);
        }
    }

    public void a(String str, int i, boolean z) {
        boolean z2 = false;
        if (this.a.containsKey(str)) {
            this.a.put(str, Boolean.valueOf(i == 0));
        }
        this.a.put(ug.m, Boolean.valueOf(z));
        if ((this.a.get(ug.l).booleanValue() || this.a.get(ug.k).booleanValue()) && this.a.get(ug.m).booleanValue()) {
            z2 = true;
        }
        this.a.put(ug.n, Boolean.valueOf(z2));
    }

    public JSONObject a() {
        return new JSONObject(this.a);
    }
}
