package com.bytedance.sdk.openadsdk.VVE.lk;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public class Lxb {
    private final SharedPreferences Lxb;

    public Lxb(Context context) {
        this.Lxb = context.getSharedPreferences("pag_monitor_record", 0);
    }

    public void Lxb(long j) {
        SharedPreferences.Editor editorEdit = this.Lxb.edit();
        editorEdit.putLong("last_upload_time", j);
        editorEdit.apply();
    }

    public long Lxb() {
        return this.Lxb.getLong("last_upload_time", 0L);
    }
}
