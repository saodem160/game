package defpackage;

import com.xsolla.android.mobile.OAuth2ClientId;
import com.xsolla.android.mobile.PositiveInteger;
import com.xsolla.android.mobile.ProjectId;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d01 implements Supplier {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;

    public /* synthetic */ d01(int i, int i2) {
        this.a = i2;
        this.b = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i = this.a;
        int i2 = this.b;
        switch (i) {
            case 0:
                return OAuth2ClientId.lambda$parse$1(i2);
            case 1:
                return PositiveInteger.lambda$create$1(i2);
            default:
                return ProjectId.lambda$parse$1(i2);
        }
    }
}
