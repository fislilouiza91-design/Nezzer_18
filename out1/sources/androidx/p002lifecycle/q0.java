package androidx.p002lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.RestrictTo;
import androidx.p003savedstate.b;
import androidx.p003savedstate.d;
import i2.c;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q0 extends z0.d implements z0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Application f2945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final z0.a f2946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Bundle f2947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Lifecycle f2948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final b f2949e;

    @SuppressLint({"LambdaLast"})
    public q0(@Nullable Application application, @NotNull d dVar, @Nullable Bundle bundle) {
        z0.a aVar;
        this.f2949e = dVar.getSavedStateRegistry();
        this.f2948d = dVar.getLifecycle();
        this.f2947c = bundle;
        this.f2945a = application;
        if (application != null) {
            if (z0.a.f2985c == null) {
                z0.a.f2985c = new z0.a(application);
            }
            aVar = z0.a.f2985c;
            i.c(aVar);
        } else {
            aVar = new z0.a(null);
        }
        this.f2946b = aVar;
    }

    @Override // androidx.lifecycle.z0.b
    @NotNull
    public final v0 a(@NotNull Class cls, @NotNull c cVar) {
        i.f(cls, "modelClass");
        b1 b1Var = b1.f2889a;
        LinkedHashMap linkedHashMap = cVar.f13861a;
        String str = (String) linkedHashMap.get(b1Var);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (linkedHashMap.get(SavedStateHandleSupport.f2864a) == null || linkedHashMap.get(SavedStateHandleSupport.f2865b) == null) {
            if (this.f2948d != null) {
                return d(cls, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) linkedHashMap.get(y0.f2971a);
        boolean zIsAssignableFrom = a.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? s0.a(cls, s0.f2957b) : s0.a(cls, s0.f2956a);
        if (constructorA == null) {
            return this.f2946b.a(cls, cVar);
        }
        return (!zIsAssignableFrom || application == null) ? s0.b(cls, constructorA, SavedStateHandleSupport.a(cVar)) : s0.b(cls, constructorA, application, SavedStateHandleSupport.a(cVar));
    }

    @Override // androidx.lifecycle.z0.b
    @NotNull
    public final <T extends v0> T b(@NotNull Class<T> cls) {
        i.f(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) d(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.z0.d
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void c(@NotNull v0 v0Var) {
        Lifecycle lifecycle = this.f2948d;
        if (lifecycle != null) {
            b bVar = this.f2949e;
            i.c(bVar);
            q.a(v0Var, bVar, lifecycle);
        }
    }

    @NotNull
    public final v0 d(@NotNull Class cls, @NotNull String str) {
        i.f(cls, "modelClass");
        Lifecycle lifecycle = this.f2948d;
        if (lifecycle == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = a.class.isAssignableFrom(cls);
        Application application = this.f2945a;
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? s0.a(cls, s0.f2957b) : s0.a(cls, s0.f2956a);
        if (constructorA == null) {
            if (application != null) {
                return this.f2946b.b(cls);
            }
            if (z0.c.f2987a == null) {
                z0.c.f2987a = new z0.c();
            }
            z0.c cVar = z0.c.f2987a;
            i.c(cVar);
            return cVar.b(cls);
        }
        b bVar = this.f2949e;
        i.c(bVar);
        Bundle bundleA = bVar.a(str);
        Class<? extends Object>[] clsArr = o0.f2932f;
        o0 o0VarA = o0.a.a(bundleA, this.f2947c);
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, o0VarA);
        savedStateHandleController.a(lifecycle, bVar);
        Lifecycle.State stateB = lifecycle.b();
        if (stateB == Lifecycle.State.INITIALIZED || stateB.isAtLeast(Lifecycle.State.STARTED)) {
            bVar.d();
        } else {
            lifecycle.a(new LegacySavedStateHandleController$tryToAddRecreator$1(lifecycle, bVar));
        }
        v0 v0VarB = (!zIsAssignableFrom || application == null) ? s0.b(cls, constructorA, o0VarA) : s0.b(cls, constructorA, application, o0VarA);
        v0VarB.setTagIfAbsent("androidx.lifecycle.savedstate.vm.tag", savedStateHandleController);
        return v0VarB;
    }
}
