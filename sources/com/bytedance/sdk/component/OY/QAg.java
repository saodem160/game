package com.bytedance.sdk.component.OY;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class QAg implements ThreadFactory {
    public static final String THREAD_GROUP_NAME_PRE = "csj_g_";
    public static final String THREAD_NAME_PRE = "csj_";
    protected final String LD;
    protected final ThreadGroup Lxb;
    private final AtomicInteger ZU;
    protected int lk;

    public QAg(int i, String str) {
        this.ZU = new AtomicInteger(1);
        this.lk = i;
        this.Lxb = new ThreadGroup(THREAD_GROUP_NAME_PRE.concat(String.valueOf(str)));
        this.LD = THREAD_NAME_PRE.concat(String.valueOf(str));
    }

    public Thread Lxb(ThreadGroup threadGroup, Runnable runnable, String str) {
        return new Thread(threadGroup, runnable, str);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread threadLxb = Lxb(this.Lxb, runnable, this.LD + this.ZU.getAndIncrement());
        if (threadLxb.isDaemon()) {
            threadLxb.setDaemon(false);
        }
        int i = this.lk;
        if (i > 10 || i <= 0) {
            i = 5;
            this.lk = 5;
        }
        threadLxb.setPriority(i);
        return threadLxb;
    }

    public QAg(String str) {
        this(5, str);
    }
}
