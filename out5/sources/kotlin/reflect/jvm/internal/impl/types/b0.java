package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nTypeSubstitution.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeSubstitution.kt\norg/jetbrains/kotlin/types/IndexedParametersSubstitution\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,207:1\n37#2:208\n36#2,3:209\n*S KotlinDebug\n*F\n+ 1 TypeSubstitution.kt\norg/jetbrains/kotlin/types/IndexedParametersSubstitution\n*L\n127#1:208\n127#1:209,3\n*E\n"})
public final class b0 extends l1 {

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.z0[] b;

    @NotNull
    public final i1[] c;
    public final boolean d;

    public b0() {
        throw null;
    }

    public b0(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.z0[] parameters, @NotNull i1[] arguments, boolean z) {
        kotlin.jvm.internal.i.f(parameters, "parameters");
        kotlin.jvm.internal.i.f(arguments, "arguments");
        this.b = parameters;
        this.c = arguments;
        this.d = z;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.l1
    public final boolean b() {
        return this.d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.l1
    @Nullable
    public final i1 d(@NotNull e0 e0Var) {
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = e0Var.F0().b();
        kotlin.reflect.jvm.internal.impl.descriptors.z0 z0Var = fVarB instanceof kotlin.reflect.jvm.internal.impl.descriptors.z0 ? (kotlin.reflect.jvm.internal.impl.descriptors.z0) fVarB : null;
        if (z0Var != null) {
            int index = z0Var.getIndex();
            kotlin.reflect.jvm.internal.impl.descriptors.z0[] z0VarArr = this.b;
            if (index < z0VarArr.length && kotlin.jvm.internal.i.a(z0VarArr[index].g(), z0Var.g())) {
                return this.c[index];
            }
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.l1
    public final boolean e() {
        return this.c.length == 0;
    }
}
