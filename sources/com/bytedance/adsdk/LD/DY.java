package com.bytedance.adsdk.LD;

import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class DY {
    private boolean LD;
    private final Map<String, String> Lxb;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final String LD(String str, String str2) {
        if (this.LD && this.Lxb.containsKey(str2)) {
            return this.Lxb.get(str2);
        }
        String strLxb = Lxb(str, str2);
        if (this.LD) {
            this.Lxb.put(str2, strLxb);
        }
        return strLxb;
    }

    public String Lxb(String str, String str2) {
        return Lxb(str2);
    }

    public String Lxb(String str) {
        return str;
    }
}
