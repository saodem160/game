package com.facebook.ads.redexgen.core;

import com.xsolla.android.payments.ui.utils.BrowserUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class JM {
    public float A00;
    public EnumC04761d A01;
    public Map<String, String> A02;

    public JM(EnumC04761d enumC04761d) {
        this(enumC04761d, BrowserUtils.DEFAULT_WEIGHT);
    }

    public JM(EnumC04761d enumC04761d, float f) {
        this(enumC04761d, f, null);
    }

    public JM(EnumC04761d enumC04761d, float f, Map<String, String> windowParams) {
        this.A01 = enumC04761d;
        this.A00 = f;
        if (windowParams != null) {
            this.A02 = windowParams;
        } else {
            this.A02 = new HashMap();
        }
    }

    public final float A00() {
        return this.A00;
    }

    public final int A01() {
        return this.A01.A03();
    }

    public final EnumC04761d A02() {
        return this.A01;
    }

    public final Map<String, String> A03() {
        return this.A02;
    }

    public final boolean A04() {
        return this.A01 == EnumC04761d.A0I;
    }
}
