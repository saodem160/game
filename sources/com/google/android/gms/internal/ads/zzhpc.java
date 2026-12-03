package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzhpc extends RuntimeException {
    public zzhpc(String str) {
        super(str);
    }

    public static Object zza(zzhpb zzhpbVar) {
        try {
            return zzhpbVar.zza();
        } catch (Exception e) {
            throw new zzhpc(e);
        }
    }

    public zzhpc(String str, Throwable th) {
        super(str, th);
    }

    public zzhpc(Throwable th) {
        super(th);
    }
}
