package com.unity3d.services.banners.properties;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public class BannerRefreshInfo {
    private static BannerRefreshInfo instance;
    private HashMap<String, Integer> _refreshRateMap = new HashMap<>();

    public static BannerRefreshInfo getInstance() {
        BannerRefreshInfo bannerRefreshInfo = instance;
        if (bannerRefreshInfo != null) {
            return bannerRefreshInfo;
        }
        BannerRefreshInfo bannerRefreshInfo2 = new BannerRefreshInfo();
        instance = bannerRefreshInfo2;
        return bannerRefreshInfo2;
    }

    public synchronized Integer getRefreshRate(String str) {
        return this._refreshRateMap.get(str);
    }

    public synchronized void setRefreshRate(String str, Integer num) {
        this._refreshRateMap.put(str, num);
    }
}
