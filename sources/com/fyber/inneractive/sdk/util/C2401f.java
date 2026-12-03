package com.fyber.inneractive.sdk.util;

import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.util.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class C2401f {
    public static final C2401f b = new C2401f();
    public final ConcurrentLinkedQueue a = new ConcurrentLinkedQueue();

    public C2401f() {
        for (int i = 0; i < 2; i++) {
            this.a.offer(ByteBuffer.allocateDirect(16384));
        }
    }
}
