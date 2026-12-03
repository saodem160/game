package com.google.android.gms.internal.nearby;

import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class zzjb {
    private final Map zza = new WeakHashMap();

    public final Object zza(Object obj) {
        WeakReference weakReference = (WeakReference) this.zza.get(obj);
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public final void zzb() {
        this.zza.clear();
    }

    public final void zzc(Object obj, Object obj2) {
        this.zza.put(obj, new WeakReference(obj2));
    }

    public final void zzd(Object obj) {
        this.zza.remove(obj);
    }

    public final boolean zze(Object obj) {
        return zza(obj) != null;
    }
}
