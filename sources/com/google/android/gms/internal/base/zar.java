package com.google.android.gms.internal.base;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes2.dex */
public class zar extends Handler {
    private final Looper zaa;

    public zar() {
        this.zaa = Looper.getMainLooper();
    }

    public zar(Looper looper) {
        super(looper);
        this.zaa = Looper.getMainLooper();
    }

    public zar(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.zaa = Looper.getMainLooper();
    }
}
