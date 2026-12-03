package defpackage;

import android.view.View;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class pw1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        mw1 mw1Var = (mw1) ((View) obj).getLayoutParams();
        mw1 mw1Var2 = (mw1) ((View) obj2).getLayoutParams();
        boolean z = mw1Var.a;
        if (z != mw1Var2.a) {
            return z ? 1 : -1;
        }
        return mw1Var.e - mw1Var2.e;
    }
}
