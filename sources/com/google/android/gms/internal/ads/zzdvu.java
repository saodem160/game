package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes2.dex */
final class zzdvu implements zzbqh {
    final /* synthetic */ zzdvv zza;
    private final WeakReference zzb;
    private final String zzc;
    private final zzbqh zzd;

    public /* synthetic */ zzdvu(zzdvv zzdvvVar, WeakReference weakReference, String str, zzbqh zzbqhVar, byte[] bArr) {
        Objects.requireNonNull(zzdvvVar);
        this.zza = zzdvvVar;
        this.zzb = weakReference;
        this.zzc = str;
        this.zzd = zzbqhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbqh
    public final void zza(Object obj, Map map) {
        Object obj2 = this.zzb.get();
        if (obj2 == null) {
            this.zza.zze(this.zzc, this);
        } else {
            this.zzd.zza(obj2, map);
        }
    }
}
