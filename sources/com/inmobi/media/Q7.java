package com.inmobi.media;

import android.media.MediaPlayer;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final class Q7 extends MediaPlayer {
    public static final Object d = new Object();
    public static Q7 e;
    public static int f;
    public int a;
    public int b;
    public Q7 c;

    public final void a() {
        if (3 == this.a) {
            return;
        }
        synchronized (d) {
            int i = f;
            if (i < 5) {
                this.c = e;
                e = this;
                f = i + 1;
            }
        }
    }
}
