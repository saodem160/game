package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes3.dex */
public final class fs1 implements Executor {
    public static final fs1 a;
    public static final Handler b;
    public static final /* synthetic */ fs1[] c;

    static {
        fs1 fs1Var = new fs1("INSTANCE", 0);
        a = fs1Var;
        c = new fs1[]{fs1Var};
        b = new Handler(Looper.getMainLooper());
    }

    public static fs1 valueOf(String str) {
        return (fs1) Enum.valueOf(fs1.class, str);
    }

    public static fs1[] values() {
        return (fs1[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}
