package com.inmobi.media;

import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2726u0 {
    /* JADX WARN: Code duplicated, block: B:17:0x0039  */
    public static HashMap a(String str, String str2, boolean z, JSONObject jSONObject, byte b) {
        String str3;
        str.getClass();
        str2.getClass();
        HashMap map = new HashMap();
        int iHashCode = str.hashCode();
        if (iHashCode == 93166550) {
            str3 = "audio";
            if (!str.equals("audio")) {
                str3 = "unknown";
            }
        } else if (iHashCode == 112202875) {
            str3 = "video";
            if (!str.equals("video")) {
                str3 = "unknown";
            }
        } else if (iHashCode != 1425678798) {
            str3 = "unknown";
        } else {
            str3 = "nonvideo";
            if (!str.equals("nonvideo")) {
                str3 = "unknown";
            }
        }
        map.put("creativeType", str3);
        map.put("customReferenceData", str2);
        map.put("impressionType", Byte.valueOf(b));
        HashMap map2 = new HashMap();
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObject.optString(next);
                next.getClass();
                strOptString.getClass();
                map2.put(next, strOptString);
            }
        }
        map.put("macros", map2);
        map.put("isolateVerificationScripts", Boolean.valueOf(z));
        return map;
    }
}
