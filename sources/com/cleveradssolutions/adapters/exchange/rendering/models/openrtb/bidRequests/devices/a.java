package com.cleveradssolutions.adapters.exchange.rendering.models.openrtb.bidRequests.devices;

import com.cleveradssolutions.adapters.exchange.rendering.models.openrtb.bidRequests.b;
import com.json.fe;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends b {
    public Float a = null;
    public Float b = null;
    public final Integer c = null;
    public final String d = null;

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt(fe.s, this.a);
        jSONObject.putOpt("lon", this.b);
        jSONObject.putOpt("type", this.c);
        jSONObject.putOpt("accuracy", null);
        jSONObject.putOpt("lastfix", null);
        jSONObject.putOpt(ImpressionData.IMPRESSION_DATA_KEY_COUNTRY, this.d);
        jSONObject.putOpt(TtmlNode.TAG_REGION, null);
        jSONObject.putOpt("regionfips104", null);
        jSONObject.putOpt("metro", null);
        jSONObject.putOpt("city", null);
        jSONObject.putOpt("zip", null);
        jSONObject.putOpt("utcoffset", null);
        return jSONObject;
    }
}
