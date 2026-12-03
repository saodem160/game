package com.xsolla.android.mobile;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
final class InstallmentPlanDetails {
    private final int commitmentPaymentsCount;
    private final int subsequentCommitmentPaymentsCount;

    public InstallmentPlanDetails(JSONObject jSONObject) throws JSONException {
        this.commitmentPaymentsCount = jSONObject.getInt("commitmentPaymentsCount");
        this.subsequentCommitmentPaymentsCount = jSONObject.optInt("subsequentCommitmentPaymentsCount");
    }

    public int getCommitmentPaymentsCount() {
        return this.commitmentPaymentsCount;
    }

    public int getSubsequentCommitmentPaymentsCount() {
        return this.subsequentCommitmentPaymentsCount;
    }
}
