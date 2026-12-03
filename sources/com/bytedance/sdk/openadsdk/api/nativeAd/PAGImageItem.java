package com.bytedance.sdk.openadsdk.api.nativeAd;

import com.xsolla.android.payments.ui.utils.BrowserUtils;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class PAGImageItem {
    private final int LD;
    private final int Lxb;
    private float ZU;
    private final String lk;

    public PAGImageItem(int i, int i2, String str, float f) {
        this.Lxb = i;
        this.LD = i2;
        this.lk = str;
        this.ZU = f;
    }

    public float getDuration() {
        return this.ZU;
    }

    public int getHeight() {
        return this.Lxb;
    }

    public String getImageUrl() {
        return this.lk;
    }

    public int getWidth() {
        return this.LD;
    }

    public PAGImageItem(int i, int i2, String str) {
        this(i, i2, str, BrowserUtils.DEFAULT_WEIGHT);
    }
}
