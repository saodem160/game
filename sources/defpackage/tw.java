package defpackage;

import com.google.android.exoplayer2.LivePlaybackSpeedControl;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class tw implements LivePlaybackSpeedControl {
    public final long a;
    public final long b;
    public long c = C.TIME_UNSET;
    public long d = C.TIME_UNSET;
    public long f = C.TIME_UNSET;
    public long g = C.TIME_UNSET;
    public float j = 0.97f;
    public float i = 1.03f;
    public float k = 1.0f;
    public long l = C.TIME_UNSET;
    public long e = C.TIME_UNSET;
    public long h = C.TIME_UNSET;
    public long m = C.TIME_UNSET;
    public long n = C.TIME_UNSET;

    public tw(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final void a() {
        long j = this.c;
        if (j != C.TIME_UNSET) {
            long j2 = this.d;
            if (j2 != C.TIME_UNSET) {
                j = j2;
            }
            long j3 = this.f;
            if (j3 != C.TIME_UNSET && j < j3) {
                j = j3;
            }
            long j4 = this.g;
            if (j4 != C.TIME_UNSET && j > j4) {
                j = j4;
            }
        } else {
            j = -9223372036854775807L;
        }
        if (this.e == j) {
            return;
        }
        this.e = j;
        this.h = j;
        this.m = C.TIME_UNSET;
        this.n = C.TIME_UNSET;
        this.l = C.TIME_UNSET;
    }

    public final void b(long j) {
        this.d = j;
        a();
    }
}
