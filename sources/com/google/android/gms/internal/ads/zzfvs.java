package com.google.android.gms.internal.ads;

import com.fyber.inneractive.sdk.external.InneractiveMediationNameConsts;
import com.xsolla.android.mobile.BuildConfig;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes2.dex */
public enum zzfvs {
    CTV("ctv"),
    MOBILE(BuildConfig.LIBRARY_NAME),
    OTHER(InneractiveMediationNameConsts.OTHER);

    private final String zzd;

    zzfvs(String str) {
        this.zzd = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.zzd;
    }
}
