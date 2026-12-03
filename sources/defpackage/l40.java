package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final class l40 {
    public static final l40 a;
    public static final l40 b;
    public static final l40 c;
    public static final /* synthetic */ l40[] d;

    static {
        l40 l40Var = new l40("NOT_RUN", 0);
        a = l40Var;
        l40 l40Var2 = new l40("CANCELLED", 1);
        b = l40Var2;
        l40 l40Var3 = new l40("STARTED", 2);
        c = l40Var3;
        d = new l40[]{l40Var, l40Var2, l40Var3};
    }

    public static l40 valueOf(String str) {
        return (l40) Enum.valueOf(l40.class, str);
    }

    public static l40[] values() {
        return (l40[]) d.clone();
    }
}
