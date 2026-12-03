package com.cleveradssolutions.adapters.exchange;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static int a;

    /* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
    public interface c {
    }

    public static void a(int i, String str, String str2) {
        if (str == null || str2 == null || i < a) {
            return;
        }
        Log.println(i, "CAS.AI-Ex", str + " " + str2);
    }

    public static void b(String str, String str2) {
        a(6, str, str2);
    }
}
