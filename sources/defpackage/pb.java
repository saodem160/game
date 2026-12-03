package defpackage;

import com.xsolla.android.mobile.AsyncRetryScheduler;
import com.xsolla.android.mobile.Either;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class pb implements Supplier {
    public final /* synthetic */ int a;
    public final /* synthetic */ Supplier b;

    public /* synthetic */ pb(Supplier supplier, int i) {
        this.a = i;
        this.b = supplier;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i = this.a;
        Supplier supplier = this.b;
        switch (i) {
            case 0:
                return AsyncRetryScheduler.RetryPolicy.lambda$fromRetryPolicies$4(supplier);
            default:
                return Either.lambda$ofOptional$4(supplier);
        }
    }
}
