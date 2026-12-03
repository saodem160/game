package com.bytedance.sdk.openadsdk.IeN;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class LD {
    public static int JXs = 3;
    public static int LD = 0;
    public static int Lxb = -1;
    public static int ZU = 2;
    public static int lk = 1;
    private int lc = Lxb;
    private long ebl = 0;
    private long OY = 0;
    private final List<lk> QAg = new ArrayList();
    private long nBu = 0;

    public void LD(long j) {
        int i;
        int i2 = this.lc;
        if (i2 == Lxb || i2 == (i = JXs)) {
            return;
        }
        this.lc = i;
        this.OY = j;
    }

    public long Lxb(long j, long j2) {
        long j3;
        long j4;
        long j5;
        long jLD;
        long j6 = this.OY;
        if (j6 != 0 && j > j6) {
            return 0L;
        }
        int i = 0;
        for (lk lkVar : this.QAg) {
            if (lkVar.LD() > j) {
                if (j < lkVar.Lxb()) {
                    j5 = i;
                    jLD = lkVar.LD() - lkVar.Lxb();
                } else {
                    j5 = i;
                    jLD = lkVar.LD() - j;
                }
                i = (int) (jLD + j5);
            }
        }
        long j7 = this.ebl;
        long j8 = this.nBu;
        if (j7 < j) {
            if (j8 != 0) {
                if (j8 <= j) {
                    return 0L;
                }
                j4 = j8 - j;
                return j4 - ((long) i);
            }
            long j9 = this.OY;
            if (j9 != 0) {
                return (j9 - j) - ((long) i);
            }
            j3 = j2 - j;
            return j3 - ((long) i);
        }
        if (j8 != 0) {
            if (j8 <= j7) {
                return 0L;
            }
            j4 = j8 - j7;
            return j4 - ((long) i);
        }
        long j10 = this.OY;
        if (j10 != 0) {
            return (j10 - j7) - ((long) i);
        }
        j3 = j2 - j7;
        return j3 - ((long) i);
    }

    public void ZU(long j) {
        int i = this.lc;
        if (i == Lxb || i != ZU) {
            return;
        }
        this.lc = lk;
        this.QAg.add(new lk(this.nBu, j));
        this.nBu = 0L;
    }

    public void lk(long j) {
        int i;
        int i2 = this.lc;
        if (i2 == Lxb || i2 == (i = ZU) || i2 == JXs) {
            return;
        }
        this.lc = i;
        this.nBu = j;
    }

    public void Lxb(long j) {
        this.lc = LD;
        this.ebl = j;
    }

    public int Lxb() {
        return this.lc;
    }
}
