package com.pgl.ssdk;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public class l0 {
    public static int a = -1;

    public static String a() {
        int i = a;
        if (i != 0) {
            return i != 1 ? "" : "https://ssdk-va.pangle.io/ssdk/v2/r";
        }
        return "https://ssdk-sg.pangle.io/ssdk/v2/r";
    }

    public static String b() {
        int i = a;
        if (i != 0) {
            return i != 1 ? "" : "https://ssdk-va.pangle.io/ssdk/sd/token";
        }
        return "https://ssdk-sg.pangle.io/ssdk/sd/token";
    }

    public static void a(int i) {
        a = i;
    }
}
