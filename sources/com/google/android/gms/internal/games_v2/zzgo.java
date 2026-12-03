package com.google.android.gms.internal.games_v2;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes2.dex */
final class zzgo extends zzgq {
    public zzgo() {
        super(null);
    }

    @Override // com.google.android.gms.internal.games_v2.zzgq
    public final zzgq zza(Comparable comparable, Comparable comparable2) {
        int iCompareTo = comparable.compareTo(comparable2);
        if (iCompareTo < 0) {
            return zzgq.zzb;
        }
        return iCompareTo > 0 ? zzgq.zzc : zzgq.zza;
    }

    @Override // com.google.android.gms.internal.games_v2.zzgq
    public final int zzb() {
        return 0;
    }
}
