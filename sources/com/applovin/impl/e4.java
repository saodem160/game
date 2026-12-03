package com.applovin.impl;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class e4 {
    private final String a;
    private Map b;

    private e4(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public static e4 a(String str) {
        return a(str, null);
    }

    public String b() {
        return this.a;
    }

    public String toString() {
        return "PendingReward{result='" + this.a + "'params='" + this.b + "'}";
    }

    public static e4 a(String str, Map map) {
        return new e4(str, map);
    }

    public Map a() {
        return this.b;
    }
}
