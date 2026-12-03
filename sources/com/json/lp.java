package com.json;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public class lp {
    private boolean a;
    private boolean b;
    private boolean c;
    private pp d;
    private int e;
    private int f;

    private lp(boolean z, boolean z2, boolean z3, pp ppVar, int i, int i2) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = ppVar;
        this.e = i;
        this.f = i2;
    }

    public pp a() {
        return this.d;
    }

    public int b() {
        return this.e;
    }

    public int c() {
        return this.f;
    }

    public boolean d() {
        return this.b;
    }

    public boolean e() {
        return this.a;
    }

    public boolean f() {
        return this.c;
    }

    /* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
    public static class b {
        private boolean a = true;
        private boolean b = false;
        private boolean c = false;
        private pp d = null;
        private int e = 0;
        private int f = 0;

        public lp a() {
            return new lp(this.a, this.b, this.c, this.d, this.e, this.f);
        }

        public b a(boolean z, int i) {
            this.c = z;
            this.f = i;
            return this;
        }

        public b a(boolean z, pp ppVar, int i) {
            this.b = z;
            if (ppVar == null) {
                ppVar = pp.PER_DAY;
            }
            this.d = ppVar;
            this.e = i;
            return this;
        }

        public b a(boolean z) {
            this.a = z;
            return this;
        }
    }
}
