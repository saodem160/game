package defpackage;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class zy1 implements Comparable {
    public final int a;
    public final vy1 b;

    public zy1(int i, vy1 vy1Var) {
        this.a = i;
        this.b = vy1Var;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((zy1) obj).a);
    }
}
