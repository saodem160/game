package com.inmobi.media;

import android.content.DialogInterface;
import android.net.Uri;
import android.webkit.GeolocationPermissions;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qf implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Comparable c;

    public /* synthetic */ qf(Object obj, Comparable comparable, int i) {
        this.a = i;
        this.b = obj;
        this.c = comparable;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.a;
        Comparable comparable = this.c;
        Object obj = this.b;
        switch (i2) {
            case 0:
                C2764wa.a((GeolocationPermissions.Callback) obj, (String) comparable, dialogInterface, i);
                break;
            case 1:
                C2764wa.b((GeolocationPermissions.Callback) obj, (String) comparable, dialogInterface, i);
                break;
            default:
                ((com.applovin.impl.q0) obj).a((Uri) comparable, dialogInterface, i);
                break;
        }
    }
}
