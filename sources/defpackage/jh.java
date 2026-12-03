package defpackage;

import com.xsolla.android.mobile.BillingResult;
import com.xsolla.android.mobile.Config;
import java.util.Set;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class jh implements Predicate {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jh(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return ((BillingResult) obj2).lambda$isAnyOf$0((Integer) obj);
            case 1:
                return Config.Integration.Auto.lambda$withAllowedIntegration$0((Config.Integration) obj2, (Config.Integration) obj);
            default:
                return ((Set) obj2).contains((String) obj);
        }
    }
}
