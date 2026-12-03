package com.xsolla.android.mobile;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
enum ResponseCode {
    UNKNOWN(-999),
    FEATURE_NOT_SUPPORTED(-2),
    SERVICE_DISCONNECTED(-1),
    OK(0),
    USER_CANCELED(1),
    SERVICE_UNAVAILABLE(2),
    BILLING_UNAVAILABLE(3),
    ITEM_UNAVAILABLE(4),
    DEVELOPER_ERROR(5),
    ERROR(6),
    ITEM_ALREADY_OWNED(7),
    ITEM_NOT_OWNED(8),
    NETWORK_ERROR(12);

    private static final Map<Integer, ResponseCode> intToEnumDict;
    private final int value;

    static {
        ResponseCode[] responseCodeArrValues = values();
        HashMap map = new HashMap();
        for (ResponseCode responseCode : responseCodeArrValues) {
            map.put(Integer.valueOf(responseCode.value), responseCode);
        }
        intToEnumDict = Collections.synchronizedMap(map);
    }

    ResponseCode(int i) {
        this.value = i;
    }

    public static ResponseCode fromResponseCode(int i) {
        return intToEnumDict.getOrDefault(Integer.valueOf(i), UNKNOWN);
    }
}
