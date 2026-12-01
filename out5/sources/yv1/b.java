package yv1;

import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.LinkedHashSet;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public static /* synthetic */ void a(int i) {
        String str = i != 18 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i != 18 ? 3 : 2];
        switch (i) {
            case 1:
            case 7:
            case 13:
                objArr[0] = "membersFromSupertypes";
                break;
            case 2:
            case 8:
            case 14:
                objArr[0] = "membersFromCurrent";
                break;
            case 3:
            case 9:
            case 15:
                objArr[0] = "classDescriptor";
                break;
            case 4:
            case 10:
            case 16:
                objArr[0] = "errorReporter";
                break;
            case 5:
            case 11:
            case 17:
                objArr[0] = "overridingUtil";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = OfficialTabModelKey.NAME;
                break;
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            case 20:
                objArr[0] = "annotationClass";
                break;
        }
        if (i != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
        } else {
            objArr[1] = "resolveOverrides";
        }
        switch (i) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "resolveOverridesForStaticMembers";
                break;
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "resolveOverrides";
                break;
            case 18:
                break;
            case 19:
            case 20:
                objArr[2] = "getAnnotationParameterByName";
                break;
            default:
                objArr[2] = "resolveOverridesForNonStaticMembers";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i == 18) {
            throw new IllegalStateException(str2);
        }
    }

    @Nullable
    public static f1 b(@NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar) {
        if (fVar == null) {
            a(19);
            throw null;
        }
        if (dVar == null) {
            a(20);
            throw null;
        }
        Collection<kotlin.reflect.jvm.internal.impl.descriptors.c> collectionH = dVar.h();
        if (collectionH.size() != 1) {
            return null;
        }
        for (f1 f1Var : collectionH.iterator().next().e()) {
            if (f1Var.getName().equals(fVar)) {
                return f1Var;
            }
        }
        return null;
    }

    @NotNull
    public static LinkedHashSet c(@NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Collection collection, @NotNull Collection collection2, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar, @NotNull u uVar, @NotNull OverridingUtil overridingUtil, boolean z) {
        if (fVar == null) {
            a(12);
            throw null;
        }
        if (collection == null) {
            a(13);
            throw null;
        }
        if (collection2 == null) {
            a(14);
            throw null;
        }
        if (dVar == null) {
            a(15);
            throw null;
        }
        if (uVar == null) {
            a(16);
            throw null;
        }
        if (overridingUtil == null) {
            a(17);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        overridingUtil.h(fVar, collection, collection2, dVar, new a(uVar, linkedHashSet, z));
        return linkedHashSet;
    }

    @NotNull
    public static LinkedHashSet d(@NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull AbstractCollection abstractCollection, @NotNull Collection collection, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar, @NotNull u uVar, @NotNull OverridingUtil overridingUtil) {
        if (fVar == null) {
            a(0);
            throw null;
        }
        if (collection == null) {
            a(2);
            throw null;
        }
        if (dVar == null) {
            a(3);
            throw null;
        }
        if (uVar == null) {
            a(4);
            throw null;
        }
        if (overridingUtil != null) {
            return c(fVar, abstractCollection, collection, dVar, uVar, overridingUtil, false);
        }
        a(5);
        throw null;
    }

    @NotNull
    public static LinkedHashSet e(@NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Collection collection, @NotNull AbstractCollection abstractCollection, @NotNull kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.m mVar, @NotNull vv1.i iVar, @NotNull OverridingUtil overridingUtil) {
        if (fVar == null) {
            a(6);
            throw null;
        }
        if (collection == null) {
            a(7);
            throw null;
        }
        if (mVar == null) {
            a(9);
            throw null;
        }
        if (iVar == null) {
            a(10);
            throw null;
        }
        if (overridingUtil != null) {
            return c(fVar, collection, abstractCollection, mVar, iVar, overridingUtil, true);
        }
        a(11);
        throw null;
    }
}
