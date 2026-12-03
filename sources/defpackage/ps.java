package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final class ps {
    public static final ps a;
    public static final ps b;
    public static final ps c;
    public static final ps d;
    public static final /* synthetic */ ps[] e;

    static {
        ps psVar = new ps("DEFAULT", 0);
        a = psVar;
        ps psVar2 = new ps("LAZY", 1);
        b = psVar2;
        ps psVar3 = new ps("ATOMIC", 2);
        c = psVar3;
        ps psVar4 = new ps("UNDISPATCHED", 3);
        d = psVar4;
        e = new ps[]{psVar, psVar2, psVar3, psVar4};
    }

    public static ps valueOf(String str) {
        return (ps) Enum.valueOf(ps.class, str);
    }

    public static ps[] values() {
        return (ps[]) e.clone();
    }
}
