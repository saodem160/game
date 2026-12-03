package com.xsolla.android.mobile;

import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r5 implements Supplier {
    public final /* synthetic */ int a;
    public final /* synthetic */ SharedPreferencesStore b;
    public final /* synthetic */ String c;

    public /* synthetic */ r5(SharedPreferencesStore sharedPreferencesStore, String str, int i) {
        this.a = i;
        this.b = sharedPreferencesStore;
        this.c = str;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i = this.a;
        String str = this.c;
        SharedPreferencesStore sharedPreferencesStore = this.b;
        switch (i) {
            case 0:
                return sharedPreferencesStore.lambda$getLong$0(str);
            default:
                return sharedPreferencesStore.lambda$getBoolean$1(str);
        }
    }
}
