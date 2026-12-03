package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements MediaCodecUtil$MediaCodecListCompat {
    public final int a;
    public MediaCodecInfo[] b;

    public i(boolean z, boolean z2) {
        this.a = (z || z2) ? 1 : 0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil$MediaCodecListCompat
    public final boolean a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil$MediaCodecListCompat
    public final boolean b(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil$MediaCodecListCompat
    public final int getCodecCount() {
        MediaCodecInfo[] codecInfos = this.b;
        if (codecInfos == null) {
            codecInfos = new MediaCodecList(this.a).getCodecInfos();
            this.b = codecInfos;
        }
        return codecInfos.length;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil$MediaCodecListCompat
    public final MediaCodecInfo getCodecInfoAt(int i) {
        MediaCodecInfo[] codecInfos = this.b;
        if (codecInfos == null) {
            codecInfos = new MediaCodecList(this.a).getCodecInfos();
            this.b = codecInfos;
        }
        return codecInfos[i];
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil$MediaCodecListCompat
    public final boolean secureDecodersExplicit() {
        return true;
    }
}
