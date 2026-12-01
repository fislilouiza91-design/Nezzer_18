package androidx.p005savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.p004lifecycle.q;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"RestrictedApi"})
@SourceDebugExtension({"SMAP\nSavedStateRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateRegistry.kt\nandroidx/savedstate/SavedStateRegistry\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,272:1\n1#2:273\n*E\n"})
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public Bundle f3892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public Recreator.a f3894e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final g1.b<String, InterfaceC0038b> f3890a = new g1.b<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3895f = true;

    public interface a {
        void a(@NotNull d dVar);
    }

    /* JADX INFO: renamed from: androidx.savedstate.b$b, reason: collision with other inner class name */
    public interface InterfaceC0038b {
        @NotNull
        Bundle saveState();
    }

    @MainThread
    @Nullable
    public final Bundle a(@NotNull String str) {
        if (!this.f3893d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.f3892c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        Bundle bundle3 = this.f3892c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f3892c;
        if (bundle4 != null && !bundle4.isEmpty()) {
            return bundle2;
        }
        this.f3892c = null;
        return bundle2;
    }

    @Nullable
    public final InterfaceC0038b b() {
        String str;
        InterfaceC0038b interfaceC0038b;
        Iterator<Map.Entry<String, InterfaceC0038b>> it = this.f3890a.iterator();
        do {
            g1.b.e eVar = (g1.b.e) it;
            if (!eVar.hasNext()) {
                return null;
            }
            Map.Entry components = (Map.Entry) eVar.next();
            i.e(components, "components");
            str = (String) components.getKey();
            interfaceC0038b = (InterfaceC0038b) components.getValue();
        } while (!i.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return interfaceC0038b;
    }

    @MainThread
    public final void c(@NotNull String str, @NotNull InterfaceC0038b provider) {
        i.f(provider, "provider");
        if (this.f3890a.c(str, provider) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    @MainThread
    public final void d() {
        if (!this.f3895f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        Recreator.a aVar = this.f3894e;
        if (aVar == null) {
            aVar = new Recreator.a(this);
        }
        this.f3894e = aVar;
        try {
            q.a.class.getDeclaredConstructor(new Class[0]);
            Recreator.a aVar2 = this.f3894e;
            if (aVar2 != null) {
                aVar2.f3888a.add(q.a.class.getName());
            }
        } catch (NoSuchMethodException e12) {
            throw new IllegalArgumentException("Class " + q.a.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e12);
        }
    }
}
