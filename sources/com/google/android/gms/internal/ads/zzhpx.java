package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzhpx {
    public static final zzhpx zza = new zzhpx("SHA1");
    public static final zzhpx zzb = new zzhpx("SHA224");
    public static final zzhpx zzc = new zzhpx("SHA256");
    public static final zzhpx zzd = new zzhpx("SHA384");
    public static final zzhpx zze = new zzhpx("SHA512");
    private final String zzf;

    private zzhpx(String str) {
        this.zzf = str;
    }

    public final String toString() {
        return this.zzf;
    }
}
