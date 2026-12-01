package androidx.p003savedstate;

import android.os.Bundle;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.v;
import androidx.p002lifecycle.x;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/savedstate/Recreator;", "Landroidx/lifecycle/v;", "a", "savedstate_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Recreator implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final d f3359a;

    public static final class a implements b.InterfaceC0029b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final LinkedHashSet f3360a;

        public a(@NotNull b bVar) {
            i.f(bVar, "registry");
            this.f3360a = new LinkedHashSet();
            bVar.c("androidx.savedstate.Restarter", this);
        }

        @Override // androidx.p003savedstate.b.InterfaceC0029b
        @NotNull
        public final Bundle saveState() {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.f3360a));
            return bundle;
        }
    }

    public Recreator(@NotNull d dVar) {
        this.f3359a = dVar;
    }

    @Override // androidx.p002lifecycle.v
    public final void r(@NotNull x xVar, @NotNull Lifecycle.Event event) {
        if (event != Lifecycle.Event.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        xVar.getLifecycle().c(this);
        d dVar = this.f3359a;
        Bundle bundleA = dVar.getSavedStateRegistry().a("androidx.savedstate.Restarter");
        if (bundleA == null) {
            return;
        }
        ArrayList<String> stringArrayList = bundleA.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        for (String str : stringArrayList) {
            try {
                Class<? extends U> clsAsSubclass = Class.forName(str, false, Recreator.class.getClassLoader()).asSubclass(b.a.class);
                i.e(clsAsSubclass, "{\n                Class.…class.java)\n            }");
                try {
                    Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(new Class[0]);
                    declaredConstructor.setAccessible(true);
                    try {
                        Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
                        i.e(objNewInstance, "{\n                constr…wInstance()\n            }");
                        ((b.a) objNewInstance).a(dVar);
                    } catch (Exception e10) {
                        throw new RuntimeException(android.taobao.windvane.embed.a.c("Failed to instantiate ", str), e10);
                    }
                } catch (NoSuchMethodException e11) {
                    throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e11);
                }
            } catch (ClassNotFoundException e12) {
                throw new RuntimeException(android.taobao.windvane.extra.uc.i.b("Class ", str, " wasn't found"), e12);
            }
        }
    }
}
