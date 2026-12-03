package com.bytedance.sdk.openadsdk.ZU;

import com.json.m5;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class LD {
    public static final String Lxb = com.bytedance.sdk.openadsdk.ZU.lk.Lxb.InterfaceC0097Lxb.Lxb;
    public static final String LD = com.bytedance.sdk.openadsdk.ZU.lk.Lxb.InterfaceC0097Lxb.LD;
    public static final String lk = com.bytedance.sdk.openadsdk.ZU.lk.Lxb.InterfaceC0097Lxb.lk;
    public static final String ZU = com.bytedance.sdk.openadsdk.ZU.lk.Lxb.InterfaceC0097Lxb.ZU;
    public static final String JXs = com.bytedance.sdk.openadsdk.ZU.lk.Lxb.InterfaceC0097Lxb.JXs;
    public static final String lc = com.bytedance.sdk.openadsdk.ZU.lk.Lxb.InterfaceC0097Lxb.lc;
    public static final Set<String> ebl = new HashSet(Arrays.asList("click", m5.v, "insight_log"));

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.ZU.LD$LD, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
    public static class C0093LD {
        public static int LD = 2;
        public static int Lxb = 1;
        public static int lk = 100;
    }

    /* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
    public static class Lxb {
        public static String LD = "openAdLandPageLinks";
        public static String Lxb = "openDetailPage";
        public static String ZU = "saLandingPageLinks";
        public static String lk = "direct";
    }

    public static boolean Lxb(String str) {
        return "embeded_ad".equals(str) || "banner_ad".equals(str) || "interaction".equals(str) || "slide_banner_ad".equals(str);
    }
}
