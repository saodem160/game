package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzgwz {
    private static final zzgwz zza = new zzgwx();
    private static final zzgwz zzb = new zzgwy(-1);
    private static final zzgwz zzc = new zzgwy(1);

    public /* synthetic */ zzgwz(byte[] bArr) {
    }

    public static zzgwz zzg() {
        return zza;
    }

    public abstract zzgwz zza(Object obj, Object obj2, Comparator comparator);

    public abstract zzgwz zzb(int i, int i2);

    public abstract zzgwz zzc(boolean z, boolean z2);

    public abstract zzgwz zzd(boolean z, boolean z2);

    public abstract int zze();
}
