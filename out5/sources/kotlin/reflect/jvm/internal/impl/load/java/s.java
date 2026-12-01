package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.HashMap;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class s {

    @NotNull
    public static final a a;

    @NotNull
    public static final b b;

    @NotNull
    public static final c c;

    @NotNull
    public static final HashMap d;

    public static class a extends kotlin.reflect.jvm.internal.impl.descriptors.n {
        @Override // kotlin.reflect.jvm.internal.impl.descriptors.q
        public final boolean c(@Nullable kotlin.reflect.jvm.internal.impl.descriptors.p.b bVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.m mVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
            if (iVar != null) {
                return s.c(mVar, iVar);
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$1", "isVisible"));
        }
    }

    public static class b extends kotlin.reflect.jvm.internal.impl.descriptors.n {
        @Override // kotlin.reflect.jvm.internal.impl.descriptors.q
        public final boolean c(@Nullable kotlin.reflect.jvm.internal.impl.descriptors.p.b bVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.m mVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
            if (iVar != null) {
                return s.b(bVar, mVar, iVar);
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$2", "isVisible"));
        }
    }

    public static class c extends kotlin.reflect.jvm.internal.impl.descriptors.n {
        @Override // kotlin.reflect.jvm.internal.impl.descriptors.q
        public final boolean c(@Nullable kotlin.reflect.jvm.internal.impl.descriptors.p.b bVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.m mVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
            if (iVar != null) {
                return s.b(bVar, mVar, iVar);
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$3", "isVisible"));
        }
    }

    static {
        a aVar = new a(uv1.a.c);
        a = aVar;
        b bVar = new b(uv1.c.c);
        b = bVar;
        c cVar = new c(uv1.b.c);
        c = cVar;
        HashMap map = new HashMap();
        d = map;
        map.put(aVar.a, aVar);
        map.put(bVar.a, bVar);
        map.put(cVar.a, cVar);
    }

    public static /* synthetic */ void a(int i) {
        String str = (i == 5 || i == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 5 || i == 6) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "from";
                break;
            case 2:
                objArr[0] = "first";
                break;
            case 3:
                objArr[0] = "second";
                break;
            case 4:
                objArr[0] = "visibility";
                break;
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            default:
                objArr[0] = "what";
                break;
        }
        if (i == 5 || i == 6) {
            objArr[1] = "toDescriptorVisibility";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
        }
        if (i == 2 || i == 3) {
            objArr[2] = "areInSamePackage";
        } else if (i == 4) {
            objArr[2] = "toDescriptorVisibility";
        } else if (i != 5 && i != 6) {
            objArr[2] = "isVisibleForProtectedAndPackage";
        }
        String str2 = String.format(str, objArr);
        if (i != 5 && i != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static boolean b(kotlin.reflect.jvm.internal.impl.descriptors.p.b bVar, kotlin.reflect.jvm.internal.impl.descriptors.m mVar, kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        if (iVar == null) {
            a(1);
            throw null;
        }
        int i = iw1.h.a;
        if (c(mVar instanceof CallableMemberDescriptor ? iw1.h.t((CallableMemberDescriptor) mVar) : mVar, iVar)) {
            return true;
        }
        return kotlin.reflect.jvm.internal.impl.descriptors.p.c.c(bVar, mVar, iVar);
    }

    public static boolean c(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.m mVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        if (mVar == null) {
            a(2);
            throw null;
        }
        if (iVar == null) {
            a(3);
            throw null;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.d0 d0Var = (kotlin.reflect.jvm.internal.impl.descriptors.d0) iw1.h.i(mVar, kotlin.reflect.jvm.internal.impl.descriptors.d0.class, false);
        kotlin.reflect.jvm.internal.impl.descriptors.d0 d0Var2 = (kotlin.reflect.jvm.internal.impl.descriptors.d0) iw1.h.i(iVar, kotlin.reflect.jvm.internal.impl.descriptors.d0.class, false);
        return (d0Var2 == null || d0Var == null || !d0Var.c().equals(d0Var2.c())) ? false : true;
    }
}
