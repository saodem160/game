package com.fyber.inneractive.sdk.model.vast;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public enum s {
    streaming("streaming"),
    progressive("progressive");

    String mValue;

    s(String str) {
        this.mValue = str;
    }

    public final String a() {
        return this.mValue;
    }
}
