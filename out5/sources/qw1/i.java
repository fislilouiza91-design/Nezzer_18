package qw1;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.o0;
import kotlin.jvm.JvmStatic;
import kotlin.reflect.jvm.internal.impl.descriptors.n0;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorEntity;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i {

    @NotNull
    public static final i a = new i();

    @NotNull
    public static final d b = d.a;

    @NotNull
    public static final a c = new a(kotlin.reflect.jvm.internal.impl.name.f.k(String.format(ErrorEntity.ERROR_CLASS.getDebugText(), Arrays.copyOf(new Object[]{"unknown class"}, 1))));

    @NotNull
    public static final g d = c(ErrorTypeKind.CYCLIC_SUPERTYPES, new String[0]);

    @NotNull
    public static final g e = c(ErrorTypeKind.ERROR_PROPERTY_TYPE, new String[0]);

    @NotNull
    public static final Set<n0> f = o0.e(new e());

    @JvmStatic
    @NotNull
    public static final f a(@NotNull ErrorScopeKind kind, boolean z, @NotNull String... formatParams) {
        kotlin.jvm.internal.i.f(kind, "kind");
        kotlin.jvm.internal.i.f(formatParams, "formatParams");
        if (!z) {
            return new f(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
        }
        String[] formatParams2 = (String[]) Arrays.copyOf(formatParams, formatParams.length);
        kotlin.jvm.internal.i.f(formatParams2, "formatParams");
        return new j(kind, (String[]) Arrays.copyOf(formatParams2, formatParams2.length));
    }

    @JvmStatic
    @NotNull
    public static final f b(@NotNull ErrorScopeKind kind, @NotNull String... strArr) {
        kotlin.jvm.internal.i.f(kind, "kind");
        return a(kind, false, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @JvmStatic
    @NotNull
    public static final g c(@NotNull ErrorTypeKind kind, @NotNull String... strArr) {
        kotlin.jvm.internal.i.f(kind, "kind");
        EmptyList arguments = EmptyList.INSTANCE;
        String[] formatParams = (String[]) Arrays.copyOf(strArr, strArr.length);
        kotlin.jvm.internal.i.f(arguments, "arguments");
        kotlin.jvm.internal.i.f(formatParams, "formatParams");
        return e(kind, arguments, d(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length)), (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    @NotNull
    public static h d(@NotNull ErrorTypeKind kind, @NotNull String... formatParams) {
        kotlin.jvm.internal.i.f(kind, "kind");
        kotlin.jvm.internal.i.f(formatParams, "formatParams");
        return new h(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    @NotNull
    public static g e(@NotNull ErrorTypeKind kind, @NotNull List arguments, @NotNull e1 e1Var, @NotNull String... formatParams) {
        kotlin.jvm.internal.i.f(kind, "kind");
        kotlin.jvm.internal.i.f(arguments, "arguments");
        kotlin.jvm.internal.i.f(formatParams, "formatParams");
        return new g(e1Var, b(ErrorScopeKind.ERROR_TYPE_SCOPE, e1Var.toString()), kind, arguments, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    @JvmStatic
    public static final boolean f(@Nullable kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        if (iVar != null) {
            return (iVar instanceof a) || (iVar.d() instanceof a) || iVar == b;
        }
        return false;
    }
}
