package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes2.dex */
public class zzige extends IOException {
    private boolean zza;

    public zzige(IOException iOException) {
        super(iOException.getMessage(), iOException);
    }

    public final void zza() {
        this.zza = true;
    }

    public final boolean zzb() {
        return this.zza;
    }

    public zzige(String str) {
        super(str);
    }

    public zzige(String str, IOException iOException) {
        super("Unable to parse map entry.", iOException);
    }
}
