package defpackage;

import com.json.gl;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x32 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ gl b;

    public /* synthetic */ x32(gl glVar, int i) {
        this.a = i;
        this.b = glVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        gl glVar = this.b;
        switch (i) {
            case 0:
                gl.a(glVar);
                break;
            case 1:
                gl.f(glVar);
                break;
            case 2:
                gl.b(glVar);
                break;
            case 3:
                gl.g(glVar);
                break;
            case 4:
                gl.c(glVar);
                break;
            case 5:
                gl.d(glVar);
                break;
            default:
                gl.e(glVar);
                break;
        }
    }
}
