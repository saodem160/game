package com.google.android.gms.nearby.connection;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zzr {
    public static String zza(int i) {
        if (i == 0) {
            return "UNKNOWN";
        }
        if (i != 1) {
            return i != 2 ? "OTHER" : "Secondary";
        }
        return "Main";
    }
}
