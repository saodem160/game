package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes2.dex */
final class zzhlu implements zzhlw {
    private final AtomicBoolean zza = new AtomicBoolean(false);

    public zzhlu(boolean z) {
    }

    @Override // com.google.android.gms.internal.ads.zzhlw
    public final boolean zza() {
        return this.zza.get();
    }
}
