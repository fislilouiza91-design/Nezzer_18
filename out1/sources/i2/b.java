package i2;

import androidx.p002lifecycle.v0;
import androidx.p002lifecycle.z0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nInitializerViewModelFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactory\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,115:1\n13579#2,2:116\n*S KotlinDebug\n*F\n+ 1 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactory\n*L\n105#1:116,2\n*E\n"})
public final class b implements z0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final d<?>[] f13863a;

    public b(@NotNull d<?>... dVarArr) {
        i.f(dVarArr, "initializers");
        this.f13863a = dVarArr;
    }

    @Override // androidx.lifecycle.z0.b
    @NotNull
    public final v0 a(@NotNull Class cls, @NotNull c cVar) {
        i.f(cls, "modelClass");
        v0 v0Var = null;
        for (d<?> dVar : this.f13863a) {
            if (dVar.f13864a.equals(cls)) {
                Object objInvoke = dVar.f13865b.invoke(cVar);
                v0Var = objInvoke instanceof v0 ? (v0) objInvoke : null;
            }
        }
        if (v0Var != null) {
            return v0Var;
        }
        throw new IllegalArgumentException("No initializer set for given class ".concat(cls.getName()));
    }

    @Override // androidx.lifecycle.z0.b
    public final v0 b(Class cls) {
        i.f(cls, "modelClass");
        throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
    }
}
