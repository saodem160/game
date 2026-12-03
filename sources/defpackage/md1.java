package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class md1 {
    public static final md1 a;
    public static final md1 b;
    public static final md1 c;
    public static final /* synthetic */ md1[] d;

    static {
        md1 md1Var = new md1("NETWORK_UNMETERED", 0);
        a = md1Var;
        md1 md1Var2 = new md1("DEVICE_IDLE", 1);
        b = md1Var2;
        md1 md1Var3 = new md1("DEVICE_CHARGING", 2);
        c = md1Var3;
        d = new md1[]{md1Var, md1Var2, md1Var3};
    }

    public static md1 valueOf(String str) {
        return (md1) Enum.valueOf(md1.class, str);
    }

    public static md1[] values() {
        return (md1[]) d.clone();
    }
}
