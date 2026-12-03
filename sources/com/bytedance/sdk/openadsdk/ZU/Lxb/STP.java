package com.bytedance.sdk.openadsdk.ZU.Lxb;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class STP {
    public static STP Lxb = new STP();
    private Lxb LD;
    private volatile boolean ZU;
    private final Map<String, Lxb> lk = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
    public static class Lxb {
        private final int LD;
        private final int Lxb;

        public Lxb(int i, int i2) {
            this.Lxb = (i < 0 || i > 5) ? 3 : i;
            this.LD = i2 < 10 ? 30 : i2;
        }

        public int LD() {
            return this.LD;
        }

        public int Lxb() {
            return this.Lxb;
        }
    }

    private int lk() {
        Lxb lxb = this.LD;
        if (lxb != null) {
            return lxb.LD();
        }
        return 30;
    }

    public int LD(String str) {
        Lxb lxb = this.lk.get(str);
        return lxb == null ? lk() : lxb.LD();
    }

    public int Lxb(String str) {
        if (!Lxb()) {
            return 4;
        }
        Lxb lxb = this.lk.get(str);
        return lxb == null ? LD() : lxb.Lxb();
    }

    private int LD() {
        Lxb lxb = this.LD;
        if (lxb != null) {
            return lxb.Lxb();
        }
        return 3;
    }

    public void Lxb(String str, Lxb lxb) {
        if (TextUtils.isEmpty(str) || lxb == null) {
            return;
        }
        this.lk.put(str, lxb);
    }

    public void Lxb(Lxb lxb) {
        this.LD = lxb;
    }

    public boolean Lxb() {
        return this.ZU;
    }

    public void Lxb(boolean z) {
        this.ZU = z;
    }
}
