package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes2.dex */
public interface zzak extends IInterface {
    void zzb(int i, String[] strArr) throws RemoteException;

    void zzc(int i, String[] strArr) throws RemoteException;

    void zzd(int i, PendingIntent pendingIntent) throws RemoteException;
}
