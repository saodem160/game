package com.google.android.play.core.assetpacks;

import com.google.android.play.core.assetpacks.model.AssetPackStatus;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
final class dp {
    final String a;
    final long b;
    final String c;

    @AssetPackStatus
    int d;
    final long e;
    final List f;

    public dp(String str, long j, @AssetPackStatus int i, long j2, List list, String str2) {
        this.a = str;
        this.b = j;
        this.d = i;
        this.e = j2;
        this.f = list;
        this.c = str2;
    }
}
