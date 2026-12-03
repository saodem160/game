package com.bytedance.sdk.component.lk.Lxb;

import android.os.SystemClock;
import defpackage.o60;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class Lxb {
    long JXs;
    long LD;
    long Lxb = SystemClock.elapsedRealtime();
    long OY;
    long ZU;
    long ebl;
    long lc;
    long lk;

    public void IeN() {
        this.LD = SystemClock.elapsedRealtime();
    }

    public void JVA() {
        this.ebl = SystemClock.elapsedRealtime();
    }

    public void JXs() {
        this.lc = SystemClock.elapsedRealtime();
    }

    public void LD() {
        this.ZU = SystemClock.elapsedRealtime();
    }

    public void Lxb() {
        this.lk = SystemClock.elapsedRealtime();
    }

    public void NXR() {
        this.OY = SystemClock.elapsedRealtime();
    }

    public long OY() {
        return this.ZU;
    }

    public long QAg() {
        return this.JXs;
    }

    public long STP() {
        return this.LD;
    }

    public long ZU() {
        return this.Lxb;
    }

    public long ebl() {
        return this.lk;
    }

    public long lc() {
        return this.lc;
    }

    public void lk() {
        this.JXs = SystemClock.elapsedRealtime();
    }

    public long nBu() {
        return this.ebl;
    }

    public long sLN() {
        return this.OY;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RequestHttpTime{requestBuildTs=");
        sb.append(this.Lxb);
        sb.append(", asyncCallExecTs=");
        sb.append(this.LD);
        sb.append(", requestStartExecTs=");
        sb.append(this.lk);
        sb.append(", requestConnectStartTs=");
        sb.append(this.ZU);
        sb.append(", requestConnectFinishTs=");
        sb.append(this.JXs);
        sb.append(", reqCallServerStartTs=");
        sb.append(this.ebl);
        sb.append(", reqCallServerFinishTs=");
        return o60.n(sb, this.OY, '}');
    }
}
