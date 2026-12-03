package defpackage;

import android.util.Log;
import kotlinx.coroutines.scheduling.TaskContext;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class zr0 implements TaskContext {
    public static final Object b = new Object();
    public static volatile zr0 c;
    public final int a;

    public /* synthetic */ zr0(int i) {
        this.a = i;
    }

    public static zr0 e() {
        zr0 zr0Var;
        synchronized (b) {
            try {
                if (c == null) {
                    c = new zr0(3);
                }
                zr0Var = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zr0Var;
    }

    public static String g(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        if (length >= 20) {
            sb.append(str.substring(0, 20));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    @Override // kotlinx.coroutines.scheduling.TaskContext
    public int a() {
        return this.a;
    }

    public void b(String str, String str2) {
        if (this.a <= 3) {
            Log.d(str, str2);
        }
    }

    public void c(String str, String str2) {
        if (this.a <= 6) {
            Log.e(str, str2);
        }
    }

    public void d(String str, String str2, Throwable th) {
        if (this.a <= 6) {
            Log.e(str, str2, th);
        }
    }

    public void f(String str, String str2) {
        if (this.a <= 4) {
            Log.i(str, str2);
        }
    }

    public void h(String str, String str2) {
        if (this.a <= 5) {
            Log.w(str, str2);
        }
    }
}
