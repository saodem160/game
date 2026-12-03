package defpackage;

import com.xsolla.android.mobile.Purchase;
import com.xsolla.android.mobile.XsollaEvent;
import java.util.List;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b61 implements Supplier {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b61(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return Purchase.lambda$getProduct$0((List) obj);
            default:
                return ((XsollaEvent.Payment) obj).lambda$toPurchases$1();
        }
    }
}
