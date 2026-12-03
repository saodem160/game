package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes2.dex */
final class zzauw implements zzaun {
    final /* synthetic */ Context zza;
    private File zzb = null;

    public zzauw(Context context) {
        this.zza = context;
    }

    @Override // com.google.android.gms.internal.ads.zzaun
    public final File zza() {
        File file = this.zzb;
        if (file != null) {
            return file;
        }
        File file2 = new File(this.zza.getCacheDir(), "volley");
        this.zzb = file2;
        return file2;
    }
}
