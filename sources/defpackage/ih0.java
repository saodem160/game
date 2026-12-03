package defpackage;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.vungle.ads.NativeAd;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ih0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ImageView b;
    public final /* synthetic */ Bitmap c;

    public /* synthetic */ ih0(ImageView imageView, Bitmap bitmap, int i) {
        this.a = i;
        this.b = imageView;
        this.c = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Bitmap bitmap = this.c;
        ImageView imageView = this.b;
        switch (i) {
            case 0:
                imageView.setImageBitmap(bitmap);
                break;
            default:
                NativeAd.d.m92invoke$lambda0(imageView, bitmap);
                break;
        }
    }
}
