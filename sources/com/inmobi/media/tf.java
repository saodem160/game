package com.inmobi.media;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tf implements View.OnTouchListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ C2771x3 b;

    public /* synthetic */ tf(C2771x3 c2771x3, int i) {
        this.a = i;
        this.b = c2771x3;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i = this.a;
        C2771x3 c2771x3 = this.b;
        switch (i) {
            case 0:
                return C2771x3.a(c2771x3, view, motionEvent);
            case 1:
                return C2771x3.c(c2771x3, view, motionEvent);
            case 2:
                return C2771x3.b(c2771x3, view, motionEvent);
            default:
                return C2771x3.d(c2771x3, view, motionEvent);
        }
    }
}
