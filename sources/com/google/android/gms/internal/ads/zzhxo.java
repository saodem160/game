package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzhxo {
    public static final zzhxo zza = new zzhxo("SHA256");
    public static final zzhxo zzb = new zzhxo("SHA384");
    public static final zzhxo zzc = new zzhxo("SHA512");
    private final String zzd;

    private zzhxo(String str) {
        this.zzd = str;
    }

    public final String toString() {
        return this.zzd;
    }
}
