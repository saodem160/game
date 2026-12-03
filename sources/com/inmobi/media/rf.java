package com.inmobi.media;

import android.content.DialogInterface;
import android.webkit.JsResult;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rf implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ JsResult b;

    public /* synthetic */ rf(JsResult jsResult, int i) {
        this.a = i;
        this.b = jsResult;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.a;
        JsResult jsResult = this.b;
        switch (i2) {
            case 0:
                C2764wa.a(jsResult, dialogInterface, i);
                break;
            case 1:
                C2764wa.b(jsResult, dialogInterface, i);
                break;
            default:
                C2764wa.c(jsResult, dialogInterface, i);
                break;
        }
    }
}
