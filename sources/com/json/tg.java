package com.json;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public class tg {
    private int a;
    private int b;
    private String c;

    public tg() {
        this.a = 0;
        this.b = 0;
        this.c = "";
    }

    public int a() {
        return this.b;
    }

    public String b() {
        return this.c;
    }

    public int c() {
        return this.a;
    }

    public boolean d() {
        return this.b > 0 && this.a > 0;
    }

    public boolean e() {
        return this.b == 0 && this.a == 0;
    }

    public String toString() {
        return this.c;
    }

    public tg(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }
}
