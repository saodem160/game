package androidx.startup;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public interface Initializer<T> {
    Object create(Context context);

    List dependencies();
}
