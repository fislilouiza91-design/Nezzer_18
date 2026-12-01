package qw1;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.p;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.l1;
import org.jetbrains.annotations.NotNull;
import tv1.k;
import tv1.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a extends m {
    /* JADX WARN: Illegal instructions before constructor call */
    public a(@NotNull kotlin.reflect.jvm.internal.impl.name.f fVar) {
        i iVar = i.a;
        d dVar = i.b;
        Modality modality = Modality.OPEN;
        ClassKind classKind = ClassKind.CLASS;
        List list = EmptyList.INSTANCE;
        u0.a aVar = u0.a;
        super(dVar, fVar, modality, classKind, list, LockBasedStorageManager.e);
        k kVar = new k(this, null, rv1.g.a.a, true, CallableMemberDescriptor.Kind.DECLARATION, aVar);
        kVar.O0(list, p.d);
        f fVarB = i.b(ErrorScopeKind.SCOPE_FOR_ERROR_CLASS, kVar.getName().a, "");
        ErrorTypeKind errorTypeKind = ErrorTypeKind.ERROR_CLASS;
        kVar.g = new g(i.d(errorTypeKind, new String[0]), fVarB, errorTypeKind, list, false, new String[0]);
        D0(fVarB, o0.e(kVar), kVar);
    }

    @Override // tv1.a, tv1.d0
    @NotNull
    public final nw1.j Z(@NotNull l1 l1Var, @NotNull kotlin.reflect.jvm.internal.impl.types.checker.f kotlinTypeRefiner) {
        kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return i.b(ErrorScopeKind.SCOPE_FOR_ERROR_CLASS, getName().a, l1Var.toString());
    }

    @Override // tv1.a, kotlin.reflect.jvm.internal.impl.descriptors.w0
    public final kotlin.reflect.jvm.internal.impl.descriptors.j b(TypeSubstitutor substitutor) {
        kotlin.jvm.internal.i.f(substitutor, "substitutor");
        return this;
    }

    @Override // tv1.m
    @NotNull
    public final String toString() {
        String strB = getName().b();
        kotlin.jvm.internal.i.e(strB, "asString(...)");
        return strB;
    }

    @Override // tv1.a
    @NotNull
    /* JADX INFO: renamed from: z0 */
    public final kotlin.reflect.jvm.internal.impl.descriptors.d b(@NotNull TypeSubstitutor substitutor) {
        kotlin.jvm.internal.i.f(substitutor, "substitutor");
        return this;
    }
}
