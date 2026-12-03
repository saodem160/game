package defpackage;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final class sn0 implements Comparable {
    public static final sn0 b = new sn0();
    public final int a = 131594;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        sn0 sn0Var = (sn0) obj;
        sn0Var.getClass();
        return this.a - sn0Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        sn0 sn0Var = obj instanceof sn0 ? (sn0) obj : null;
        return sn0Var != null && this.a == sn0Var.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
