package defpackage;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l90 extends Activity {
    public static Boolean a;

    public static void a(Context context, Intent intent) {
        Intent intent2 = new Intent(context, (Class<?>) l90.class);
        Boolean boolValueOf = a;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(intent2.resolveActivityInfo(context.getPackageManager(), 0) != null);
            a = boolValueOf;
        }
        if (Boolean.FALSE.equals(boolValueOf)) {
            return;
        }
        intent2.setFlags(268435456);
        intent.putExtra("androidx.browser.customtabs.extra.FOCUS_INTENT", PendingIntent.getActivity(context, 0, intent2, 67108864));
    }
}
