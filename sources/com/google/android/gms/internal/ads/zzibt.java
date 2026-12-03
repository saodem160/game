package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes2.dex */
final class zzibt implements zzhrh {
    final zzhrh zza;
    final zzhrh zzb;

    public /* synthetic */ zzibt(zzhrh zzhrhVar, zzhrh zzhrhVar2, byte[] bArr) {
        this.zza = zzhrhVar;
        this.zzb = zzhrhVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzhrh
    public final byte[] zza(byte[] bArr, int i) throws GeneralSecurityException {
        return bArr.length <= 64 ? this.zza.zza(bArr, i) : this.zzb.zza(bArr, i);
    }
}
