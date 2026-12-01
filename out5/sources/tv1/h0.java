package tv1;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.InvalidModuleException;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nModuleDescriptorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleDescriptorImpl.kt\norg/jetbrains/kotlin/descriptors/impl/ModuleDescriptorImpl\n+ 2 coreLib.kt\norg/jetbrains/kotlin/utils/CoreLibKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n19#2:181\n19#2:185\n19#2:186\n19#2:188\n774#3:182\n865#3,2:183\n1869#3,2:189\n1563#3:191\n1634#3,3:192\n1#4:187\n*S KotlinDebug\n*F\n+ 1 ModuleDescriptorImpl.kt\norg/jetbrains/kotlin/descriptors/impl/ModuleDescriptorImpl\n*L\n72#1:181\n75#1:185\n78#1:186\n91#1:188\n72#1:182\n72#1:183,2\n95#1:189,2\n101#1:191\n101#1:192,3\n*E\n"})
public final class h0 extends o implements kotlin.reflect.jvm.internal.impl.descriptors.z {

    @NotNull
    public final LockBasedStorageManager c;

    @NotNull
    public final qv1.l d;

    @NotNull
    public final Map<kotlin.reflect.jvm.internal.impl.descriptors.y<?>, Object> e;

    @NotNull
    public final k0 f;

    @Nullable
    public e0 g;

    @Nullable
    public kotlin.reflect.jvm.internal.impl.descriptors.e0 h;
    public final boolean i;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.g<kotlin.reflect.jvm.internal.impl.name.c, kotlin.reflect.jvm.internal.impl.descriptors.j0> j;

    @NotNull
    public final kotlin.e k;

    @JvmOverloads
    public h0() {
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(kotlin.reflect.jvm.internal.impl.name.f moduleName, LockBasedStorageManager lockBasedStorageManager, qv1.l lVar, int i) {
        super(rv1.g.a.a, moduleName);
        Map<kotlin.reflect.jvm.internal.impl.descriptors.y<?>, Object> mapE = kotlin.collections.i0.e();
        kotlin.jvm.internal.i.f(moduleName, "moduleName");
        this.c = lockBasedStorageManager;
        this.d = lVar;
        if (!moduleName.b) {
            throw new IllegalArgumentException("Module name must be special: " + moduleName);
        }
        this.e = mapE;
        k0.a.getClass();
        k0 k0Var = (k0) A0(k0.a.b);
        this.f = k0Var == null ? k0.b.b : k0Var;
        this.i = true;
        this.j = lockBasedStorageManager.e(new f0(this));
        this.k = kotlin.f.b(new g0(this));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.z
    @Nullable
    public final <T> T A0(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.y<T> capability) {
        kotlin.jvm.internal.i.f(capability, "capability");
        T t = (T) this.e.get(capability);
        if (t == null) {
            return null;
        }
        return t;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.z
    public final boolean F(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.z targetModule) {
        kotlin.jvm.internal.i.f(targetModule, "targetModule");
        if (equals(targetModule)) {
            return true;
        }
        e0 e0Var = this.g;
        kotlin.jvm.internal.i.c(e0Var);
        return kotlin.collections.y.A(e0Var.b, targetModule) || s0().contains(targetModule) || targetModule.s0().contains(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.z
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.j0 c0(@NotNull kotlin.reflect.jvm.internal.impl.name.c fqName) {
        kotlin.jvm.internal.i.f(fqName, "fqName");
        w0();
        return (kotlin.reflect.jvm.internal.impl.descriptors.j0) ((LockBasedStorageManager.k) this.j).invoke(fqName);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.i d() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.z
    @NotNull
    public final qv1.l j() {
        return this.d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.z
    @NotNull
    public final Collection<kotlin.reflect.jvm.internal.impl.name.c> m(@NotNull kotlin.reflect.jvm.internal.impl.name.c fqName, @NotNull kv1.l<? super kotlin.reflect.jvm.internal.impl.name.f, Boolean> lVar) {
        kotlin.jvm.internal.i.f(fqName, "fqName");
        w0();
        w0();
        return ((n) this.k.getValue()).m(fqName, lVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.z
    @NotNull
    public final List<kotlin.reflect.jvm.internal.impl.descriptors.z> s0() {
        e0 e0Var = this.g;
        if (e0Var != null) {
            return e0Var.c;
        }
        StringBuilder sb = new StringBuilder("Dependencies of module ");
        String str = getName().a;
        kotlin.jvm.internal.i.e(str, "toString(...)");
        sb.append(str);
        sb.append(" were not set");
        throw new AssertionError(sb.toString());
    }

    @Override // tv1.o
    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(o.a0(this));
        if (!this.i) {
            sb.append(" !isValid");
        }
        sb.append(" packageFragmentProvider: ");
        kotlin.reflect.jvm.internal.impl.descriptors.e0 e0Var = this.h;
        sb.append(e0Var != null ? e0Var.getClass().getSimpleName() : null);
        return sb.toString();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    @Nullable
    public final <R, D> R v(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.k<R, D> kVar, D d) {
        return (R) kVar.h(d, this);
    }

    public final void w0() {
        if (this.i) {
            return;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.w wVar = (kotlin.reflect.jvm.internal.impl.descriptors.w) A0(kotlin.reflect.jvm.internal.impl.descriptors.v.a);
        if (wVar != null) {
            wVar.a();
        } else {
            throw new InvalidModuleException("Accessing invalid module descriptor " + this);
        }
    }
}
