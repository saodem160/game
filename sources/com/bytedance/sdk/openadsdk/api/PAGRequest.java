package com.bytedance.sdk.openadsdk.api;

import android.os.Bundle;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class PAGRequest {
    private Map<String, Object> LD;
    private String Lxb;
    private Bundle lk = null;

    public final void addNetworkExtrasBundle(Class<?> cls, Bundle bundle) {
        Bundle bundle2 = this.lk;
        if (bundle2 == null) {
            bundle2 = new Bundle();
            this.lk = bundle2;
        }
        bundle2.putBundle(cls.getName(), bundle);
    }

    public String getAdString() {
        return this.Lxb;
    }

    public Map<String, Object> getExtraInfo() {
        return this.LD;
    }

    public Bundle getNetworkExtrasBundle() {
        return this.lk;
    }

    public void setAdString(String str) {
        this.Lxb = str;
    }

    public void setExtraInfo(Map<String, Object> map) {
        this.LD = map;
    }
}
