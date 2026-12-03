package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class tu extends IOException {
    public final int a;

    public tu(int i) {
        this.a = i;
    }

    public tu(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public tu(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
