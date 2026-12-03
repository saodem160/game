package com.fyber.inneractive.sdk.util;

import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.xsolla.android.mobile.ConfigWithoutIntegration;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public abstract class C {
    public static String a(int i) {
        if (i <= 0) {
            return "00:00:00.000";
        }
        long j = i;
        long j2 = j / ConfigWithoutIntegration.Common.DEFAULT_PRODUCT_CACHE_TTL_MILLIS;
        TimeUnit timeUnit = TimeUnit.HOURS;
        long millis = (j - timeUnit.toMillis(j2)) / ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
        long millis2 = j - timeUnit.toMillis(j2);
        TimeUnit timeUnit2 = TimeUnit.MINUTES;
        long millis3 = (millis2 - timeUnit2.toMillis(millis)) / 1000;
        return String.format("%02d:%02d:%02d.%03d", Long.valueOf(j2), Long.valueOf(millis), Long.valueOf(millis3), Long.valueOf(((j - timeUnit.toMillis(j2)) - timeUnit2.toMillis(millis)) - TimeUnit.SECONDS.toMillis(millis3)));
    }
}
