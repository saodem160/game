package com.cleveradssolutions.adapters.exchange.rendering.sdk.scripts;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements e {
    public static final b c = new b("PBMJSLibraries/omsdk.js", "https://cdn.jsdelivr.net/gh/prebid/prebid-mobile-android@master/scripts/js/omsdk_v1.js");
    public static final b d = new b("PBMJSLibraries/mraid.js", "https://cdn.jsdelivr.net/gh/prebid/prebid-mobile-android@master/scripts/js/mraid.js");
    public final Object a;
    public final Object b;

    public b(Context context) {
        this.a = PreferenceManager.getDefaultSharedPreferences(context);
        this.b = context.getFilesDir();
    }

    public boolean a(File file, String str) {
        return file.exists() && ((SharedPreferences) this.a).contains(str);
    }

    public File b(String str) {
        return new File((File) this.b, str);
    }

    public b(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
