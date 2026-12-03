package com.inmobi.media;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.inmobi.media.y6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2788y6 implements InterfaceC2774x6 {
    public final InterfaceC2774x6 a;
    public final AtomicBoolean b;

    public C2788y6(InterfaceC2774x6 interfaceC2774x6) {
        interfaceC2774x6.getClass();
        this.a = interfaceC2774x6;
        this.b = new AtomicBoolean(false);
    }

    @Override // com.inmobi.media.InterfaceC2774x6
    public final void a() {
        if (this.b.getAndSet(false)) {
            this.a.a();
        }
    }

    @Override // com.inmobi.media.InterfaceC2774x6
    public final void b() {
        if (this.b.getAndSet(true)) {
            return;
        }
        this.a.b();
    }
}
