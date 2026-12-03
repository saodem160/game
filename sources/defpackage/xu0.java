package defpackage;

import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class xu0 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public xu0(xu0 xu0Var) {
        this.a = xu0Var.a;
        this.b = xu0Var.b;
        this.c = xu0Var.c;
        this.d = xu0Var.d;
        this.e = xu0Var.e;
    }

    public final boolean a() {
        return this.b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xu0)) {
            return false;
        }
        xu0 xu0Var = (xu0) obj;
        return this.a.equals(xu0Var.a) && this.b == xu0Var.b && this.c == xu0Var.c && this.d == xu0Var.d && this.e == xu0Var.e;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public xu0(Object obj, long j) {
        this(obj, -1, -1, j, -1);
    }

    public xu0(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public xu0(Object obj) {
        this(obj, -1L);
    }

    public xu0(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }
}
