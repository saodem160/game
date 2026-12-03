package com.bytedance.sdk.openadsdk.tD;

import com.json.x8;
import com.xsolla.android.mobile.BuildConfig;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public enum ZU {
    TYPE_2G("2g"),
    TYPE_3G(x8.a),
    TYPE_4G("4g"),
    TYPE_5G("5g"),
    TYPE_WIFI(x8.b),
    TYPE_MOBILE(BuildConfig.LIBRARY_NAME),
    TYPE_UNKNOWN("unknown");

    private String OY;

    ZU(String str) {
        this.OY = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.OY;
    }
}
