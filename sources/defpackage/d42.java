package defpackage;

import com.json.id;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d42 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ id b;

    public /* synthetic */ d42(id idVar, int i) {
        this.a = i;
        this.b = idVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        id idVar = this.b;
        switch (i) {
            case 0:
                id.f(idVar);
                break;
            case 1:
                id.b(idVar);
                break;
            case 2:
                id.c(idVar);
                break;
            case 3:
                id.d(idVar);
                break;
            case 4:
                id.a(idVar);
                break;
            default:
                id.e(idVar);
                break;
        }
    }
}
