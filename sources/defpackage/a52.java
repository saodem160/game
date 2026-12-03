package defpackage;

import com.applovin.impl.sdk.q;
import com.applovin.impl.t1;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a52 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ a52(Object obj, boolean z, long j, int i) {
        this.a = i;
        this.d = obj;
        this.b = z;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        long j = this.c;
        boolean z = this.b;
        Object obj = this.d;
        switch (i) {
            case 0:
                ((q) obj).a(z, j);
                break;
            default:
                ((t1) obj).b(z, j);
                break;
        }
    }
}
