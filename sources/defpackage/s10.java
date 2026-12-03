package defpackage;

import com.xsolla.android.mobile.Either;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s10 implements Function {
    public final /* synthetic */ int a;
    public final /* synthetic */ Either b;

    public /* synthetic */ s10(int i, Either either) {
        this.a = i;
        this.b = either;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.a;
        Either either = this.b;
        List list = (List) obj;
        switch (i) {
            case 0:
                return Either.lambda$merge$6(either, list);
            default:
                return Either.lambda$merge$9(either, list);
        }
    }
}
