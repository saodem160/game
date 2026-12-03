package com.applovin.impl;

import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class q4 {
    private final String a;
    private final Class b;
    public static final q4 c = new q4("com.applovin.sdk.impl.isFirstRun", String.class);
    public static final q4 d = new q4("com.applovin.sdk.launched_before", Boolean.class);
    public static final q4 e = new q4("com.applovin.sdk.latest_installed_version", String.class);
    public static final q4 f = new q4("com.applovin.sdk.install_date", Long.class);
    public static final q4 g = new q4("com.applovin.sdk.user_id", String.class);
    public static final q4 h = new q4("com.applovin.sdk.compass_id", String.class);
    public static final q4 i = new q4("com.applovin.sdk.compass_random_token", String.class);
    public static final q4 j = new q4("com.applovin.sdk.applovin_random_token", String.class);
    public static final q4 k = new q4("com.applovin.sdk.device_test_group", String.class);
    public static final q4 l = new q4("com.applovin.sdk.compliance.has_user_consent", Boolean.class);
    public static final q4 m = new q4("com.applovin.sdk.compliance.is_age_restricted_user", Boolean.class);
    public static final q4 n = new q4("com.applovin.sdk.compliance.is_do_not_sell", Boolean.class);
    public static final q4 o = new q4("com.applovin.sdk.has_seen_but_not_accepted_privacy_policy", Boolean.class);
    public static final q4 p = new q4("IABTCF_CmpSdkID", Object.class);
    public static final q4 q = new q4("IABTCF_CmpSdkVersion", Object.class);
    public static final q4 r = new q4("IABTCF_gdprApplies", Object.class);
    public static final q4 s = new q4(AndroidTcfDataSource.TCF_TCSTRING_KEY, String.class);
    public static final q4 t = new q4("IABTCF_AddtlConsent", String.class);
    public static final q4 u = new q4("IABTCF_VendorConsents", String.class);
    public static final q4 v = new q4("IABTCF_VendorLegitimateInterests", String.class);
    public static final q4 w = new q4("IABTCF_PurposeConsents", String.class);
    public static final q4 x = new q4("IABTCF_PurposeLegitimateInterests", String.class);
    public static final q4 y = new q4("IABTCF_SpecialFeaturesOptIns", String.class);
    public static final q4 z = new q4("com.applovin.sdk.stats", String.class);
    public static final q4 A = new q4("com.applovin.sdk.task.stats", HashSet.class);
    public static final q4 B = new q4("com.applovin.sdk.network_response_code_mapping", String.class);
    public static final q4 C = new q4("com.applovin.sdk.impl.ad.persistence.queue", String.class);
    public static final q4 D = new q4("com.applovin.sdk.last_video_position", Integer.class);
    public static final q4 E = new q4("com.applovin.sdk.should_resume_video", Boolean.class);
    public static final q4 F = new q4("com.applovin.sdk.mediation.signal_providers", String.class);
    public static final q4 G = new q4("com.applovin.sdk.mediation.auto_init_adapters", String.class);
    public static final q4 H = new q4("com.applovin.sdk.persisted_data", String.class);
    public static final q4 I = new q4("com.applovin.sdk.mediation_provider", String.class);
    public static final q4 J = new q4("com.applovin.sdk.mediation.test_mode_enabled", Boolean.class);
    public static final q4 K = new q4("com.applovin.sdk.user_agent", String.class);
    public static final q4 L = new q4("com.applovin.sdk.last_os_version_user_agent_collected_for", String.class);
    public static final q4 M = new q4("com.applovin.sdk.last_fullscreen_ad_timestamp_ms", Long.class);
    public static final q4 N = new q4("com.applovin.sdk.last_fullscreen_ad_duration_ms", Long.class);
    public static final q4 O = new q4("com.applovin.sdk.app_killed_urls_from_last_ad", String.class);
    public static final q4 P = new q4("com.applovin.sdk.app_killed_last_ad_data", String.class);

    public q4(String str, Class cls) {
        this.a = str;
        this.b = cls;
    }

    public String a() {
        return this.a;
    }

    public Class b() {
        return this.b;
    }

    public String toString() {
        return "Key{name='" + this.a + "', type=" + this.b + '}';
    }
}
