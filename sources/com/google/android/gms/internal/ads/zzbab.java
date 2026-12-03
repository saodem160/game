package com.google.android.gms.internal.ads;

import com.mbridge.msdk.foundation.tools.SameMD5;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes2.dex */
final class zzbab implements Runnable {
    public /* synthetic */ zzbab(byte[] bArr) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        CountDownLatch countDownLatch;
        try {
            zzbac.zzd = MessageDigest.getInstance(SameMD5.TAG);
            countDownLatch = zzbac.zzb;
        } catch (NoSuchAlgorithmException unused) {
            countDownLatch = zzbac.zzb;
        } catch (Throwable th) {
            zzbac.zzb.countDown();
            throw th;
        }
        countDownLatch.countDown();
    }

    private zzbab() {
        throw null;
    }
}
