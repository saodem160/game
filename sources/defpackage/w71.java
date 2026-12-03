package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class w71 {
    public SparseArray a;
    public int b;

    public final v71 a(int i) {
        SparseArray sparseArray = this.a;
        v71 v71Var = (v71) sparseArray.get(i);
        if (v71Var != null) {
            return v71Var;
        }
        v71 v71Var2 = new v71();
        sparseArray.put(i, v71Var2);
        return v71Var2;
    }
}
