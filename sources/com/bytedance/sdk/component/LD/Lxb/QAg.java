package com.bytedance.sdk.component.LD.Lxb;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class QAg {
    private String LD;
    private String Lxb;

    private QAg(String str) {
        this.Lxb = str;
    }

    public Charset Lxb(Charset charset) {
        try {
            String str = this.LD;
            if (str != null) {
                return Charset.forName(str);
            }
        } catch (IllegalArgumentException unused) {
        }
        return charset;
    }

    public String Lxb() {
        return this.Lxb;
    }

    public static QAg Lxb(String str) {
        return new QAg(str);
    }
}
