package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes2.dex */
public final class hz implements Executor {
    public static final hz a;
    public static final /* synthetic */ hz[] b;

    static {
        hz hzVar = new hz("INSTANCE", 0);
        a = hzVar;
        b = new hz[]{hzVar};
    }

    public static hz valueOf(String str) {
        return (hz) Enum.valueOf(hz.class, str);
    }

    public static hz[] values() {
        return (hz[]) b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
