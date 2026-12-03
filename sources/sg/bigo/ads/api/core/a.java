package sg.bigo.ads.api.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements Application.ActivityLifecycleCallbacks {
    private WeakReference<Activity> a;
    private final List<WeakReference<InterfaceC0400a>> b;

    /* JADX INFO: renamed from: sg.bigo.ads.api.core.a$a, reason: collision with other inner class name */
    public interface InterfaceC0400a {
        void a();

        void b();
    }

    public static class b {
        private static final a a = new a(0);
    }

    private a() {
        this.b = new ArrayList();
    }

    public static a a() {
        return b.a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Iterator<WeakReference<InterfaceC0400a>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().get();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Iterator<WeakReference<InterfaceC0400a>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().get();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Iterator<WeakReference<InterfaceC0400a>> it = this.b.iterator();
        while (it.hasNext()) {
            InterfaceC0400a interfaceC0400a = it.next().get();
            if (interfaceC0400a != null) {
                interfaceC0400a.b();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        this.a = new WeakReference<>(activity);
        Iterator<WeakReference<InterfaceC0400a>> it = this.b.iterator();
        while (it.hasNext()) {
            InterfaceC0400a interfaceC0400a = it.next().get();
            if (interfaceC0400a != null) {
                interfaceC0400a.a();
            }
        }
    }

    public /* synthetic */ a(byte b2) {
        this();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
