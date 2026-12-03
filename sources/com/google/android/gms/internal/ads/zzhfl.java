package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzhfl {
    public static final zzhfl zza = new zzhfl("UNKNOWN_KEYMATERIAL");
    public static final zzhfl zzb = new zzhfl("SYMMETRIC");
    public static final zzhfl zzc = new zzhfl("ASYMMETRIC_PRIVATE");
    public static final zzhfl zzd = new zzhfl("ASYMMETRIC_PUBLIC");
    public static final zzhfl zze = new zzhfl("REMOTE");
    private final String zzf;

    private zzhfl(String str) {
        this.zzf = str;
    }

    public final String toString() {
        return this.zzf;
    }
}
