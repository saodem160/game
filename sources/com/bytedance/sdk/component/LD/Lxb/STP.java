package com.bytedance.sdk.component.LD.Lxb;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class STP {
    public byte[] JXs;
    public String ZU;
    public Lxb lc;
    public QAg lk;

    /* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
    public enum Lxb {
        STRING_TYPE,
        BYTE_ARRAY_TYPE
    }

    public STP(QAg qAg, String str, Lxb lxb) {
        this.lk = qAg;
        this.ZU = str;
        this.lc = lxb;
    }

    public static STP Lxb(QAg qAg, String str) {
        return new STP(qAg, str, Lxb.STRING_TYPE);
    }

    public String Lxb() {
        return this.ZU;
    }

    public static STP Lxb(QAg qAg, byte[] bArr) {
        return new STP(qAg, bArr, Lxb.BYTE_ARRAY_TYPE);
    }

    public STP() {
    }

    public STP(QAg qAg, byte[] bArr, Lxb lxb) {
        this.lk = qAg;
        this.JXs = bArr;
        this.lc = lxb;
    }
}
