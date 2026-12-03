package com.cleveradssolutions.adapters.exchange.rendering.video;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static final f a;
    public static final f b;
    public static final f c;
    public static final f d;
    public static final f e;
    public static final f f;
    public static final f g;
    public static final f h;
    public static final f i;
    public static final f j;
    public static final f k;
    public static final f l;
    public static final /* synthetic */ f[] m;

    static {
        f fVar = new f("AD_CREATIVEVIEW", 0);
        a = fVar;
        f fVar2 = new f("AD_START", 1);
        b = fVar2;
        f fVar3 = new f("AD_FIRSTQUARTILE", 2);
        c = fVar3;
        f fVar4 = new f("AD_MIDPOINT", 3);
        d = fVar4;
        f fVar5 = new f("AD_THIRDQUARTILE", 4);
        e = fVar5;
        f fVar6 = new f("AD_COMPLETE", 5);
        f = fVar6;
        f fVar7 = new f("AD_MUTE", 6);
        f fVar8 = new f("AD_UNMUTE", 7);
        f fVar9 = new f("AD_PAUSE", 8);
        g = fVar9;
        f fVar10 = new f("AD_REWIND", 9);
        f fVar11 = new f("AD_RESUME", 10);
        h = fVar11;
        f fVar12 = new f("AD_FULLSCREEN", 11);
        f fVar13 = new f("AD_EXITFULLSCREEN", 12);
        f fVar14 = new f("AD_EXPAND", 13);
        f fVar15 = new f("AD_COLLAPSE", 14);
        f fVar16 = new f("AD_ACCEPTINVITATION", 15);
        f fVar17 = new f("AD_ACCEPTINVITATIONLINEAR", 16);
        f fVar18 = new f("AD_CLOSELINEAR", 17);
        f fVar19 = new f("AD_CLOSE", 18);
        i = fVar19;
        f fVar20 = new f("AD_SKIP", 19);
        f fVar21 = new f("AD_ERROR", 20);
        j = fVar21;
        f fVar22 = new f("AD_IMPRESSION", 21);
        k = fVar22;
        f fVar23 = new f("AD_CLICK", 22);
        l = fVar23;
        m = new f[]{fVar, fVar2, fVar3, fVar4, fVar5, fVar6, fVar7, fVar8, fVar9, fVar10, fVar11, fVar12, fVar13, fVar14, fVar15, fVar16, fVar17, fVar18, fVar19, fVar20, fVar21, fVar22, fVar23};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) m.clone();
    }
}
