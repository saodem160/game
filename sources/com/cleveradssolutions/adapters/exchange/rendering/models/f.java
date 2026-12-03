package com.cleveradssolutions.adapters.exchange.rendering.models;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static final f a;
    public static final f b;
    public static final f c;
    public static final /* synthetic */ f[] d;

    /* JADX INFO: Fake field, exist only in values array */
    f EF0;

    static {
        f fVar = new f("DEFAULT", 0);
        f fVar2 = new f("IMPRESSION", 1);
        a = fVar2;
        f fVar3 = new f("CLICK", 2);
        b = fVar3;
        f fVar4 = new f("LOADED", 3);
        c = fVar4;
        d = new f[]{fVar, fVar2, fVar3, fVar4};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) d.clone();
    }
}
