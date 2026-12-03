package com.bytedance.sdk.openadsdk.ZU.lk;

import androidx.core.app.NotificationCompat;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.bytedance.sdk.openadsdk.utils.nJ;
import com.json.m5;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class Lxb {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.ZU.lk.Lxb$Lxb, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
    public interface InterfaceC0097Lxb {
        public static final String JXs;
        public static final String LD;
        public static final String Lxb;
        public static final String ZU;
        public static final String lc;
        public static final String lk;

        static {
            CharSequence[] charSequenceArr = {nJ.Sfi(), "load_start"};
            StringBuilder sb = new StringBuilder();
            sb.append(charSequenceArr[0]);
            sb.append((CharSequence) "_");
            sb.append(charSequenceArr[1]);
            Lxb = sb.toString();
            CharSequence[] charSequenceArr2 = {nJ.Sfi(), "load_finish"};
            StringBuilder sb2 = new StringBuilder();
            sb2.append(charSequenceArr2[0]);
            sb2.append((CharSequence) "_");
            sb2.append(charSequenceArr2[1]);
            LD = sb2.toString();
            CharSequence[] charSequenceArr3 = {nJ.Sfi(), AppLovinWebViewActivity.INTENT_EXTRA_KEY_LOAD_URL};
            StringBuilder sb3 = new StringBuilder();
            sb3.append(charSequenceArr3[0]);
            sb3.append((CharSequence) "_");
            sb3.append(charSequenceArr3[1]);
            lk = sb3.toString();
            CharSequence[] charSequenceArr4 = {nJ.Sfi(), nJ.DY()};
            StringBuilder sb4 = new StringBuilder();
            sb4.append(charSequenceArr4[0]);
            sb4.append((CharSequence) "_");
            sb4.append(charSequenceArr4[1]);
            ZU = sb4.toString();
            CharSequence[] charSequenceArr5 = {nJ.Sfi(), nJ.DY(), m5.v};
            StringBuilder sb5 = new StringBuilder();
            sb5.append(charSequenceArr5[0]);
            for (int i = 1; i < 3; i++) {
                sb5.append((CharSequence) "_");
                sb5.append(charSequenceArr5[i]);
            }
            JXs = sb5.toString();
            CharSequence[] charSequenceArr6 = {nJ.Sfi(), nJ.DY(), NotificationCompat.CATEGORY_PROGRESS};
            StringBuilder sb6 = new StringBuilder();
            sb6.append(charSequenceArr6[0]);
            for (int i2 = 1; i2 < 3; i2++) {
                sb6.append((CharSequence) "_");
                sb6.append(charSequenceArr6[i2]);
            }
            lc = sb6.toString();
        }
    }
}
