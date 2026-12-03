package defpackage;

import com.xsolla.android.mobile.BillingFlowParams;
import com.xsolla.android.mobile.ListUtils;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gh implements Function {
    public final /* synthetic */ int a;
    public final /* synthetic */ List b;

    public /* synthetic */ gh(List list, int i) {
        this.a = i;
        this.b = list;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.a;
        List list = this.b;
        switch (i) {
            case 0:
                return BillingFlowParams.Builder.lambda$setProductDetailsParamsList$1(list, (List) obj);
            case 1:
                return ListUtils.append(list, obj);
            default:
                return ListUtils.concat(list, (List) obj);
        }
    }
}
