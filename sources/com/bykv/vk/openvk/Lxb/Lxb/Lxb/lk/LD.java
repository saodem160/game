package com.bykv.vk.openvk.Lxb.Lxb.Lxb.lk;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class LD {
    private double JVA;
    private String JXs;
    private int LD;
    private int Lxb;
    private int NXR;
    private String OY;
    private String QAg;
    private double ZU;
    private String ebl;
    private String lc;
    private long lk;
    private String nBu;
    private int sLN;
    private float STP = -1.0f;
    private int IeN = 0;
    private int VVE = 0;
    private int kqm = 0;
    private int brP = 0;
    private int tD = 307200;
    private int DY = 1;

    public int DY() {
        return this.VVE;
    }

    public int HD() {
        return this.DY;
    }

    public int IeN() {
        int i = this.tD;
        if (i < 0) {
            i = 307200;
            this.tD = 307200;
        }
        long j = i;
        long j2 = this.lk;
        if (j <= j2) {
            return i;
        }
        int i2 = (int) j2;
        this.tD = i2;
        return i2;
    }

    public String JVA() {
        return this.ebl;
    }

    public long JXs() {
        return this.lk;
    }

    public int LD() {
        return this.Lxb;
    }

    public int Lxb() {
        return this.sLN;
    }

    public String NXR() {
        return this.QAg;
    }

    public float OY() {
        return this.STP;
    }

    public String QAg() {
        return this.JXs;
    }

    public String STP() {
        if (TextUtils.isEmpty(this.nBu)) {
            this.nBu = com.bykv.vk.openvk.Lxb.Lxb.Lxb.ebl.LD.Lxb(this.ebl);
        }
        return this.nBu;
    }

    public boolean Sfi() {
        return this.kqm == 0;
    }

    public int VVE() {
        return this.kqm;
    }

    public int ZU() {
        return this.NXR;
    }

    public JSONObject brP() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cover_height", LD());
            jSONObject.put("cover_url", nBu());
            jSONObject.put("cover_width", lk());
            jSONObject.put(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, sLN());
            jSONObject.put("file_hash", STP());
            jSONObject.put("resolution", QAg());
            jSONObject.put("size", JXs());
            jSONObject.put("video_duration", lc());
            jSONObject.put("video_url", JVA());
            jSONObject.put("playable_download_url", NXR());
            jSONObject.put("if_playable_loading_show", tD());
            jSONObject.put("remove_loading_page_type", DY());
            jSONObject.put("fallback_endcard_judge", Lxb());
            jSONObject.put("video_preload_size", IeN());
            jSONObject.put("reward_video_cached_type", VVE());
            jSONObject.put("execute_cached_type", kqm());
            jSONObject.put("endcard_render", ZU());
            jSONObject.put("replay_time", HD());
            jSONObject.put("play_speed_ratio", OY());
            if (ebl() > 0.0d) {
                jSONObject.put("start", ebl());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public double ebl() {
        return this.JVA;
    }

    public int kqm() {
        return this.brP;
    }

    public double lc() {
        return this.ZU;
    }

    public int lk() {
        return this.LD;
    }

    public void nBu(int i) {
        this.DY = Math.min(4, Math.max(1, i));
    }

    public String sLN() {
        return this.OY;
    }

    public int tD() {
        return this.IeN;
    }

    public void JXs(String str) {
        this.QAg = str;
    }

    public void LD(int i) {
        this.Lxb = i;
    }

    public void Lxb(int i) {
        this.sLN = i;
    }

    public void OY(int i) {
        this.IeN = i;
    }

    public void QAg(int i) {
        this.VVE = i;
    }

    public void ZU(int i) {
        this.NXR = i;
    }

    public void ebl(int i) {
        this.brP = i;
    }

    public void lc(String str) {
        this.nBu = str;
    }

    public void lk(int i) {
        this.LD = i;
    }

    public void JXs(int i) {
        this.tD = i;
    }

    public void LD(String str) {
        this.lc = str;
    }

    public void Lxb(long j) {
        this.lk = j;
    }

    public void ZU(String str) {
        this.OY = str;
    }

    public void lc(int i) {
        this.kqm = i;
    }

    public void lk(String str) {
        this.ebl = str;
    }

    public void Lxb(double d) {
        this.ZU = d;
    }

    public void Lxb(String str) {
        this.JXs = str;
    }

    public String nBu() {
        return this.lc;
    }
}
