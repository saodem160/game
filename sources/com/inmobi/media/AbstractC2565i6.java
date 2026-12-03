package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.i6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2565i6 {
    public static final EnumC2551h6 a(String str) {
        str.getClass();
        if (str.equalsIgnoreCase("DEBUG")) {
            return EnumC2551h6.DEBUG;
        }
        if (str.equalsIgnoreCase("ERROR")) {
            return EnumC2551h6.ERROR;
        }
        if (str.equalsIgnoreCase("INFO")) {
            return EnumC2551h6.INFO;
        }
        return str.equalsIgnoreCase("STATE") ? EnumC2551h6.STATE : EnumC2551h6.ERROR;
    }
}
