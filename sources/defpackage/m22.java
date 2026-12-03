package defpackage;

import android.view.MotionEvent;
import android.view.View;
import com.applovin.impl.adview.b;
import com.applovin.impl.t1;
import com.inmobi.media.C2764wa;
import com.inmobi.media.N6;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m22 implements View.OnTouchListener {
    public final /* synthetic */ int a;

    public /* synthetic */ m22(int i) {
        this.a = i;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                return b.a(view, motionEvent);
            case 1:
                return N6.a(view, motionEvent);
            case 2:
                return C2764wa.a(view, motionEvent);
            default:
                return t1.a(view, motionEvent);
        }
    }
}
