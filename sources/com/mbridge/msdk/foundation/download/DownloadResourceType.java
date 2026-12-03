package com.mbridge.msdk.foundation.download;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public enum DownloadResourceType {
    DOWNLOAD_RESOURCE_TYPE_VIDEO(0),
    DOWNLOAD_RESOURCE_TYPE_ZIP(1),
    DOWNLOAD_RESOURCE_TYPE_IMAGE(2),
    DOWNLOAD_RESOURCE_TYPE_HTML(3),
    DOWNLOAD_RESOURCE_TYPE_OTHER(4),
    DOWNLOAD_RESOURCE_TYPE_APK(5);

    public int resourceType;

    DownloadResourceType(int i) {
        this.resourceType = i;
    }

    public static DownloadResourceType getDownloadResourceType(int i) {
        if (i == 0) {
            return DOWNLOAD_RESOURCE_TYPE_VIDEO;
        }
        if (i == 1) {
            return DOWNLOAD_RESOURCE_TYPE_ZIP;
        }
        if (i == 2) {
            return DOWNLOAD_RESOURCE_TYPE_IMAGE;
        }
        if (i == 3) {
            return DOWNLOAD_RESOURCE_TYPE_HTML;
        }
        if (i == 4) {
            return DOWNLOAD_RESOURCE_TYPE_OTHER;
        }
        if (i != 5) {
            return null;
        }
        return DOWNLOAD_RESOURCE_TYPE_APK;
    }
}
