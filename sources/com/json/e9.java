package com.json;

import android.app.Activity;
import android.content.MutableContextWrapper;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public class e9 {
    MutableContextWrapper a;

    public synchronized void a(Activity activity) {
        try {
            MutableContextWrapper mutableContextWrapper = this.a;
            if (mutableContextWrapper == null) {
                mutableContextWrapper = new MutableContextWrapper(activity);
                this.a = mutableContextWrapper;
            }
            mutableContextWrapper.setBaseContext(activity);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void b() {
        this.a = null;
    }

    public Activity a() {
        return (Activity) this.a.getBaseContext();
    }
}
