package com.sigmateam.sige;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public class StringsHelper {
    public static String button_close;
    public static String button_continue;
    public static CharSequence wifi_disabled;
    public static String wifi_settings;

    public static void LoadStrings(Activity activity) {
        wifi_settings = activity.getResources().getString(R.string.sg_wifi_settings);
        button_continue = activity.getResources().getString(R.string.sg_button_continue);
        button_close = activity.getResources().getString(R.string.sg_button_close);
        wifi_disabled = activity.getResources().getText(R.string.sg_wifi_disabled);
    }
}
