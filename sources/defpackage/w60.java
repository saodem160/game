package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final class w60 {
    public static final w60 a;
    public static final /* synthetic */ w60[] b;

    static {
        w60 w60Var = new w60("TOP_DOWN", 0);
        a = w60Var;
        b = new w60[]{w60Var, new w60("BOTTOM_UP", 1)};
    }

    public static w60 valueOf(String str) {
        return (w60) Enum.valueOf(w60.class, str);
    }

    public static w60[] values() {
        return (w60[]) b.clone();
    }
}
