package com.bytedance.adsdk.Lxb.LD.ZU;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public enum Lxb implements JXs {
    TRUE,
    FALSE,
    NULL;

    private static final Map<String, Lxb> ZU = new HashMap(128);

    static {
        for (Lxb lxb : values()) {
            ZU.put(lxb.name().toLowerCase(), lxb);
        }
    }

    public static Lxb Lxb(String str) {
        return ZU.get(str.toLowerCase());
    }
}
