package defpackage;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class d91 {
    public static final d91 b = new d91(false);
    public final boolean a;

    public d91(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && d91.class == obj.getClass() && this.a == ((d91) obj).a;
    }

    public final int hashCode() {
        return !this.a ? 1 : 0;
    }
}
