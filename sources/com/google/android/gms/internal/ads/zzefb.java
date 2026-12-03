package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes2.dex */
public class zzefb extends Exception {
    private final int zza;

    public zzefb(int i, String str, Throwable th) {
        super(str, th);
        this.zza = 1;
    }

    public final int zza() {
        return this.zza;
    }

    public zzefb(int i, String str) {
        super(str);
        this.zza = i;
    }

    public zzefb(int i) {
        this.zza = i;
    }
}
