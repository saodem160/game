package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public final class iz implements Executor {
    public static final iz a;
    public static final /* synthetic */ iz[] b;

    static {
        iz izVar = new iz("INSTANCE", 0);
        a = izVar;
        b = new iz[]{izVar};
    }

    public static iz valueOf(String str) {
        return (iz) Enum.valueOf(iz.class, str);
    }

    public static iz[] values() {
        return (iz[]) b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
