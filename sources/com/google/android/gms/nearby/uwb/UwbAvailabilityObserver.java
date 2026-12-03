package com.google.android.gms.nearby.uwb;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public interface UwbAvailabilityObserver {

    /* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
    public @interface UwbStateChangeReason {
        public static final int REASON_COUNTRY_CODE_ERROR = 2;
        public static final int REASON_SYSTEM_POLICY = 1;
        public static final int REASON_UNKNOWN = 0;
    }

    void onUwbStateChanged(boolean z, @UwbStateChangeReason int i);
}
