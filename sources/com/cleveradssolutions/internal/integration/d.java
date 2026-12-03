package com.cleveradssolutions.internal.integration;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import com.json.w6;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;

    public /* synthetic */ d(View view, int i) {
        this.a = i;
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        final View view = this.b;
        switch (i) {
            case 0:
                Context context = view.getContext();
                context.getClass();
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                displayMetrics.getClass();
                int i2 = (int) ((300.0f * displayMetrics.density) + 0.5f);
                final int measuredHeight = view.getMeasuredHeight();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = i2;
                view.setLayoutParams(layoutParams);
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i2, measuredHeight);
                valueAnimatorOfInt.setDuration(1000L);
                valueAnimatorOfInt.setStartDelay(3000L);
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.cleveradssolutions.internal.integration.e
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        valueAnimator.getClass();
                        Object animatedValue = valueAnimator.getAnimatedValue();
                        animatedValue.getClass();
                        int iIntValue = ((Integer) animatedValue).intValue();
                        View view2 = view;
                        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                        if (iIntValue == measuredHeight) {
                            iIntValue = -2;
                        }
                        layoutParams2.height = iIntValue;
                        view2.setLayoutParams(layoutParams2);
                    }
                });
                valueAnimatorOfInt.start();
                break;
            default:
                w6.a.a(view);
                break;
        }
    }
}
