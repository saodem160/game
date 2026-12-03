package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.i9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1824i9 implements InterfaceC0745Cj {
    public int A00;
    public final InterfaceC0745Cj A01;

    public C1824i9(InterfaceC0745Cj interfaceC0745Cj, int i) {
        this.A01 = interfaceC0745Cj;
        this.A00 = i;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0745Cj
    public final void AGG(String str) {
        if (this.A00 > 0) {
            this.A01.AGG(str);
            this.A00--;
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0745Cj
    public final void flush() {
        this.A01.flush();
    }
}
