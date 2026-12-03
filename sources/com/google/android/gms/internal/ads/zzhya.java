package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzhya {
    public static final zzhya zza = new zzhya("SHA256");
    public static final zzhya zzb = new zzhya("SHA384");
    public static final zzhya zzc = new zzhya("SHA512");
    private final String zzd;

    private zzhya(String str) {
        this.zzd = str;
    }

    public final String toString() {
        return this.zzd;
    }
}
