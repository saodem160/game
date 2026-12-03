package com.inmobi.media;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ae implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ D5 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ ae(D5 d5, String str, String str2, int i) {
        this.a = i;
        this.b = d5;
        this.c = str;
        this.d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        String str = this.d;
        String str2 = this.c;
        D5 d5 = this.b;
        switch (i) {
            case 0:
                D5.a(d5, str2, str);
                break;
            case 1:
                D5.c(d5, str2, str);
                break;
            case 2:
                D5.d(d5, str2, str);
                break;
            case 3:
                D5.e(d5, str2, str);
                break;
            default:
                D5.b(d5, str2, str);
                break;
        }
    }
}
