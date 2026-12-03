package com.fyber.inneractive.sdk.config;

import java.util.HashMap;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.config.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class C2241l {
    public final HashMap a = new HashMap();

    public final boolean a() {
        try {
            if (this.a.containsKey("dsos")) {
                return Boolean.parseBoolean((String) this.a.get("dsos"));
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
