package defpackage;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class hm1 implements Comparable {
    public final int a;
    public final int b;
    public final String c;
    public final String d;

    public hm1(int i, int i2, String str, String str2) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        hm1 hm1Var = (hm1) obj;
        hm1Var.getClass();
        int i = this.a - hm1Var.a;
        return i == 0 ? this.b - hm1Var.b : i;
    }
}
