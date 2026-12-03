package defpackage;

import com.json.bj;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w22 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ bj b;

    public /* synthetic */ w22(bj bjVar, int i) {
        this.a = i;
        this.b = bjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        bj bjVar = this.b;
        switch (i) {
            case 0:
                bj.a(bjVar);
                break;
            case 1:
                bj.c(bjVar);
                break;
            case 2:
                bj.d(bjVar);
                break;
            default:
                bj.b(bjVar);
                break;
        }
    }
}
