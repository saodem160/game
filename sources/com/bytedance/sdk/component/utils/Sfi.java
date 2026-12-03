package com.bytedance.sdk.component.utils;

import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class Sfi {
    private static volatile String Lxb;

    public static String Lxb() {
        if (!TextUtils.isEmpty(Lxb)) {
            return Lxb;
        }
        String str = Build.MODEL;
        Lxb = str;
        return str;
    }
}
