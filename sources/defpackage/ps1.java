package defpackage;

import com.json.mediationsdk.l;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final class ps1 {
    public static final ps1 a;
    public static final ps1 b;
    public static final ps1 c;
    public static final /* synthetic */ ps1[] d;

    static {
        ps1 ps1Var = new ps1("INTERSTITIAL", 0);
        a = ps1Var;
        ps1 ps1Var2 = new ps1("REWARDED", 1);
        b = ps1Var2;
        ps1 ps1Var3 = new ps1(l.a, 2);
        c = ps1Var3;
        d = new ps1[]{ps1Var, ps1Var2, ps1Var3};
    }

    public static ps1 valueOf(String str) {
        return (ps1) Enum.valueOf(ps1.class, str);
    }

    public static ps1[] values() {
        return (ps1[]) d.clone();
    }
}
