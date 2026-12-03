package com.fyber.inneractive.sdk.player.exoplayer2.mediacodec;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements g {
    public final int a;
    public MediaCodecInfo[] b;

    public i(boolean z) {
        this.a = z ? 1 : 0;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.g
    public final MediaCodecInfo a(int i) {
        MediaCodecInfo[] codecInfos = this.b;
        if (codecInfos == null) {
            codecInfos = new MediaCodecList(this.a).getCodecInfos();
            this.b = codecInfos;
        }
        return codecInfos[i];
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.g
    public final boolean b() {
        return true;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.g
    public final int a() {
        MediaCodecInfo[] codecInfos = this.b;
        if (codecInfos == null) {
            codecInfos = new MediaCodecList(this.a).getCodecInfos();
            this.b = codecInfos;
        }
        return codecInfos.length;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.g
    public final boolean a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }
}
