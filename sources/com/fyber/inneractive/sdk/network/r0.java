package com.fyber.inneractive.sdk.network;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public enum r0 {
    EVENT_TABLE("sdk_event_"),
    ERROR_TABLE("sdk_error_");

    private final String tableName;

    r0(String str) {
        this.tableName = str;
    }

    public final String a() {
        return this.tableName;
    }
}
