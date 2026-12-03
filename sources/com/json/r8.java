package com.json;

import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public class r8 {
    private boolean a = true;
    private IronSourceError b = null;

    public void a(IronSourceError ironSourceError) {
        this.a = false;
        this.b = ironSourceError;
    }

    public boolean b() {
        return this.a;
    }

    public void c() {
        this.a = true;
        this.b = null;
    }

    public String toString() {
        boolean zB = b();
        boolean z = this.a;
        if (zB) {
            return "valid:" + z;
        }
        return "valid:" + z + ", IronSourceError:" + this.b;
    }

    public IronSourceError a() {
        return this.b;
    }
}
