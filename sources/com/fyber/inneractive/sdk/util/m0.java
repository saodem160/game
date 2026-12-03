package com.fyber.inneractive.sdk.util;

import android.net.Uri;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class m0 implements Comparable {
    public final l0 a;
    public final Uri b;
    public final List c;

    public m0(l0 l0Var, Uri uri, List list) {
        this.a = l0Var;
        this.b = uri;
        this.c = list;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.mPriority.compareTo(((m0) obj).a.mPriority);
    }
}
