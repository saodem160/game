package com.google.android.play.core.hsdp.service;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
final class zza {
    public static int zza(Activity activity, int i) {
        return (int) ((i * activity.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int zzb(Activity activity) {
        return zza(activity, activity.getResources().getConfiguration().screenHeightDp);
    }

    public static int zzc(Activity activity) {
        return zza(activity, activity.getResources().getConfiguration().screenWidthDp);
    }
}
