package com.inmobi.media;

import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.inmobi.media.mc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2627mc {
    public final byte a;
    public HashMap b = new LinkedHashMap();

    public C2627mc(byte b) {
        this.a = b;
    }

    public final Object a(String str, Class cls) {
        str.getClass();
        cls.getClass();
        Object obj = this.b.get(str);
        if (cls.isInstance(obj)) {
            return cls.cast(obj);
        }
        return null;
    }
}
