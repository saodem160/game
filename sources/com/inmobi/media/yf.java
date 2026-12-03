package com.inmobi.media;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yf implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ GestureDetectorOnGestureListenerC2792ya b;

    public /* synthetic */ yf(int i, GestureDetectorOnGestureListenerC2792ya gestureDetectorOnGestureListenerC2792ya) {
        this.a = i;
        this.b = gestureDetectorOnGestureListenerC2792ya;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        GestureDetectorOnGestureListenerC2792ya gestureDetectorOnGestureListenerC2792ya = this.b;
        switch (i) {
            case 0:
                GestureDetectorOnGestureListenerC2792ya.b(gestureDetectorOnGestureListenerC2792ya);
                break;
            default:
                GestureDetectorOnGestureListenerC2792ya.a(gestureDetectorOnGestureListenerC2792ya);
                break;
        }
    }
}
