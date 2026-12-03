package com.inmobi.media;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final class M4 {
    public final EnumC2551h6 a;
    public final double b;

    public M4(EnumC2551h6 enumC2551h6, double d) {
        enumC2551h6.getClass();
        this.a = enumC2551h6;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M4)) {
            return false;
        }
        M4 m4 = (M4) obj;
        return this.a == m4.a && Double.compare(this.b, m4.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "LoggerConfiguration(logLevel=" + this.a + ", samplingFactor=" + this.b + ')';
    }
}
