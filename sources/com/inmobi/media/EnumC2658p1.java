package com.inmobi.media;

import android.util.SparseArray;

/* JADX INFO: renamed from: com.inmobi.media.p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC2658p1 {
    d("UNKNOWN"),
    e("PLAYING"),
    /* JADX INFO: Fake field, exist only in values array */
    EF25("PAUSED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF33("COMPLETED");

    public static final C2644o1 b = new C2644o1();
    public static final SparseArray c = new SparseArray();
    public final int a;

    static {
        for (EnumC2658p1 enumC2658p1 : values()) {
            c.put(enumC2658p1.a, enumC2658p1);
        }
    }

    EnumC2658p1(String str) {
        this.a = i;
    }
}
