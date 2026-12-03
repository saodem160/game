package com.inmobi.media;

import android.media.MediaPlayer;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ud implements MediaPlayer.OnVideoSizeChangedListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;

    public /* synthetic */ ud(View view, int i) {
        this.a = i;
        this.b = view;
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        int i3 = this.a;
        View view = this.b;
        switch (i3) {
            case 0:
                B6.a((B6) view, mediaPlayer, i, i2);
                break;
            default:
                C2748v8.c((C2748v8) view, mediaPlayer, i, i2);
                break;
        }
    }
}
