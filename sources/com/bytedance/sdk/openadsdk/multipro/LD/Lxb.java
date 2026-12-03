package com.bytedance.sdk.openadsdk.multipro.LD;

import com.json.mediationsdk.utils.IronSourceConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class Lxb {
    public long JXs;
    public boolean LD;
    public boolean Lxb;
    public boolean ZU;
    public long ebl;
    public long lc;
    public boolean lk;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.multipro.LD.Lxb$Lxb, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
    public interface InterfaceC0130Lxb {
        Lxb lc();
    }

    public static Lxb Lxb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Lxb lxb = new Lxb();
        lxb.LD(jSONObject.optBoolean("isCompleted"));
        lxb.lk(jSONObject.optBoolean("isFromVideoDetailPage"));
        lxb.ZU(jSONObject.optBoolean("isFromDetailPage"));
        lxb.Lxb(jSONObject.optLong(IronSourceConstants.EVENTS_DURATION));
        lxb.LD(jSONObject.optLong("totalPlayDuration"));
        lxb.lk(jSONObject.optLong("currentPlayPosition"));
        lxb.Lxb(jSONObject.optBoolean("isAutoPlay"));
        return lxb;
    }

    public Lxb LD(boolean z) {
        this.Lxb = z;
        return this;
    }

    public Lxb ZU(boolean z) {
        this.lk = z;
        return this;
    }

    public Lxb lk(boolean z) {
        this.LD = z;
        return this;
    }

    public Lxb LD(long j) {
        this.lc = j;
        return this;
    }

    public Lxb lk(long j) {
        this.ebl = j;
        return this;
    }

    public Lxb Lxb(long j) {
        this.JXs = j;
        return this;
    }

    public JSONObject Lxb() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isCompleted", this.Lxb);
            jSONObject.put("isFromVideoDetailPage", this.LD);
            jSONObject.put("isFromDetailPage", this.lk);
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, this.JXs);
            jSONObject.put("totalPlayDuration", this.lc);
            jSONObject.put("currentPlayPosition", this.ebl);
            jSONObject.put("isAutoPlay", this.ZU);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public Lxb Lxb(boolean z) {
        this.ZU = z;
        return this;
    }
}
