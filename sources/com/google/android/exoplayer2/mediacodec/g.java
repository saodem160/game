package com.google.android.exoplayer2.mediacodec;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Comparator {
    public final /* synthetic */ MediaCodecUtil$ScoreProvider a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        MediaCodecUtil$ScoreProvider mediaCodecUtil$ScoreProvider = this.a;
        return mediaCodecUtil$ScoreProvider.a(obj2) - mediaCodecUtil$ScoreProvider.a(obj);
    }
}
