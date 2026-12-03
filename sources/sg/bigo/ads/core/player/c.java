package sg.bigo.ads.core.player;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static int h = 0;
    public static int i = 3;
    private static boolean j = false;
    public int a = 1;
    public boolean b = false;
    public boolean c = false;
    public boolean d = false;
    public boolean e = false;
    public long f = -1;
    public boolean g = false;

    public static void a() {
        i = 1;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003e  */
    public static c b(int i2) {
        c cVar = new c();
        if (j) {
            cVar.g = true;
            cVar.c = true;
            cVar.b = true;
            cVar.f = 2000L;
        } else if (i2 == 2) {
            cVar.g = true;
            cVar.c = true;
            cVar.b = true;
            cVar.f = 2000L;
            cVar.a = 4;
        } else {
            if (i2 == 3) {
                cVar.g = true;
                cVar.c = true;
            } else if (i2 != 4) {
                if (i2 == 12) {
                    cVar.g = true;
                    cVar.c = true;
                    cVar.b = true;
                    cVar.f = 2000L;
                } else if (i2 == 20) {
                    cVar.c = true;
                }
                cVar.a = 4;
            } else {
                cVar.g = true;
                cVar.c = true;
                cVar.b = true;
            }
            cVar.f = 2000L;
            cVar.a = i;
        }
        i = 3;
        return cVar;
    }

    public static void a(int i2) {
        h = i2;
    }

    public static void a(boolean z) {
        j = z;
    }

    public static int b() {
        return h;
    }
}
