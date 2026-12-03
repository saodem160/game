package com.google.android.play.core.assetpacks;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
final class cz extends RuntimeException {
    final int a;

    public cz(String str) {
        super(str);
        this.a = -1;
    }

    public cz(String str, int i) {
        super(str);
        this.a = i;
    }

    public cz(String str, Exception exc) {
        super(str, exc);
        this.a = -1;
    }

    public cz(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
