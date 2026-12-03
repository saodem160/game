package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final class fi {
    public static final fi a;
    public static final fi b;
    public static final fi c;
    public static final /* synthetic */ fi[] d;

    static {
        fi fiVar = new fi("SUSPEND", 0);
        a = fiVar;
        fi fiVar2 = new fi("DROP_OLDEST", 1);
        b = fiVar2;
        fi fiVar3 = new fi("DROP_LATEST", 2);
        c = fiVar3;
        d = new fi[]{fiVar, fiVar2, fiVar3};
    }

    public static fi valueOf(String str) {
        return (fi) Enum.valueOf(fi.class, str);
    }

    public static fi[] values() {
        return (fi[]) d.clone();
    }
}
