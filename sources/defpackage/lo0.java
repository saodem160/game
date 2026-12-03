package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class lo0 {
    public static final lo0 a;
    public static final lo0 b;
    public static final lo0 c;
    public static final lo0 d;
    public static final lo0 e;
    public static final /* synthetic */ lo0[] f;

    static {
        lo0 lo0Var = new lo0("DESTROYED", 0);
        a = lo0Var;
        lo0 lo0Var2 = new lo0("INITIALIZED", 1);
        b = lo0Var2;
        lo0 lo0Var3 = new lo0("CREATED", 2);
        c = lo0Var3;
        lo0 lo0Var4 = new lo0("STARTED", 3);
        d = lo0Var4;
        lo0 lo0Var5 = new lo0("RESUMED", 4);
        e = lo0Var5;
        f = new lo0[]{lo0Var, lo0Var2, lo0Var3, lo0Var4, lo0Var5};
    }

    public static lo0 valueOf(String str) {
        return (lo0) Enum.valueOf(lo0.class, str);
    }

    public static lo0[] values() {
        return (lo0[]) f.clone();
    }
}
