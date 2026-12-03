package com.json;

import android.text.TextUtils;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public class e4 {
    private String c;
    private String d;
    private int f;
    private HashSet<String> b = new HashSet<>();
    private boolean a = false;
    private boolean e = false;
    private boolean g = true;

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.b.add(str);
    }

    public HashSet<String> b() {
        return this.b;
    }

    public String c() {
        return this.d;
    }

    public String d() {
        return this.c;
    }

    public boolean e() {
        return this.e;
    }

    public boolean f() {
        return this.a;
    }

    public boolean g() {
        return this.g;
    }

    public void b(String str) {
        this.d = str;
    }

    public void c(String str) {
        this.c = str;
    }

    public void b(boolean z) {
        this.g = z;
    }

    public void c(boolean z) {
        this.e = z;
    }

    public void a(int i) {
        this.f = i;
    }

    public int a() {
        return this.f;
    }

    public void a(boolean z) {
        this.a = z;
    }
}
