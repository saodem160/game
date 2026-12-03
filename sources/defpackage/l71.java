package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class l71 {
    public static final l71 a;
    public static final /* synthetic */ l71[] b;

    static {
        l71 l71Var = new l71("ALLOW", 0);
        a = l71Var;
        b = new l71[]{l71Var, new l71("PREVENT_WHEN_EMPTY", 1), new l71("PREVENT", 2)};
    }

    public static l71 valueOf(String str) {
        return (l71) Enum.valueOf(l71.class, str);
    }

    public static l71[] values() {
        return (l71[]) b.clone();
    }
}
