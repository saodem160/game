package defpackage;

import com.json.mediationsdk.utils.IronSourceConstants;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public enum c32 {
    ENCRYPTION_EXCEPTION(IronSourceConstants.RV_API_SHOW_CALLED),
    RAW_ONE_DT_ERROR(IronSourceConstants.RV_API_HAS_AVAILABILITY_TRUE),
    ONE_DT_PARSE_ERROR(IronSourceConstants.RV_API_HAS_AVAILABILITY_FALSE),
    ONE_DT_AUTHENTICATION_ERROR(1103),
    ONE_DT_BROADCAST_ERROR(IronSourceConstants.RV_CHECK_PLACEMENT_CAPPED),
    ONE_DT_REQUEST_ERROR(1105),
    ONE_DT_GENERAL_ERROR(1106);

    public final int a;

    c32(int i2) {
        this.a = i2;
    }
}
