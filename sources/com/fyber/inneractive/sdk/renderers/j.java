package com.fyber.inneractive.sdk.renderers;

import com.google.android.gms.nearby.messages.Strategy;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.vungle.ads.internal.protos.Sdk$SDKError;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public enum j {
    BANNER_WIDTH(Sdk$SDKError.b.WEBVIEW_ERROR_VALUE),
    BANNER_HEIGHT(50),
    BANNER_TABLET_HEIGHT(90),
    BANNER_TABLET_WIDTH(728),
    RECTANGLE_HEIGHT(IronSourceConstants.INTERSTITIAL_DAILY_CAPPED),
    RECTANGLE_WIDTH(Strategy.TTL_SECONDS_DEFAULT);

    final int value;

    j(int i) {
        this.value = i;
    }
}
