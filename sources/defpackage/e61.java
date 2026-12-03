package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class e61 {
    public static final e61 a;
    public static final /* synthetic */ e61[] b;

    static {
        e61 e61Var = new e61("DEFAULT", 0);
        a = e61Var;
        e61 e61Var2 = new e61("UNMETERED_ONLY", 1);
        e61 e61Var3 = new e61("UNMETERED_OR_DAILY", 2);
        e61 e61Var4 = new e61("FAST_IF_RADIO_AWAKE", 3);
        e61 e61Var5 = new e61("NEVER", 4);
        e61 e61Var6 = new e61("UNRECOGNIZED", 5);
        b = new e61[]{e61Var, e61Var2, e61Var3, e61Var4, e61Var5, e61Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, e61Var);
        sparseArray.put(1, e61Var2);
        sparseArray.put(2, e61Var3);
        sparseArray.put(3, e61Var4);
        sparseArray.put(4, e61Var5);
        sparseArray.put(-1, e61Var6);
    }

    public static e61 valueOf(String str) {
        return (e61) Enum.valueOf(e61.class, str);
    }

    public static e61[] values() {
        return (e61[]) b.clone();
    }
}
