package defpackage;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.view.MenuItem;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lr {
    public static Notification.Builder a(Context context, String str) {
        return new Notification.Builder(context, str);
    }

    public static Icon b(Bitmap bitmap) {
        return Icon.createWithAdaptiveBitmap(bitmap);
    }

    public static int c(Notification notification) {
        return notification.getBadgeIconType();
    }

    public static String d(Notification notification) {
        return notification.getChannelId();
    }

    public static int e(Notification notification) {
        return notification.getGroupAlertBehavior();
    }

    public static float f(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHorizontalScrollFactor();
    }

    public static float g(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledVerticalScrollFactor();
    }

    public static CharSequence h(Notification notification) {
        return notification.getSettingsText();
    }

    public static String i(Notification notification) {
        return notification.getShortcutId();
    }

    public static long j(Notification notification) {
        return notification.getTimeoutAfter();
    }

    public static Intent k(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str) {
        return context.registerReceiver(broadcastReceiver, intentFilter, str, null, 0);
    }

    public static Intent l(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str) {
        return context.registerReceiver(broadcastReceiver, intentFilter, str, null, 2);
    }

    public static void m(RemoteInput.Builder builder, String str) {
        builder.setAllowDataType(str, true);
    }

    public static void n(MenuItem menuItem, char c, int i) {
        menuItem.setAlphabeticShortcut(c, i);
    }

    public static void o(Notification.Builder builder) {
        builder.setBadgeIconType(0);
    }

    public static void p(MenuItem menuItem, CharSequence charSequence) {
        menuItem.setContentDescription(charSequence);
    }

    public static void q(Notification.Builder builder) {
        builder.setGroupAlertBehavior(0);
    }

    public static void r(MenuItem menuItem, ColorStateList colorStateList) {
        menuItem.setIconTintList(colorStateList);
    }

    public static void s(MenuItem menuItem, PorterDuff.Mode mode) {
        menuItem.setIconTintMode(mode);
    }

    public static void t(MenuItem menuItem, char c, int i) {
        menuItem.setNumericShortcut(c, i);
    }

    public static void u(Notification.Builder builder) {
        builder.setSettingsText(null);
    }

    public static void v(Notification.Builder builder) {
        builder.setShortcutId(null);
    }

    public static void w(Notification.Builder builder) {
        builder.setTimeoutAfter(0L);
    }

    public static void x(MenuItem menuItem, CharSequence charSequence) {
        menuItem.setTooltipText(charSequence);
    }

    public static void y(Context context, Intent intent) {
        context.startForegroundService(intent);
    }
}
