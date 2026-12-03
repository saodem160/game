package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final class hq1 {
    public static final hq1 a;
    public static final hq1 b;
    public static final hq1 c;
    public static final hq1 d;
    public static final /* synthetic */ hq1[] e;

    static {
        hq1 hq1Var = new hq1("SUCCESSFUL", 0);
        a = hq1Var;
        hq1 hq1Var2 = new hq1("REREGISTER", 1);
        b = hq1Var2;
        hq1 hq1Var3 = new hq1("CANCELLED", 2);
        c = hq1Var3;
        hq1 hq1Var4 = new hq1("ALREADY_SELECTED", 3);
        d = hq1Var4;
        e = new hq1[]{hq1Var, hq1Var2, hq1Var3, hq1Var4};
    }

    public static hq1 valueOf(String str) {
        return (hq1) Enum.valueOf(hq1.class, str);
    }

    public static hq1[] values() {
        return (hq1[]) e.clone();
    }
}
