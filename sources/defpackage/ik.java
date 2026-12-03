package defpackage;

import androidx.core.os.CancellationSignal$OnCancelListener;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class ik {
    public boolean a;
    public CancellationSignal$OnCancelListener b;
    public boolean c;

    public final void a(CancellationSignal$OnCancelListener cancellationSignal$OnCancelListener) {
        synchronized (this) {
            while (this.c) {
                try {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.b == cancellationSignal$OnCancelListener) {
                return;
            }
            this.b = cancellationSignal$OnCancelListener;
            if (this.a) {
                cancellationSignal$OnCancelListener.onCancel();
            }
        }
    }
}
