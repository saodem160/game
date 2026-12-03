package com.pgl.ssdk;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final class j0 implements SensorEventListener {
    private static j0 a;
    private SensorManager b;
    private int c;
    private int d = 0;
    private float[] e = new float[3];
    private List<String> f = new ArrayList();

    private j0(Context context) {
        this.b = null;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            try {
                this.b = (SensorManager) applicationContext.getSystemService("sensor");
            } catch (Throwable unused) {
            }
        }
    }

    private synchronized void d() {
        try {
            SensorManager sensorManager = this.b;
            if (sensorManager != null) {
                if (this.c == 0) {
                    if (!this.b.registerListener(this, sensorManager.getDefaultSensor(1), 3)) {
                        return;
                    }
                }
                this.c++;
            }
        } catch (Exception unused) {
        }
    }

    private synchronized void e() {
        try {
            SensorManager sensorManager = this.b;
            if (sensorManager != null) {
                int i = this.c - 1;
                this.c = i;
                if (i == 0) {
                    sensorManager.unregisterListener(this);
                }
            }
        } catch (Exception unused) {
        }
    }

    public void a() {
        String strC = c();
        if (strC == null) {
            return;
        }
        this.f.add(strC);
        try {
            int size = this.f.size();
            if (size > 20) {
                ArrayList arrayList = new ArrayList(this.f.subList(size - 10, size));
                this.f.clear();
                this.f = arrayList;
            }
        } catch (Throwable unused) {
        }
    }

    public synchronized String b() {
        String strSubstring = "";
        int size = this.f.size();
        if (size <= 0) {
            return "";
        }
        List<String> list = this.f;
        if (size == 1) {
            return list.get(0);
        }
        int i = size - 10;
        if (i <= 0) {
            i = 0;
        }
        try {
            List<String> listSubList = list.subList(i, size);
            for (int i2 = 0; i2 < listSubList.size(); i2++) {
                strSubstring = strSubstring + listSubList.get(i2) + "|";
            }
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        } catch (Throwable unused) {
        }
        return strSubstring;
    }

    public String c() {
        String str;
        try {
            try {
                d();
                synchronized (this) {
                    int i = 0;
                    while (this.d == 0 && i < 10) {
                        try {
                            i++;
                            wait(100L);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                DecimalFormat decimalFormat = new DecimalFormat("0.0");
                str = decimalFormat.format(this.e[0]) + "," + decimalFormat.format(this.e[1]) + "," + decimalFormat.format(this.e[2]);
            } catch (Throwable unused) {
                DecimalFormat decimalFormat2 = new DecimalFormat("0.0");
                str = decimalFormat2.format(this.e[0]) + "," + decimalFormat2.format(this.e[1]) + "," + decimalFormat2.format(this.e[2]);
            }
        } catch (Throwable unused2) {
            str = null;
        }
        e();
        this.d = 0;
        return str;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        this.e = sensorEvent.values;
        this.d = 1;
    }

    public static j0 a(Context context) {
        j0 j0Var;
        j0 j0Var2 = a;
        if (j0Var2 != null) {
            return j0Var2;
        }
        synchronized (j0.class) {
            try {
                j0Var = a;
                if (j0Var == null) {
                    j0Var = new j0(context);
                    a = j0Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return j0Var;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }
}
