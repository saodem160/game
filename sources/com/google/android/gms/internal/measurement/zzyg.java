package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzyg extends Exception {
    public zzyg(Throwable th, zzyv zzyvVar, StackTraceElement[] stackTraceElementArr) {
        super(zzyvVar.toString(), th);
        setStackTrace(stackTraceElementArr);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        return this;
    }
}
