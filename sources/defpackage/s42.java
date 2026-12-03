package defpackage;

import com.json.mq;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s42 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ mq b;

    public /* synthetic */ s42(mq mqVar, int i) {
        this.a = i;
        this.b = mqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        mq mqVar = this.b;
        switch (i) {
            case 0:
                mq.e(mqVar);
                break;
            case 1:
                mq.a(mqVar);
                break;
            case 2:
                mq.c(mqVar);
                break;
            case 3:
                mq.b(mqVar);
                break;
            default:
                mq.d(mqVar);
                break;
        }
    }
}
