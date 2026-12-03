package com.bytedance.sdk.component.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class aH extends Handler {
    protected WeakReference<Lxb> Lxb;

    /* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
    public interface Lxb {
        void Lxb(Message message);
    }

    public aH(Lxb lxb) {
        if (lxb != null) {
            this.Lxb = new WeakReference<>(lxb);
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        Lxb lxb;
        WeakReference<Lxb> weakReference = this.Lxb;
        if (weakReference == null || (lxb = weakReference.get()) == null || message == null) {
            return;
        }
        lxb.Lxb(message);
    }

    public aH(Looper looper, Lxb lxb) {
        super(looper);
        if (lxb != null) {
            this.Lxb = new WeakReference<>(lxb);
        }
    }
}
