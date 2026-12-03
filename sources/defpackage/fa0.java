package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.xsolla.android.payments.ui.utils.BrowserUtils;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class fa0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ga0 b;

    public /* synthetic */ fa0(ga0 ga0Var, int i) {
        this.a = i;
        this.b = ga0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        ga0 ga0Var = this.b;
        switch (i) {
            case 0:
                ViewParent parent = ga0Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                ga0Var.a();
                View view = ga0Var.d;
                if (view.isEnabled() && !view.isLongClickable() && ga0Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, BrowserUtils.DEFAULT_WEIGHT, BrowserUtils.DEFAULT_WEIGHT, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    ga0Var.g = true;
                    break;
                }
                break;
        }
    }
}
