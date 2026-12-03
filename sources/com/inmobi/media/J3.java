package com.inmobi.media;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public enum J3 {
    d("NETWORK_UNAVAILABLE_ERROR"),
    e("UNKNOWN_ERROR"),
    f("NETWORK_IO_ERROR"),
    g("OUT_OF_MEMORY_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF5("INVALID_ENCRYPTED_RESPONSE_RECEIVED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF6("RESPONSE_EXCEEDS_SPECIFIED_SIZE_LIMIT"),
    h("GZIP_DECOMPRESSION_FAILED"),
    i("BAD_REQUEST"),
    j("GDPR_COMPLIANCE_ENFORCED"),
    k("GENERIC_HTTP_2XX"),
    l("RESPONSE_PARSING_ERROR"),
    m("RETRY_ATTEMPTED"),
    n("NETWORK_UNAVAILABLE_CONTEXT_LOSS"),
    o("NETWORK_UNAVAILABLE_IDLE_MODE"),
    p("NETWORK_UNAVAILABLE_NO_CONNECTION_M_OR_ABOVE"),
    q("NETWORK_UNAVAILABLE_NO_CONNECTION_BELOW_M"),
    r("NETWORK_UNAVAILABLE_EXCEPTION"),
    s("NETWORK_PREPARE_FAIL"),
    t("NETWORK_UNAVAILABLE_CUSTOM_VALIDATOR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("HTTP_NO_CONTENT"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("HTTP_NOT_MODIFIED"),
    u("HTTP_SEE_OTHER"),
    v("HTTP_SERVER_NOT_FOUND"),
    w("HTTP_MOVED_TEMP"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("HTTP_INTERNAL_SERVER_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("HTTP_NOT_IMPLEMENTED"),
    x("HTTP_BAD_GATEWAY"),
    y("HTTP_SERVER_NOT_AVAILABLE"),
    z("HTTP_GATEWAY_TIMEOUT"),
    /* JADX INFO: Fake field, exist only in values array */
    EF390("HTTP_VERSION_NOT_SUPPORTED");

    public static final I3 b = new I3();
    public static final SparseArray c = new SparseArray();
    public final int a;

    static {
        for (J3 j3 : values()) {
            c.put(j3.a, j3);
        }
    }

    J3(String str) {
        this.a = i;
    }
}
