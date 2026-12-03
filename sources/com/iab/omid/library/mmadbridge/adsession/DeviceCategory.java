package com.iab.omid.library.mmadbridge.adsession;

import com.fyber.inneractive.sdk.external.InneractiveMediationNameConsts;
import com.xsolla.android.mobile.BuildConfig;

/* JADX INFO: loaded from: classes3.dex */
public enum DeviceCategory {
    CTV("ctv"),
    MOBILE(BuildConfig.LIBRARY_NAME),
    OTHER(InneractiveMediationNameConsts.OTHER);

    private final String deviceCategory;

    DeviceCategory(String str) {
        this.deviceCategory = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.deviceCategory;
    }
}
