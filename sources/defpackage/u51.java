package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final class u51 {
    public static final u51 a;
    public static final /* synthetic */ u51[] b;

    static {
        u51 u51Var = new u51("DEFAULT", 0);
        a = u51Var;
        b = new u51[]{u51Var, new u51("SIGNED", 1), new u51("FIXED", 2)};
    }

    public static u51 valueOf(String str) {
        return (u51) Enum.valueOf(u51.class, str);
    }

    public static u51[] values() {
        return (u51[]) b.clone();
    }
}
