package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final class pn0 {
    public static final pn0 a;
    public static final /* synthetic */ pn0[] b;

    static {
        pn0 pn0Var = new pn0("INVARIANT", 0);
        a = pn0Var;
        b = new pn0[]{pn0Var, new pn0("IN", 1), new pn0("OUT", 2)};
    }

    public static pn0 valueOf(String str) {
        return (pn0) Enum.valueOf(pn0.class, str);
    }

    public static pn0[] values() {
        return (pn0[]) b.clone();
    }
}
