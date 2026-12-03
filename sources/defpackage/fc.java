package defpackage;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fc {
    public final /* synthetic */ int a = 1;
    public int b;

    public fc(int i) {
        this.b = i;
    }

    public static String b(int i) {
        return "" + ((char) ((i >> 24) & 255)) + ((char) ((i >> 16) & 255)) + ((char) ((i >> 8) & 255)) + ((char) (i & 255));
    }

    public static int d(int i) {
        return (i >> 24) & 255;
    }

    public void a(int i) {
        this.b = i | this.b;
    }

    public boolean c(int i) {
        return (this.b & i) == i;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return b(this.b);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ fc() {
    }
}
