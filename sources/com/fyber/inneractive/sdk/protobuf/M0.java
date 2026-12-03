package com.fyber.inneractive.sdk.protobuf;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public abstract class M0 {
    public static final L0 a;
    public static final L0 b;

    static {
        L0 l0 = null;
        try {
            l0 = (L0) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = l0;
        b = new L0();
    }
}
