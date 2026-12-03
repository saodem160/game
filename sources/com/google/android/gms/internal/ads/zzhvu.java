package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzhvu {
    public static final zzhvu zza = new zzhvu("SHA256");
    public static final zzhvu zzb = new zzhvu("SHA384");
    public static final zzhvu zzc = new zzhvu("SHA512");
    private final String zzd;

    private zzhvu(String str) {
        this.zzd = str;
    }

    public final String toString() {
        return this.zzd;
    }
}
