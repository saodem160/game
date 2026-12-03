package defpackage;

import com.xsolla.android.mobile.LoginUtils;
import com.xsolla.android.mobile.QueryProductDetailsParams;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class es0 implements Predicate {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ es0(String str, int i) {
        this.a = i;
        this.b = str;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.a;
        String str = this.b;
        switch (i) {
            case 0:
                return LoginUtils.SocialProvider.lambda$parse$0(str, (LoginUtils.SocialProvider) obj);
            default:
                return QueryProductDetailsParams.Builder.lambda$build$0(str, (QueryProductDetailsParams.Product) obj);
        }
    }
}
