package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes2.dex */
public interface zzgbl {
    ExecutorService zza(int i);

    ExecutorService zzb(int i, ThreadFactory threadFactory, int i2);

    ExecutorService zzc(int i);

    ExecutorService zzd(ThreadFactory threadFactory, int i);
}
