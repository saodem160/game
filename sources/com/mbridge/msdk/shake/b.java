package com.mbridge.msdk.shake;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.xsolla.android.payments.ui.utils.BrowserUtils;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements SensorEventListener {
    public long a = 0;
    public float b = BrowserUtils.DEFAULT_WEIGHT;
    public float c = BrowserUtils.DEFAULT_WEIGHT;
    public float d = BrowserUtils.DEFAULT_WEIGHT;
    private int e;
    private int f;

    public b(int i, int i2) {
        this.e = i;
        this.f = i2;
    }

    public abstract void a();

    /* JADX WARN: Code duplicated, block: B:14:0x0048  */
    /* JADX WARN: Code duplicated, block: B:16:0x0057  */
    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        long jCurrentTimeMillis;
        float[] fArr = sensorEvent.values;
        float f = -fArr[0];
        float f2 = -fArr[1];
        float f3 = -fArr[2];
        float f4 = this.b;
        if (f4 == BrowserUtils.DEFAULT_WEIGHT || Math.abs(f - f4) <= this.e) {
            float f5 = this.c;
            if (f5 == BrowserUtils.DEFAULT_WEIGHT || Math.abs(f2 - f5) <= this.e) {
                float f6 = this.d;
                if (f6 != BrowserUtils.DEFAULT_WEIGHT && Math.abs(f3 - f6) > this.e) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - this.a > this.f) {
                        this.a = jCurrentTimeMillis;
                        a();
                    }
                }
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.a > this.f) {
                    this.a = jCurrentTimeMillis;
                    a();
                }
            }
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.a > this.f) {
                this.a = jCurrentTimeMillis;
                a();
            }
        }
        this.b = f;
        this.c = f2;
        this.d = f3;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }
}
