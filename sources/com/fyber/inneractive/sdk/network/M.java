package com.fyber.inneractive.sdk.network;

import com.json.in;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public enum M {
    POST(in.b),
    PUT("PUT"),
    DELETE("DELETE"),
    GET(in.a);

    final String key;

    M(String str) {
        this.key = str;
    }
}
