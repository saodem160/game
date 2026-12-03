package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class c41 {
    public static final c41 a;
    public static final c41 b;
    public static final c41 c;
    public static final /* synthetic */ c41[] d;

    static {
        c41 c41Var = new c41("DEFAULT", 0);
        a = c41Var;
        c41 c41Var2 = new c41("VERY_LOW", 1);
        b = c41Var2;
        c41 c41Var3 = new c41("HIGHEST", 2);
        c = c41Var3;
        d = new c41[]{c41Var, c41Var2, c41Var3};
    }

    public static c41 valueOf(String str) {
        return (c41) Enum.valueOf(c41.class, str);
    }

    public static c41[] values() {
        return (c41[]) d.clone();
    }
}
