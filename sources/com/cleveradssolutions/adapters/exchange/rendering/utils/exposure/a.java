package com.cleveradssolutions.adapters.exchange.rendering.utils.exposure;

import android.graphics.Rect;
import com.json.b9;
import com.xsolla.android.payments.ui.utils.BrowserUtils;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public float a;
    public Rect b;
    public ArrayList c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (Float.compare(aVar.a, this.a) != 0) {
            return false;
        }
        Rect rect = this.b;
        Rect rect2 = aVar.b;
        if (rect != null) {
            if (!rect.equals(rect2)) {
                return false;
            }
        } else if (rect2 != null) {
            return false;
        }
        ArrayList arrayList = this.c;
        ArrayList arrayList2 = aVar.c;
        if (arrayList != null) {
            return arrayList.equals(arrayList2);
        }
        return arrayList2 == null;
    }

    public final int hashCode() {
        float f = this.a;
        int iFloatToIntBits = (f != BrowserUtils.DEFAULT_WEIGHT ? Float.floatToIntBits(f) : 0) * 31;
        Rect rect = this.b;
        int iHashCode = (iFloatToIntBits + (rect != null ? rect.hashCode() : 0)) * 31;
        ArrayList arrayList = this.c;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{\"exposedPercentage\":");
        sb.append(this.a * 100.0f);
        sb.append(",\"visibleRectangle\":{\"x\":");
        Rect rect = this.b;
        sb.append(rect.left);
        sb.append(",\"y\":");
        sb.append(rect.top);
        sb.append(",\"width\":");
        sb.append(rect.width());
        sb.append(",\"height\":");
        sb.append(rect.height());
        sb.append("}");
        ArrayList arrayList = this.c;
        if (arrayList != null && !arrayList.isEmpty()) {
            sb.append(", \"occlusionRectangles\":[");
            for (int i = 0; i < arrayList.size(); i++) {
                Rect rect2 = (Rect) arrayList.get(i);
                sb.append("{\"x\":");
                sb.append(rect2.left);
                sb.append(",\"y\":");
                sb.append(rect2.top);
                sb.append(",\"width\":");
                sb.append(rect2.width());
                sb.append(",\"height\":");
                sb.append(rect2.height());
                sb.append("}");
                if (i < arrayList.size() - 1) {
                    sb.append(",");
                }
            }
            sb.append(b9.i.e);
        }
        sb.append("}");
        return sb.toString();
    }
}
