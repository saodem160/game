package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class p5 {
    public static final p5 a;
    public static final p5 b;
    public static final p5 c;
    public static final p5 d;
    public static final p5 e;
    public static final p5 f;
    public static final /* synthetic */ p5[] g;

    static {
        p5 p5Var = new p5("Banner", 0);
        a = p5Var;
        p5 p5Var2 = new p5("Interstitial", 1);
        b = p5Var2;
        p5 p5Var3 = new p5("Rewarded", 2);
        c = p5Var3;
        p5 p5Var4 = new p5("AppOpen", 3);
        d = p5Var4;
        p5 p5Var5 = new p5("Native", 4);
        e = p5Var5;
        p5 p5Var6 = new p5("None", 5);
        f = p5Var6;
        g = new p5[]{p5Var, p5Var2, p5Var3, p5Var4, p5Var5, p5Var6};
    }

    public static p5 valueOf(String str) {
        return (p5) Enum.valueOf(p5.class, str);
    }

    public static p5[] values() {
        return (p5[]) g.clone();
    }

    public final int a() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return 1;
        }
        if (iOrdinal == 1) {
            return 2;
        }
        if (iOrdinal == 2) {
            return 4;
        }
        if (iOrdinal != 3) {
            return iOrdinal != 4 ? 0 : 8;
        }
        return 64;
    }
}
