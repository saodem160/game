package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class yq {
    public final Uri a;
    public final boolean b;

    public yq(boolean z, Uri uri) {
        this.a = uri;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!yq.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        yq yqVar = (yq) obj;
        return this.a.equals(yqVar.a) && this.b == yqVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }
}
