package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final class is0 extends w31 {
    public long[] a;
    public int b;

    @Override // defpackage.w31
    public final Object a() {
        return Arrays.copyOf(this.a, this.b);
    }

    @Override // defpackage.w31
    public final void b(int i) {
        long[] jArr = this.a;
        if (jArr.length < i) {
            int length = jArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(jArr, i);
        }
    }

    @Override // defpackage.w31
    public final int d() {
        return this.b;
    }
}
