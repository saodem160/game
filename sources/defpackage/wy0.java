package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class wy0 {
    public static final SparseArray a;
    public static final /* synthetic */ wy0[] b;

    /* JADX INFO: Fake field, exist only in values array */
    wy0 EF1;

    static {
        wy0 wy0Var = new wy0("MOBILE", 0);
        wy0 wy0Var2 = new wy0("WIFI", 1);
        wy0 wy0Var3 = new wy0("MOBILE_MMS", 2);
        wy0 wy0Var4 = new wy0("MOBILE_SUPL", 3);
        wy0 wy0Var5 = new wy0("MOBILE_DUN", 4);
        wy0 wy0Var6 = new wy0("MOBILE_HIPRI", 5);
        wy0 wy0Var7 = new wy0("WIMAX", 6);
        wy0 wy0Var8 = new wy0("BLUETOOTH", 7);
        wy0 wy0Var9 = new wy0("DUMMY", 8);
        wy0 wy0Var10 = new wy0("ETHERNET", 9);
        wy0 wy0Var11 = new wy0("MOBILE_FOTA", 10);
        wy0 wy0Var12 = new wy0("MOBILE_IMS", 11);
        wy0 wy0Var13 = new wy0("MOBILE_CBS", 12);
        wy0 wy0Var14 = new wy0("WIFI_P2P", 13);
        wy0 wy0Var15 = new wy0("MOBILE_IA", 14);
        wy0 wy0Var16 = new wy0("MOBILE_EMERGENCY", 15);
        wy0 wy0Var17 = new wy0("PROXY", 16);
        wy0 wy0Var18 = new wy0("VPN", 17);
        wy0 wy0Var19 = new wy0("NONE", 18);
        b = new wy0[]{wy0Var, wy0Var2, wy0Var3, wy0Var4, wy0Var5, wy0Var6, wy0Var7, wy0Var8, wy0Var9, wy0Var10, wy0Var11, wy0Var12, wy0Var13, wy0Var14, wy0Var15, wy0Var16, wy0Var17, wy0Var18, wy0Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, wy0Var);
        sparseArray.put(1, wy0Var2);
        sparseArray.put(2, wy0Var3);
        sparseArray.put(3, wy0Var4);
        sparseArray.put(4, wy0Var5);
        sparseArray.put(5, wy0Var6);
        sparseArray.put(6, wy0Var7);
        sparseArray.put(7, wy0Var8);
        sparseArray.put(8, wy0Var9);
        sparseArray.put(9, wy0Var10);
        sparseArray.put(10, wy0Var11);
        sparseArray.put(11, wy0Var12);
        sparseArray.put(12, wy0Var13);
        sparseArray.put(13, wy0Var14);
        sparseArray.put(14, wy0Var15);
        sparseArray.put(15, wy0Var16);
        sparseArray.put(16, wy0Var17);
        sparseArray.put(17, wy0Var18);
        sparseArray.put(-1, wy0Var19);
    }

    public static wy0 valueOf(String str) {
        return (wy0) Enum.valueOf(wy0.class, str);
    }

    public static wy0[] values() {
        return (wy0[]) b.clone();
    }
}
