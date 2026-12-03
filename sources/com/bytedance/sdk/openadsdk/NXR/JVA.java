package com.bytedance.sdk.openadsdk.NXR;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;
import com.xsolla.android.payments.ui.utils.BrowserUtils;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class JVA extends View {
    private float LD;
    private final Paint Lxb;
    private float lk;

    public JVA(Context context) {
        super(context);
        setBackgroundColor(Color.parseColor("#8A8A8A"));
        Paint paint = new Paint();
        this.Lxb = paint;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.lk;
        if (f > BrowserUtils.DEFAULT_WEIGHT) {
            float f2 = this.LD;
            canvas.drawLine(BrowserUtils.DEFAULT_WEIGHT, f2, f, f2, this.Lxb);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = i2;
        this.LD = (1.0f * f) / 2.0f;
        this.Lxb.setStrokeWidth(f);
    }

    public void setProgress(float f) {
        this.lk = getWidth() * f;
        invalidate();
    }
}
