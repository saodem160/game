package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzhgk {
    public static final zzhgk zza = new zzhgk("SHA1");
    public static final zzhgk zzb = new zzhgk("SHA224");
    public static final zzhgk zzc = new zzhgk("SHA256");
    public static final zzhgk zzd = new zzhgk("SHA384");
    public static final zzhgk zze = new zzhgk("SHA512");
    private final String zzf;

    private zzhgk(String str) {
        this.zzf = str;
    }

    public final String toString() {
        return this.zzf;
    }
}
