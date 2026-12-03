package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class gz implements Executor {
    public static final gz a;
    public static final /* synthetic */ gz[] b;

    static {
        gz gzVar = new gz("INSTANCE", 0);
        a = gzVar;
        b = new gz[]{gzVar};
    }

    public static gz valueOf(String str) {
        return (gz) Enum.valueOf(gz.class, str);
    }

    public static gz[] values() {
        return (gz[]) b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
