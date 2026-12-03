package androidx.core.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;

/* JADX INFO: compiled from: r8-map-id-511f4df2e396d9202b25557cda858d637936d95744e6106f247e21efccdcb223 */
/* JADX INFO: loaded from: classes.dex */
public interface MenuProvider {
    boolean c(MenuItem menuItem);

    void d(Menu menu, MenuInflater menuInflater);

    default void a(Menu menu) {
    }

    default void b(Menu menu) {
    }
}
