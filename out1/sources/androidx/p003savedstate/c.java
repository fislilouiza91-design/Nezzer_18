package androidx.p003savedstate;

import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.v;
import androidx.p002lifecycle.x;
import g1.b;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final d f3368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f3369b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3370c;

    public c(d dVar) {
        this.f3368a = dVar;
    }

    @MainThread
    public final void a() {
        d dVar = this.f3368a;
        Lifecycle lifecycle = dVar.getLifecycle();
        if (lifecycle.b() != Lifecycle.State.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        lifecycle.a(new Recreator(dVar));
        final b bVar = this.f3369b;
        bVar.getClass();
        if (bVar.f3363b) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        lifecycle.a(new v() { // from class: androidx.savedstate.a
            @Override // androidx.p002lifecycle.v
            public final void r(x xVar, Lifecycle.Event event) {
                b bVar2 = bVar;
                i.f(bVar2, "this$0");
                if (event == Lifecycle.Event.ON_START) {
                    bVar2.f3367f = true;
                } else if (event == Lifecycle.Event.ON_STOP) {
                    bVar2.f3367f = false;
                }
            }
        });
        bVar.f3363b = true;
        this.f3370c = true;
    }

    @MainThread
    public final void b(@Nullable Bundle bundle) {
        if (!this.f3370c) {
            a();
        }
        Lifecycle lifecycle = this.f3368a.getLifecycle();
        if (lifecycle.b().isAtLeast(Lifecycle.State.STARTED)) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycle.b()).toString());
        }
        b bVar = this.f3369b;
        if (!bVar.f3363b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (bVar.f3365d) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        bVar.f3364c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        bVar.f3365d = true;
    }

    @MainThread
    public final void c(@NotNull Bundle bundle) {
        i.f(bundle, "outBundle");
        b bVar = this.f3369b;
        bVar.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = bVar.f3364c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        b<String, b.InterfaceC0029b>.d dVarB = bVar.f3362a.b();
        while (dVarB.hasNext()) {
            Map.Entry entry = (Map.Entry) dVarB.next();
            bundle2.putBundle((String) entry.getKey(), ((b.InterfaceC0029b) entry.getValue()).saveState());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }
}
