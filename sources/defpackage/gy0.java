package defpackage;

import android.content.DialogInterface;
import com.applovin.impl.adview.a;
import com.applovin.impl.h;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gy0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gy0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                hy0.m315showGdpr$lambda9((hy0) obj, dialogInterface);
                break;
            case 1:
                ((a) obj).a(dialogInterface);
                break;
            case 2:
                ((h) obj).a(dialogInterface);
                break;
            default:
                ((Runnable) obj).run();
                break;
        }
    }
}
