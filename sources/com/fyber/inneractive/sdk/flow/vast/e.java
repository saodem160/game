package com.fyber.inneractive.sdk.flow.vast;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public enum e {
    BITRATE_NOT_IN_RANGE(1),
    UNSUPPORTED_MIME_TYPE(2),
    UNSUPPORTED_DELIVERY(3),
    UNSECURED_VIDEO_URL(4),
    VERTICAL_VIDEO_EXPECTED(5),
    FILTERED_BY_APP_OR_UNIT(6),
    NO_CONTENT(7);

    int value;

    e(int i) {
        this.value = i;
    }
}
