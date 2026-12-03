package com.bytedance.sdk.openadsdk.api.model;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class PAGErrorModel {
    private final String LD;
    private final int Lxb;

    public PAGErrorModel(int i, String str) {
        this.Lxb = i;
        this.LD = str;
    }

    public int getErrorCode() {
        return this.Lxb;
    }

    public String getErrorMessage() {
        return this.LD;
    }
}
