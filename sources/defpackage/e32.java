package defpackage;

import com.json.dl;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e32 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ dl b;

    public /* synthetic */ e32(dl dlVar, int i) {
        this.a = i;
        this.b = dlVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        dl dlVar = this.b;
        switch (i) {
            case 0:
                dl.c(dlVar);
                break;
            case 1:
                dl.a(dlVar);
                break;
            case 2:
                dl.b(dlVar);
                break;
            case 3:
                dl.e(dlVar);
                break;
            default:
                dl.d(dlVar);
                break;
        }
    }
}
