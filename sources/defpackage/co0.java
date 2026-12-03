package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final class co0 {
    public static final co0 a;
    public static final co0 b;
    public static final co0 c;
    public static final /* synthetic */ co0[] d;

    static {
        co0 co0Var = new co0("SYNCHRONIZED", 0);
        a = co0Var;
        co0 co0Var2 = new co0("PUBLICATION", 1);
        b = co0Var2;
        co0 co0Var3 = new co0("NONE", 2);
        c = co0Var3;
        d = new co0[]{co0Var, co0Var2, co0Var3};
    }

    public static co0 valueOf(String str) {
        return (co0) Enum.valueOf(co0.class, str);
    }

    public static co0[] values() {
        return (co0[]) d.clone();
    }
}
