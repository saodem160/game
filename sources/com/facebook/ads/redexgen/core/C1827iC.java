package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.iC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1827iC implements InterfaceC0745Cj {
    public int A00;
    public final InterfaceC0745Cj A01;
    public final InterfaceC0745Cj A02;

    public C1827iC(InterfaceC0745Cj interfaceC0745Cj, int i, InterfaceC0745Cj interfaceC0745Cj2) {
        this.A01 = interfaceC0745Cj;
        this.A00 = i;
        this.A02 = interfaceC0745Cj2;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0745Cj
    public final void AGG(String str) {
        if (this.A00 > 0) {
            this.A01.AGG(str);
            this.A01.flush();
            this.A00--;
            return;
        }
        this.A02.AGG(str);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0745Cj
    public final void flush() {
        this.A02.flush();
    }
}
