package com.bytedance.sdk.component.LD.Lxb;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public enum sLN {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2");

    private final String JXs;

    sLN(String str) {
        this.JXs = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.JXs;
    }
}
