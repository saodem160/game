package com.google.android.gms.internal.ads;

import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class zzuf implements Function {
    static final /* synthetic */ zzuf zza = new zzuf();

    private /* synthetic */ zzuf() {
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Object apply(Object obj) {
        return new Integer(Integer.bitCount(((Integer) obj).intValue()));
    }
}
