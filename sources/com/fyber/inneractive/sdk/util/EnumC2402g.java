package com.fyber.inneractive.sdk.util;

import java.util.Locale;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.util.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC2402g {
    DISPLAY("DISPLAY"),
    VIDEO_CTA("VIDEO_CTA"),
    VIDEO_CLICK("VIDEO_CLICK"),
    VAST_ENDCARD("VAST_ENDCARD"),
    DEFAULT_ENDCARD("DEFAULT_ENDCARD"),
    VIDEO_APP_INFO("VIDEO_APP_INFO"),
    FMP_ENDCARD("FMP_ENDCARD"),
    STORE_PROMO_CTA("STORE_PROMO_CTA");

    private final String key;
    private String mVersion = "";
    private int mOrderShown = 0;

    EnumC2402g(String str) {
        this.key = str;
    }

    public final void a(String str) {
        this.mVersion = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        int i;
        if ((this != FMP_ENDCARD || (i = this.mOrderShown) != 1) && (i = this.mOrderShown) != 2) {
            return this.key;
        }
        Locale locale = Locale.US;
        return this.key + "_" + i;
    }

    public final String a() {
        return this.mVersion;
    }

    public final void a(int i) {
        this.mOrderShown = i;
    }
}
