package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final class ls {
    public static final ls a;
    public static final ls b;
    public static final ls c;
    public static final ls d;
    public static final ls e;
    public static final /* synthetic */ ls[] f;

    static {
        ls lsVar = new ls("CPU_ACQUIRED", 0);
        a = lsVar;
        ls lsVar2 = new ls("BLOCKING", 1);
        b = lsVar2;
        ls lsVar3 = new ls("PARKING", 2);
        c = lsVar3;
        ls lsVar4 = new ls("DORMANT", 3);
        d = lsVar4;
        ls lsVar5 = new ls("TERMINATED", 4);
        e = lsVar5;
        f = new ls[]{lsVar, lsVar2, lsVar3, lsVar4, lsVar5};
    }

    public static ls valueOf(String str) {
        return (ls) Enum.valueOf(ls.class, str);
    }

    public static ls[] values() {
        return (ls[]) f.clone();
    }
}
