package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class a21 extends IOException {
    public final boolean a;
    public final int b;

    public a21(String str, Throwable th, boolean z, int i) {
        super(str, th);
        this.a = z;
        this.b = i;
    }

    public static a21 a(RuntimeException runtimeException, String str) {
        return new a21(str, runtimeException, true, 1);
    }

    public static a21 b(String str) {
        return new a21(str, null, false, 1);
    }
}
