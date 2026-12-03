package com.google.android.gms.internal.measurement;

import android.net.Uri;
import android.text.TextUtils;
import com.json.b9;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzsc {
    public static final File zza(Uri uri) throws zzsi {
        if (!uri.getScheme().equals(b9.h.b)) {
            throw new zzsi("Scheme must be 'file'");
        }
        if (!TextUtils.isEmpty(uri.getQuery())) {
            throw new zzsi("Did not expect uri to have query");
        }
        if (TextUtils.isEmpty(uri.getAuthority())) {
            return new File(uri.getPath());
        }
        throw new zzsi("Did not expect uri to have authority");
    }
}
