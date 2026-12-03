package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class wm {
    public static final wm a;
    public static final /* synthetic */ wm[] b;

    /* JADX INFO: Fake field, exist only in values array */
    wm EF0;

    static {
        wm wmVar = new wm("UNKNOWN", 0);
        wm wmVar2 = new wm("ANDROID_FIREBASE", 1);
        a = wmVar2;
        b = new wm[]{wmVar, wmVar2};
    }

    public static wm valueOf(String str) {
        return (wm) Enum.valueOf(wm.class, str);
    }

    public static wm[] values() {
        return (wm[]) b.clone();
    }
}
