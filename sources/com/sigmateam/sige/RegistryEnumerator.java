package com.sigmateam.sige;

import android.app.Activity;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public class RegistryEnumerator {
    public static void enumerateKeys(Activity activity) {
        Iterator<String> it = activity.getPreferences(0).getAll().keySet().iterator();
        while (it.hasNext()) {
            onKey(it.next());
        }
    }

    private static native void onKey(String str);
}
