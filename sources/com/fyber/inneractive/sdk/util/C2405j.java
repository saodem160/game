package com.fyber.inneractive.sdk.util;

import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.util.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class C2405j {
    public final ConcurrentLinkedQueue a = new ConcurrentLinkedQueue();
    public final InterfaceC2404i b;

    public C2405j(int i, InterfaceC2404i interfaceC2404i) {
        for (int i2 = 0; i2 < i; i2++) {
            this.a.offer(interfaceC2404i.a());
        }
        this.b = interfaceC2404i;
    }
}
