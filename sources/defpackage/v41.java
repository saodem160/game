package defpackage;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final class v41 {
    public final String a;
    public final String b;

    public v41(JSONObject jSONObject) {
        jSONObject.optString("billingPeriod");
        this.b = jSONObject.optString("priceCurrencyCode");
        this.a = jSONObject.optString("formattedPrice");
        jSONObject.optLong("priceAmountMicros");
        jSONObject.optInt("recurrenceMode");
        jSONObject.optInt("billingCycleCount");
    }
}
