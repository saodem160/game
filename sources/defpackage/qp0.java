package defpackage;

import com.json.b9;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final class qp0 implements Map.Entry {
    public qp0 a;
    public qp0 b;
    public qp0 c;
    public qp0 d;
    public qp0 e;
    public final Object f;
    public Object g;
    public int h;

    public qp0(qp0 qp0Var, Object obj, qp0 qp0Var2, qp0 qp0Var3) {
        this.a = qp0Var;
        this.f = obj;
        this.h = 1;
        this.d = qp0Var2;
        this.e = qp0Var3;
        qp0Var3.d = this;
        qp0Var2.e = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.f;
            if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                Object obj3 = this.g;
                if (obj3 == null) {
                    if (entry.getValue() == null) {
                        return true;
                    }
                } else if (obj3.equals(entry.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.g;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.g;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.g;
        this.g = obj;
        return obj2;
    }

    public final String toString() {
        return this.f + b9.i.b + this.g;
    }

    public qp0() {
        this.f = null;
        this.e = this;
        this.d = this;
    }
}
