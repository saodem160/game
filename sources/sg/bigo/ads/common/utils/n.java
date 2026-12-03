package sg.bigo.ads.common.utils;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes4.dex */
public abstract class n {
    private long a;
    final long d;
    long e;
    long f;
    long g;
    boolean h = false;
    public boolean i = false;

    @SuppressLint({"HandlerLeak"})
    private final Handler b = new Handler() { // from class: sg.bigo.ads.common.utils.n.1
        /* JADX WARN: Code duplicated, block: B:20:0x0039 A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #0 {all -> 0x0024, blocks: (B:4:0x0003, B:6:0x0009, B:9:0x000e, B:12:0x001e, B:15:0x0026, B:17:0x002c, B:19:0x0032, B:23:0x0041, B:24:0x0045, B:20:0x0039, B:25:0x0057), top: B:29:0x0003 }] */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            long j;
            n nVar;
            synchronized (n.this) {
                try {
                    n nVar2 = n.this;
                    if (!nVar2.h && !nVar2.i) {
                        long jElapsedRealtime = nVar2.e - SystemClock.elapsedRealtime();
                        n nVar3 = n.this;
                        if (jElapsedRealtime <= 0) {
                            nVar3.i = true;
                            nVar3.a();
                        } else {
                            long j2 = nVar3.f;
                            if (j2 > 0) {
                                long j3 = nVar3.g;
                                if (j3 > 0) {
                                    j = nVar3.d - (j3 - j2);
                                    nVar3.g = 0L;
                                } else {
                                    j = nVar3.d;
                                }
                            } else {
                                j = nVar3.d;
                            }
                            while (true) {
                                nVar = n.this;
                                if (j >= 0) {
                                    break;
                                } else {
                                    j += nVar.d;
                                }
                            }
                            nVar.a(jElapsedRealtime);
                            n.this.f = SystemClock.elapsedRealtime();
                            sendMessageDelayed(obtainMessage(1), j);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    public n(long j, long j2) {
        this.d = j2;
        this.a = j;
    }

    public abstract void a();

    public abstract void a(long j);

    public final synchronized void b() {
        this.h = true;
        this.b.removeMessages(1);
    }

    public final synchronized n c() {
        this.h = false;
        if (this.a <= 0) {
            if (!this.i) {
                this.i = true;
                a();
            }
            return this;
        }
        this.e = SystemClock.elapsedRealtime() + this.a;
        Handler handler = this.b;
        handler.sendMessage(handler.obtainMessage(1));
        return this;
    }

    public final void d() {
        if (this.i || this.h) {
            return;
        }
        b();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.g = jElapsedRealtime;
        this.a = this.e - jElapsedRealtime;
    }

    public final boolean e() {
        return !this.i && this.h;
    }
}
