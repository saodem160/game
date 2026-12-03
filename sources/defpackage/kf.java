package defpackage;

import com.xsolla.android.payments.ui.utils.BrowserUtils;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class kf {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || kf.class != obj.getClass()) {
            return false;
        }
        return Float.compare(BrowserUtils.DEFAULT_WEIGHT, BrowserUtils.DEFAULT_WEIGHT) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(BrowserUtils.DEFAULT_WEIGHT) + 16337;
    }
}
