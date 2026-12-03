package com.google.android.gms.internal.ads;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class zzbuw implements zzbus {
    static final /* synthetic */ zzbuw zza = new zzbuw();

    private /* synthetic */ zzbuw() {
    }

    @Override // com.google.android.gms.internal.ads.zzbus
    public final /* synthetic */ Object zza(JSONObject jSONObject) {
        return new ByteArrayInputStream(jSONObject.toString().getBytes(StandardCharsets.UTF_8));
    }
}
