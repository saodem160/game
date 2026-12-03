package com.bytedance.sdk.component.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class tD {
    private static boolean JXs = false;
    private static String LD = null;

    @SuppressLint({"StaticFieldLeak"})
    private static Context Lxb = null;
    private static String ZU = null;
    private static boolean lc = false;
    private static Resources lk;

    public static int JXs(Context context, String str) {
        return Lxb(context, str, "id");
    }

    private static AssetManager LD(AssetManager assetManager, String str) {
        try {
            AssetManager assetManager2 = assetManager.getClass().getName().equals("android.content.res.BaiduAssetManager") ? (AssetManager) Class.forName("android.content.res.BaiduAssetManager").getConstructor(null).newInstance(null) : (AssetManager) AssetManager.class.newInstance();
            Lxb(assetManager2, str);
            assetManager = assetManager2;
        } catch (Exception unused) {
            Lxb(assetManager, str);
        }
        try {
            CSn.Lxb(assetManager, "ensureStringBlocks", new Object[0]);
        } catch (Exception unused2) {
        }
        return assetManager;
    }

    public static boolean Lxb(AssetManager assetManager, String str) {
        Method methodLxb = CSn.Lxb((Class<?>) AssetManager.class, "addAssetPath", (Class<?>[]) new Class[]{String.class});
        if (methodLxb == null) {
            methodLxb = CSn.Lxb((Class<?>) AssetManager.class, "addAssetPath", (Class<?>[]) new Class[]{String.class});
        }
        if (methodLxb == null) {
            return false;
        }
        int i = 3;
        while (true) {
            int i2 = i - 1;
            if (i < 0) {
                return false;
            }
            try {
                if (((Integer) methodLxb.invoke(assetManager, str)).intValue() != 0) {
                    return true;
                }
                i = i2;
            } catch (Exception unused) {
            }
        }
    }

    public static int OY(Context context, String str) {
        return Lxb(context, str, "color");
    }

    public static int QAg(Context context, String str) {
        return Lxb(context, str, "anim");
    }

    private static String ZU(Context context) {
        String str = ZU;
        if (str != null) {
            return str;
        }
        String packageName = context.getPackageName();
        ZU = packageName;
        return packageName;
    }

    public static int ebl(Context context, String str) {
        return LD(context).getColor(OY(context, str));
    }

    public static int lc(Context context, String str) {
        return Lxb(context, str, TtmlNode.TAG_STYLE);
    }

    public static synchronized void lk(Context context) {
        try {
            if (TextUtils.isEmpty(LD)) {
                return;
            }
            Resources resources = context.getResources();
            lk = new Resources(LD(resources.getAssets(), LD + "/apk/base-1.apk"), resources.getDisplayMetrics(), resources.getConfiguration());
            ZU = context.getPackageName();
            JXs = true;
        } catch (Throwable th) {
            Log.e("ResourceHelp", "makePluginResources failed", th);
        }
    }

    public static int ZU(Context context, String str) {
        try {
            return Lxb(context, str, "drawable");
        } catch (Exception unused) {
            return 0;
        }
    }

    public static void Lxb(String str) {
        ZU = str;
    }

    private static int Lxb(Context context, String str, String str2) {
        int identifier = LD(context).getIdentifier(str, str2, ZU(context));
        if (identifier != 0) {
            return identifier;
        }
        if (!JXs) {
            lk(context);
            return LD(context).getIdentifier(str, str2, ZU(context));
        }
        return context.getResources().getIdentifier(str, str2, ZU(context));
    }

    public static Resources LD(Context context) {
        Resources resources = lk;
        if (resources == null) {
            resources = null;
        }
        Context context2 = Lxb;
        if (context2 != null) {
            resources = context2.getResources();
        }
        return resources == null ? context.getResources() : resources;
    }

    public static String Lxb(Context context, String str) {
        return LD(context).getString(LD(context, str));
    }

    public static int LD(Context context, String str) {
        return Lxb(context, str, "string");
    }

    public static void Lxb(Context context) {
        Lxb = context;
    }

    public static Drawable lk(Context context, String str) {
        try {
            return LD(context).getDrawable(ZU(context, str));
        } catch (Exception unused) {
            return null;
        }
    }
}
