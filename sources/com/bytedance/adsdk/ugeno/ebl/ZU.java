package com.bytedance.adsdk.ugeno.ebl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class ZU {
    private static Resources LD;
    private static String Lxb;

    @SuppressLint({"StaticFieldLeak"})
    private static Context lk;

    private static int Lxb(Context context, String str, String str2) {
        Resources resources = LD;
        if (resources == null) {
            resources = context.getResources();
            LD = resources;
        }
        return resources.getIdentifier(str, str2, Lxb(context));
    }

    private static String Lxb(Context context) {
        String str = Lxb;
        if (str != null) {
            return str;
        }
        String packageName = context.getPackageName();
        Lxb = packageName;
        return packageName;
    }

    public static void Lxb(String str) {
        Lxb = str;
    }

    public static int Lxb(Context context, String str) {
        return Lxb(context, str, "drawable");
    }
}
