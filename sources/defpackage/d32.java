package defpackage;

import com.applovin.impl.d8;
import com.applovin.impl.e2;
import com.applovin.impl.sdk.j;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d32 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ j b;

    public /* synthetic */ d32(int i, j jVar) {
        this.a = i;
        this.b = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        j jVar = this.b;
        switch (i) {
            case 0:
                d8.d(jVar);
                break;
            case 1:
                d8.e(jVar);
                break;
            case 2:
                e2.a(jVar);
                break;
            case 3:
                jVar.A0();
                break;
            case 4:
                jVar.G0();
                break;
            case 5:
                jVar.E0();
                break;
            case 6:
                jVar.F0();
                break;
            case 7:
                jVar.B0();
                break;
            case 8:
                jVar.N0();
                break;
            case 9:
                jVar.C0();
                break;
            default:
                jVar.D0();
                break;
        }
    }
}
