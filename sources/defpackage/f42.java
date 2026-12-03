package defpackage;

import com.applovin.impl.sdk.j;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f42 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ j b;
    public final /* synthetic */ String c;

    public /* synthetic */ f42(j jVar, String str, int i) {
        this.a = i;
        this.b = jVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        String str = this.c;
        j jVar = this.b;
        switch (i) {
            case 0:
                jVar.d(str);
                break;
            case 1:
                jVar.b(str);
                break;
            default:
                jVar.c(str);
                break;
        }
    }
}
