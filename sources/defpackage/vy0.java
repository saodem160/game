package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final class vy0 {
    public static final SparseArray a;
    public static final /* synthetic */ vy0[] b;

    /* JADX INFO: Fake field, exist only in values array */
    vy0 EF1;

    static {
        vy0 vy0Var = new vy0("UNKNOWN_MOBILE_SUBTYPE", 0);
        vy0 vy0Var2 = new vy0("GPRS", 1);
        vy0 vy0Var3 = new vy0("EDGE", 2);
        vy0 vy0Var4 = new vy0("UMTS", 3);
        vy0 vy0Var5 = new vy0("CDMA", 4);
        vy0 vy0Var6 = new vy0("EVDO_0", 5);
        vy0 vy0Var7 = new vy0("EVDO_A", 6);
        vy0 vy0Var8 = new vy0("RTT", 7);
        vy0 vy0Var9 = new vy0("HSDPA", 8);
        vy0 vy0Var10 = new vy0("HSUPA", 9);
        vy0 vy0Var11 = new vy0("HSPA", 10);
        vy0 vy0Var12 = new vy0("IDEN", 11);
        vy0 vy0Var13 = new vy0("EVDO_B", 12);
        vy0 vy0Var14 = new vy0("LTE", 13);
        vy0 vy0Var15 = new vy0("EHRPD", 14);
        vy0 vy0Var16 = new vy0("HSPAP", 15);
        vy0 vy0Var17 = new vy0("GSM", 16);
        vy0 vy0Var18 = new vy0("TD_SCDMA", 17);
        vy0 vy0Var19 = new vy0("IWLAN", 18);
        vy0 vy0Var20 = new vy0("LTE_CA", 19);
        b = new vy0[]{vy0Var, vy0Var2, vy0Var3, vy0Var4, vy0Var5, vy0Var6, vy0Var7, vy0Var8, vy0Var9, vy0Var10, vy0Var11, vy0Var12, vy0Var13, vy0Var14, vy0Var15, vy0Var16, vy0Var17, vy0Var18, vy0Var19, vy0Var20, new vy0("COMBINED", 20)};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, vy0Var);
        sparseArray.put(1, vy0Var2);
        sparseArray.put(2, vy0Var3);
        sparseArray.put(3, vy0Var4);
        sparseArray.put(4, vy0Var5);
        sparseArray.put(5, vy0Var6);
        sparseArray.put(6, vy0Var7);
        sparseArray.put(7, vy0Var8);
        sparseArray.put(8, vy0Var9);
        sparseArray.put(9, vy0Var10);
        sparseArray.put(10, vy0Var11);
        sparseArray.put(11, vy0Var12);
        sparseArray.put(12, vy0Var13);
        sparseArray.put(13, vy0Var14);
        sparseArray.put(14, vy0Var15);
        sparseArray.put(15, vy0Var16);
        sparseArray.put(16, vy0Var17);
        sparseArray.put(17, vy0Var18);
        sparseArray.put(18, vy0Var19);
        sparseArray.put(19, vy0Var20);
    }

    public static vy0 valueOf(String str) {
        return (vy0) Enum.valueOf(vy0.class, str);
    }

    public static vy0[] values() {
        return (vy0[]) b.clone();
    }
}
