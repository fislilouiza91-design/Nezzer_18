package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.SavedStateHandleSupport;
import androidx.p002lifecycle.e1;
import androidx.p002lifecycle.f1;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class w0 implements androidx.p002lifecycle.o, androidx.p003savedstate.d, f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fragment f2712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e1 f2713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f2714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.lifecycle.z0.b f2715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.p002lifecycle.z f2716e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.p003savedstate.c f2717f = null;

    public w0(@NonNull Fragment fragment, @NonNull e1 e1Var, @NonNull o oVar) {
        this.f2712a = fragment;
        this.f2713b = e1Var;
        this.f2714c = oVar;
    }

    public final void a(@NonNull Lifecycle.Event event) {
        this.f2716e.f(event);
    }

    public final void b() {
        if (this.f2716e == null) {
            this.f2716e = new androidx.p002lifecycle.z(this);
            androidx.p003savedstate.c cVar = new androidx.p003savedstate.c(this);
            this.f2717f = cVar;
            cVar.a();
            this.f2714c.run();
        }
    }

    @Override // androidx.p002lifecycle.o
    @NonNull
    @CallSuper
    public final i2.a getDefaultViewModelCreationExtras() {
        Application application;
        Fragment fragment = this.f2712a;
        Context applicationContext = fragment.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        i2.c cVar = new i2.c();
        LinkedHashMap linkedHashMap = cVar.f13861a;
        if (application != null) {
            linkedHashMap.put(androidx.p002lifecycle.y0.f2971a, application);
        }
        linkedHashMap.put(SavedStateHandleSupport.f2864a, fragment);
        linkedHashMap.put(SavedStateHandleSupport.f2865b, this);
        if (fragment.getArguments() != null) {
            linkedHashMap.put(SavedStateHandleSupport.f2866c, fragment.getArguments());
        }
        return cVar;
    }

    @Override // androidx.p002lifecycle.o
    @NonNull
    public final androidx.lifecycle.z0.b getDefaultViewModelProviderFactory() {
        Application application;
        Fragment fragment = this.f2712a;
        androidx.lifecycle.z0.b defaultViewModelProviderFactory = fragment.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(fragment.mDefaultFactory)) {
            this.f2715d = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f2715d == null) {
            Context applicationContext = fragment.requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            this.f2715d = new androidx.p002lifecycle.q0(application, fragment, fragment.getArguments());
        }
        return this.f2715d;
    }

    @Override // androidx.p002lifecycle.x
    @NonNull
    public final Lifecycle getLifecycle() {
        b();
        return this.f2716e;
    }

    @Override // androidx.p003savedstate.d
    @NonNull
    public final androidx.p003savedstate.b getSavedStateRegistry() {
        b();
        return this.f2717f.f3369b;
    }

    @Override // androidx.p002lifecycle.f1
    @NonNull
    public final e1 getViewModelStore() {
        b();
        return this.f2713b;
    }
}
