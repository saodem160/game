package com.bytedance.sdk.component.utils;

import android.text.TextUtils;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class eK {
    public static Class<?> Lxb(String str) {
        try {
            try {
                try {
                    return Class.forName(str, true, Lxb());
                } catch (ClassNotFoundException unused) {
                    return Class.forName(str, true, eK.class.getClassLoader());
                }
            } catch (ClassNotFoundException unused2) {
                return null;
            }
        } catch (ClassNotFoundException unused3) {
            return Class.forName(str);
        }
    }

    public static Method Lxb(String str, String str2, Class<?>... clsArr) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                Class<?> clsLxb = Lxb(str);
                if (clsLxb != null) {
                    return clsLxb.getMethod(str2, clsArr);
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static ClassLoader Lxb() {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        return contextClassLoader == null ? eK.class.getClassLoader() : contextClassLoader;
    }
}
