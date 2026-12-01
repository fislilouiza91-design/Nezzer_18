package androidx.p002lifecycle;

import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.p003savedstate.d;
import i2.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@JvmName(name = "SavedStateHandleSupport")
@SourceDebugExtension({"SMAP\nSavedStateHandleSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateHandleSupport.kt\nandroidx/lifecycle/SavedStateHandleSupport\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,221:1\n1#2:222\n31#3:223\n63#3,2:224\n*S KotlinDebug\n*F\n+ 1 SavedStateHandleSupport.kt\nandroidx/lifecycle/SavedStateHandleSupport\n*L\n109#1:223\n110#1:224,2\n*E\n"})
public final class SavedStateHandleSupport {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @JvmField
    @NotNull
    public static final b f2864a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @JvmField
    @NotNull
    public static final c f2865b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JvmField
    @NotNull
    public static final a f2866c = new a();

    public static final class a {
    }

    public static final class b {
    }

    public static final class c {
    }

    @MainThread
    @NotNull
    public static final o0 a(@NotNull i2.c cVar) {
        b bVar = f2864a;
        LinkedHashMap linkedHashMap = cVar.f13861a;
        d dVar = (d) linkedHashMap.get(bVar);
        if (dVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        f1 f1Var = (f1) linkedHashMap.get(f2865b);
        if (f1Var == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) linkedHashMap.get(f2866c);
        String str = (String) linkedHashMap.get(b1.f2889a);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        androidx.p003savedstate.b.InterfaceC0029b interfaceC0029bB = dVar.getSavedStateRegistry().b();
        SavedStateHandlesProvider savedStateHandlesProvider = interfaceC0029bB instanceof SavedStateHandlesProvider ? (SavedStateHandlesProvider) interfaceC0029bB : null;
        if (savedStateHandlesProvider == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        LinkedHashMap linkedHashMap2 = c(f1Var).f2944a;
        o0 o0Var = (o0) linkedHashMap2.get(str);
        if (o0Var != null) {
            return o0Var;
        }
        Class<? extends Object>[] clsArr = o0.f2932f;
        if (!savedStateHandlesProvider.f2868b) {
            savedStateHandlesProvider.f2869c = savedStateHandlesProvider.f2867a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
            savedStateHandlesProvider.f2868b = true;
        }
        Bundle bundle2 = savedStateHandlesProvider.f2869c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = savedStateHandlesProvider.f2869c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = savedStateHandlesProvider.f2869c;
        if (bundle5 != null && bundle5.isEmpty()) {
            savedStateHandlesProvider.f2869c = null;
        }
        o0 o0VarA = o0.a.a(bundle3, bundle);
        linkedHashMap2.put(str, o0VarA);
        return o0VarA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @MainThread
    public static final <T extends d & f1> void b(@NotNull T t7) {
        Lifecycle.State stateB = t7.getLifecycle().b();
        if (stateB != Lifecycle.State.INITIALIZED && stateB != Lifecycle.State.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (t7.getSavedStateRegistry().b() == null) {
            SavedStateHandlesProvider savedStateHandlesProvider = new SavedStateHandlesProvider(t7.getSavedStateRegistry(), t7);
            t7.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider", savedStateHandlesProvider);
            t7.getLifecycle().a(new SavedStateHandleAttacher(savedStateHandlesProvider));
        }
    }

    @NotNull
    public static final p0 c(@NotNull f1 f1Var) {
        i.f(f1Var, "<this>");
        ArrayList arrayList = new ArrayList();
        SavedStateHandleSupport$savedStateHandlesVM$1$1 savedStateHandleSupport$savedStateHandlesVM$1$1 = new l<i2.a, p0>() { // from class: androidx.lifecycle.SavedStateHandleSupport$savedStateHandlesVM$1$1
            @NotNull
            public final p0 invoke(@NotNull a aVar) {
                i.f(aVar, "$this$initializer");
                return new p0();
            }
        };
        kotlin.reflect.d orCreateKotlinClass = kotlin.jvm.internal.l.a.getOrCreateKotlinClass(p0.class);
        i.f(orCreateKotlinClass, "clazz");
        i.f(savedStateHandleSupport$savedStateHandlesVM$1$1, "initializer");
        arrayList.add(new i2.d(jv1.a.b(orCreateKotlinClass), savedStateHandleSupport$savedStateHandlesVM$1$1));
        i2.d[] dVarArr = (i2.d[]) arrayList.toArray(new i2.d[0]);
        return (p0) new z0(f1Var, new i2.b((i2.d[]) Arrays.copyOf(dVarArr, dVarArr.length))).b(p0.class, "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
