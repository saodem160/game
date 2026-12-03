package com.fyber.inneractive.sdk.util;

import com.fyber.inneractive.sdk.config.AbstractC2240k;
import com.google.android.gms.measurement.AppMeasurement;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k0 {
    public static boolean a(String str) {
        int i = AbstractC2240k.a;
        String property = System.getProperty("ia.testEnvironmentConfiguration.response");
        return property != null && property.trim().length() > 0 && str != null && str.toLowerCase().startsWith("fyberInternalTesting".toLowerCase()) && str.contains(AppMeasurement.CRASH_ORIGIN);
    }
}
