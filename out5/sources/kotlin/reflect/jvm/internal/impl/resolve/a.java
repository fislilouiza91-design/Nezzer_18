package kotlin.reflect.jvm.internal.impl.resolve;

import iw1.e;
import iw1.h;
import java.util.Collection;
import kotlin.collections.y;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.d;
import kotlin.reflect.jvm.internal.impl.descriptors.d0;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.descriptors.x;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.types.checker.f;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {

    @NotNull
    public static final a a = new a();

    public static u0 c(kotlin.reflect.jvm.internal.impl.descriptors.a aVar) {
        while (aVar instanceof CallableMemberDescriptor) {
            CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) aVar;
            if (callableMemberDescriptor.getKind() != CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
                break;
            }
            Collection<? extends CallableMemberDescriptor> collectionK = callableMemberDescriptor.k();
            i.e(collectionK, "getOverriddenDescriptors(...)");
            aVar = (CallableMemberDescriptor) y.a0(collectionK);
            if (aVar == null) {
                return null;
            }
        }
        return aVar.f();
    }

    public final boolean a(@Nullable kotlin.reflect.jvm.internal.impl.descriptors.i iVar, @Nullable kotlin.reflect.jvm.internal.impl.descriptors.i iVar2, boolean z) {
        if ((iVar instanceof d) && (iVar2 instanceof d)) {
            return i.a(((d) iVar).g(), ((d) iVar2).g());
        }
        if ((iVar instanceof z0) && (iVar2 instanceof z0)) {
            return b((z0) iVar, (z0) iVar2, z, iw1.d.a);
        }
        if (!(iVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.a) || !(iVar2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.a)) {
            return ((iVar instanceof d0) && (iVar2 instanceof d0)) ? i.a(((d0) iVar).c(), ((d0) iVar2).c()) : i.a(iVar, iVar2);
        }
        kotlin.reflect.jvm.internal.impl.descriptors.a a2 = (kotlin.reflect.jvm.internal.impl.descriptors.a) iVar;
        kotlin.reflect.jvm.internal.impl.descriptors.a b = (kotlin.reflect.jvm.internal.impl.descriptors.a) iVar2;
        f.a kotlinTypeRefiner = f.a.a;
        i.f(a2, "a");
        i.f(b, "b");
        i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        if (!a2.equals(b)) {
            if (i.a(a2.getName(), b.getName()) && ((!(a2 instanceof x) || !(b instanceof x) || ((x) a2).b0() == ((x) b).b0()) && ((!i.a(a2.d(), b.d()) || (z && i.a(c(a2), c(b)))) && !h.o(a2) && !h.o(b)))) {
                kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = a2.d();
                kotlin.reflect.jvm.internal.impl.descriptors.i iVarD2 = b.d();
                if (((iVarD instanceof CallableMemberDescriptor) || (iVarD2 instanceof CallableMemberDescriptor)) ? false : a(iVarD, iVarD2, z)) {
                    OverridingUtil overridingUtil = new OverridingUtil(new e(a2, b, z), kotlinTypeRefiner, kotlin.reflect.jvm.internal.impl.types.checker.e.a.a);
                    OverridingUtil.OverrideCompatibilityInfo.Result resultB = overridingUtil.m(a2, b, null, true).b();
                    OverridingUtil.OverrideCompatibilityInfo.Result result = OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE;
                    if (resultB != result || overridingUtil.m(b, a2, null, true).b() != result) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @JvmOverloads
    public final boolean b(@NotNull z0 a2, @NotNull z0 b, boolean z, @NotNull p<? super kotlin.reflect.jvm.internal.impl.descriptors.i, ? super kotlin.reflect.jvm.internal.impl.descriptors.i, Boolean> pVar) {
        i.f(a2, "a");
        i.f(b, "b");
        if (a2.equals(b)) {
            return true;
        }
        if (i.a(a2.d(), b.d())) {
            return false;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = a2.d();
        kotlin.reflect.jvm.internal.impl.descriptors.i iVarD2 = b.d();
        return (((iVarD instanceof CallableMemberDescriptor) || (iVarD2 instanceof CallableMemberDescriptor)) ? pVar.invoke(iVarD, iVarD2).booleanValue() : a(iVarD, iVarD2, z)) && a2.getIndex() == b.getIndex();
    }
}
