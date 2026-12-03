package com.json.sdk.utils;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public class IronSourceQaProperties {
    private static IronSourceQaProperties a;
    private static Map<String, String> b = new HashMap();

    private IronSourceQaProperties() {
    }

    public static IronSourceQaProperties getInstance() {
        IronSourceQaProperties ironSourceQaProperties = a;
        if (ironSourceQaProperties != null) {
            return ironSourceQaProperties;
        }
        IronSourceQaProperties ironSourceQaProperties2 = new IronSourceQaProperties();
        a = ironSourceQaProperties2;
        return ironSourceQaProperties2;
    }

    public static boolean isInitialized() {
        return a != null;
    }

    public Map<String, String> getParameters() {
        return b;
    }

    public void setQaParameter(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        b.put(str, str2);
    }
}
