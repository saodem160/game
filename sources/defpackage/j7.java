package defpackage;

import android.view.MotionEvent;
import android.view.View;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.vungle.ads.internal.ui.view.MRAIDAdWidget;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j7 implements View.OnTouchListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j7(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return AndroidWebViewContainer._init_$lambda$1((AndroidWebViewContainer) obj, view, motionEvent);
            default:
                return MRAIDAdWidget.m108bindListeners$lambda0((MRAIDAdWidget) obj, view, motionEvent);
        }
    }
}
