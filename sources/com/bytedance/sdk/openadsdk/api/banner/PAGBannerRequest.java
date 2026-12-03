package com.bytedance.sdk.openadsdk.api.banner;

import com.bytedance.sdk.openadsdk.api.PAGRequest;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class PAGBannerRequest extends PAGRequest {
    private PAGBannerSize Lxb;

    public PAGBannerRequest(PAGBannerSize pAGBannerSize) {
        this.Lxb = pAGBannerSize;
    }

    public PAGBannerSize getAdSize() {
        return this.Lxb;
    }

    public void setAdSize(PAGBannerSize pAGBannerSize) {
        this.Lxb = pAGBannerSize;
    }
}
