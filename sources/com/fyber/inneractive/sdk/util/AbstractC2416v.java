package com.fyber.inneractive.sdk.util;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.util.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC2416v {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[EnumC2418x.values().length];
        a = iArr;
        try {
            iArr[EnumC2418x.Mraid.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[EnumC2418x.Video.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
