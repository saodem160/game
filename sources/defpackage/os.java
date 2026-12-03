package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final class os {
    public static final os a;
    public static final os b;
    public static final os c;
    public static final /* synthetic */ os[] d;

    static {
        os osVar = new os("COROUTINE_SUSPENDED", 0);
        a = osVar;
        os osVar2 = new os("UNDECIDED", 1);
        b = osVar2;
        os osVar3 = new os("RESUMED", 2);
        c = osVar3;
        d = new os[]{osVar, osVar2, osVar3};
    }

    public static os valueOf(String str) {
        return (os) Enum.valueOf(os.class, str);
    }

    public static os[] values() {
        return (os[]) d.clone();
    }
}
