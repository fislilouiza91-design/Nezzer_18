package iw1;

import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import com.taobao.metrickit.event.EventCenter;
import com.taobao.monitor.impl.data.fps.ScrollFrameCollector;
import com.taobao.pexode.mimetype.MimeTypeCheckUtil;
import com.taobao.phenix.cache.disk.DiskCachePriority;
import com.taobao.phenix.loader.file.FileLoader;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import com.uc.crashsdk.export.CrashStatKey;
import com.uc.webview.export.extension.UCCore;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.d0;
import kotlin.reflect.jvm.internal.impl.descriptors.j0;
import kotlin.reflect.jvm.internal.impl.descriptors.p0;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.descriptors.z;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.e1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h {
    public static final /* synthetic */ int a = 0;

    static {
        new kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.JvmName");
    }

    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        switch (i) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case CrashStatKey.ANR_BG_CRASH_TIMES /* 43 */:
            case CrashStatKey.UNEXP_CRASH_NATIVE_TIMES /* 47 */:
            case CrashStatKey.UNEXP_EXCESSIVE_RESOURCE_USAGE_TIMES /* 49 */:
            case 50:
            case 51:
            case 52:
            case 53:
            case EventCenter.EVENT_HONOR_STABILITY_ANR /* 59 */:
            case EventCenter.EVENT_HONOR_KILLED /* 61 */:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case ScrollFrameCollector.MOVIE_JANK_FRAME_TIME /* 83 */:
            case DiskCachePriority.TOP_USED_5 /* 85 */:
            case 88:
            case 93:
            case 95:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case CrashStatKey.ANR_BG_CRASH_TIMES /* 43 */:
            case CrashStatKey.UNEXP_CRASH_NATIVE_TIMES /* 47 */:
            case CrashStatKey.UNEXP_EXCESSIVE_RESOURCE_USAGE_TIMES /* 49 */:
            case 50:
            case 51:
            case 52:
            case 53:
            case EventCenter.EVENT_HONOR_STABILITY_ANR /* 59 */:
            case EventCenter.EVENT_HONOR_KILLED /* 61 */:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case ScrollFrameCollector.MOVIE_JANK_FRAME_TIME /* 83 */:
            case DiskCachePriority.TOP_USED_5 /* 85 */:
            case 88:
            case 93:
            case 95:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
            case 13:
            case 14:
            case 15:
            case 21:
            case 23:
            case 24:
            case 34:
            case 35:
            case FileLoader.LOCAL_RES /* 36 */:
            case CrashStatKey.UNEXP_USER_STOPPED_TIMES /* 57 */:
            case 58:
            case 60:
            case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
            case EventCenter.EVENT_CPU_LOAD /* 81 */:
            case 94:
                objArr[0] = "descriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case CrashStatKey.ANR_BG_CRASH_TIMES /* 43 */:
            case CrashStatKey.UNEXP_CRASH_NATIVE_TIMES /* 47 */:
            case CrashStatKey.UNEXP_EXCESSIVE_RESOURCE_USAGE_TIMES /* 49 */:
            case 50:
            case 51:
            case 52:
            case 53:
            case EventCenter.EVENT_HONOR_STABILITY_ANR /* 59 */:
            case EventCenter.EVENT_HONOR_KILLED /* 61 */:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case ScrollFrameCollector.MOVIE_JANK_FRAME_TIME /* 83 */:
            case DiskCachePriority.TOP_USED_5 /* 85 */:
            case 88:
            case 93:
            case 95:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            case 16:
                objArr[0] = "first";
                break;
            case 17:
                objArr[0] = "second";
                break;
            case 18:
            case 19:
                objArr[0] = "aClass";
                break;
            case 20:
                objArr[0] = "kotlinType";
                break;
            case 25:
                objArr[0] = "declarationDescriptor";
                break;
            case 26:
            case 28:
                objArr[0] = "subClass";
                break;
            case 27:
            case 29:
            case FileLoader.LOCAL_FILE /* 33 */:
                objArr[0] = "superClass";
                break;
            case 30:
            case 32:
            case CrashStatKey.ANR_FAKE_BG_TIMES /* 45 */:
            case 66:
                objArr[0] = "type";
                break;
            case 31:
                objArr[0] = "other";
                break;
            case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
                objArr[0] = "classKind";
                break;
            case 38:
            case 39:
            case 41:
            case CrashStatKey.ANR_FAKE_FG_TIMES /* 44 */:
            case 48:
            case 54:
            case 67:
            case DiskCachePriority.TOP_USED_4 /* 68 */:
            case 69:
            case 76:
            case 77:
                objArr[0] = "classDescriptor";
                break;
            case CrashStatKey.UNEXP_CRASH_JAVA_TIMES /* 46 */:
                objArr[0] = "typeConstructor";
                break;
            case CrashStatKey.UNEXP_PERMISSION_CHANGE_TIMES /* 55 */:
                objArr[0] = "innerClassName";
                break;
            case CrashStatKey.UNEXP_USER_REQUESTED_TIMES /* 56 */:
                objArr[0] = "location";
                break;
            case 65:
                objArr[0] = "variable";
                break;
            case 70:
                objArr[0] = "f";
                break;
            case 72:
                objArr[0] = "current";
                break;
            case 73:
                objArr[0] = MtopConnection.KEY_RESULT;
                break;
            case 74:
                objArr[0] = "memberDescriptor";
                break;
            case 78:
            case 79:
            case EventCenter.EVENT_CPU_HIGH_LOAD /* 80 */:
                objArr[0] = "annotated";
                break;
            case 84:
            case 86:
            case 89:
            case EventCenter.EVENT_POWER_DISCONNECTED /* 91 */:
                objArr[0] = "scope";
                break;
            case 87:
            case EventCenter.EVENT_POWER_CONNECTED /* 90 */:
            case 92:
                objArr[0] = OfficialTabModelKey.NAME;
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case 4:
                objArr[1] = "getFqNameSafe";
                break;
            case 7:
                objArr[1] = "getFqNameUnsafe";
                break;
            case 9:
            case 10:
                objArr[1] = "getFqNameFromTopLevelClass";
                break;
            case 12:
                objArr[1] = "getClassIdForNonLocalClass";
                break;
            case 22:
                objArr[1] = "getContainingModule";
                break;
            case 40:
                objArr[1] = "getSuperclassDescriptors";
                break;
            case 42:
            case CrashStatKey.ANR_BG_CRASH_TIMES /* 43 */:
                objArr[1] = "getSuperClassType";
                break;
            case CrashStatKey.UNEXP_CRASH_NATIVE_TIMES /* 47 */:
                objArr[1] = "getClassDescriptorForTypeConstructor";
                break;
            case CrashStatKey.UNEXP_EXCESSIVE_RESOURCE_USAGE_TIMES /* 49 */:
            case 50:
            case 51:
            case 52:
            case 53:
                objArr[1] = "getDefaultConstructorVisibility";
                break;
            case EventCenter.EVENT_HONOR_STABILITY_ANR /* 59 */:
                objArr[1] = "unwrapFakeOverride";
                break;
            case EventCenter.EVENT_HONOR_KILLED /* 61 */:
            case 62:
                objArr[1] = "unwrapSubstitutionOverride";
                break;
            case 64:
                objArr[1] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 71:
                objArr[1] = "getAllOverriddenDescriptors";
                break;
            case 75:
                objArr[1] = "getAllOverriddenDeclarations";
                break;
            case 82:
            case ScrollFrameCollector.MOVIE_JANK_FRAME_TIME /* 83 */:
                objArr[1] = "getContainingSourceFile";
                break;
            case DiskCachePriority.TOP_USED_5 /* 85 */:
                objArr[1] = "getAllDescriptors";
                break;
            case 88:
                objArr[1] = "getFunctionByName";
                break;
            case 93:
                objArr[1] = "getPropertyByName";
                break;
            case 95:
                objArr[1] = "getDirectMember";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
        }
        switch (i) {
            case 1:
                objArr[2] = "isLocal";
                break;
            case 2:
                objArr[2] = "getFqName";
                break;
            case 3:
                objArr[2] = "getFqNameSafe";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case CrashStatKey.ANR_BG_CRASH_TIMES /* 43 */:
            case CrashStatKey.UNEXP_CRASH_NATIVE_TIMES /* 47 */:
            case CrashStatKey.UNEXP_EXCESSIVE_RESOURCE_USAGE_TIMES /* 49 */:
            case 50:
            case 51:
            case 52:
            case 53:
            case EventCenter.EVENT_HONOR_STABILITY_ANR /* 59 */:
            case EventCenter.EVENT_HONOR_KILLED /* 61 */:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case ScrollFrameCollector.MOVIE_JANK_FRAME_TIME /* 83 */:
            case DiskCachePriority.TOP_USED_5 /* 85 */:
            case 88:
            case 93:
            case 95:
                break;
            case 5:
                objArr[2] = "getFqNameSafeIfPossible";
                break;
            case 6:
                objArr[2] = "getFqNameUnsafe";
                break;
            case 8:
                objArr[2] = "getFqNameFromTopLevelClass";
                break;
            case 11:
                objArr[2] = "getClassIdForNonLocalClass";
                break;
            case 13:
                objArr[2] = "isExtension";
                break;
            case 14:
                objArr[2] = "isOverride";
                break;
            case 15:
                objArr[2] = "isStaticDeclaration";
                break;
            case 16:
            case 17:
                objArr[2] = "areInSameModule";
                break;
            case 18:
            case 19:
                objArr[2] = "getParentOfType";
                break;
            case 20:
            case 23:
                objArr[2] = "getContainingModuleOrNull";
                break;
            case 21:
                objArr[2] = "getContainingModule";
                break;
            case 24:
                objArr[2] = "getContainingClass";
                break;
            case 25:
                objArr[2] = "isAncestor";
                break;
            case 26:
            case 27:
                objArr[2] = "isDirectSubclass";
                break;
            case 28:
            case 29:
                objArr[2] = "isSubclass";
                break;
            case 30:
            case 31:
                objArr[2] = "isSameClass";
                break;
            case 32:
            case FileLoader.LOCAL_FILE /* 33 */:
                objArr[2] = "isSubtypeOfClass";
                break;
            case 34:
                objArr[2] = "isAnonymousObject";
                break;
            case 35:
                objArr[2] = "isAnonymousFunction";
                break;
            case FileLoader.LOCAL_RES /* 36 */:
                objArr[2] = "isEnumEntry";
                break;
            case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
                objArr[2] = "isKindOf";
                break;
            case 38:
                objArr[2] = "hasAbstractMembers";
                break;
            case 39:
                objArr[2] = "getSuperclassDescriptors";
                break;
            case 41:
                objArr[2] = "getSuperClassType";
                break;
            case CrashStatKey.ANR_FAKE_FG_TIMES /* 44 */:
                objArr[2] = "getSuperClassDescriptor";
                break;
            case CrashStatKey.ANR_FAKE_BG_TIMES /* 45 */:
                objArr[2] = "getClassDescriptorForType";
                break;
            case CrashStatKey.UNEXP_CRASH_JAVA_TIMES /* 46 */:
                objArr[2] = "getClassDescriptorForTypeConstructor";
                break;
            case 48:
                objArr[2] = "getDefaultConstructorVisibility";
                break;
            case 54:
            case CrashStatKey.UNEXP_PERMISSION_CHANGE_TIMES /* 55 */:
            case CrashStatKey.UNEXP_USER_REQUESTED_TIMES /* 56 */:
                objArr[2] = "getInnerClassByName";
                break;
            case CrashStatKey.UNEXP_USER_STOPPED_TIMES /* 57 */:
                objArr[2] = "isStaticNestedClass";
                break;
            case 58:
                objArr[2] = "unwrapFakeOverride";
                break;
            case 60:
                objArr[2] = "unwrapSubstitutionOverride";
                break;
            case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                objArr[2] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 65:
            case 66:
                objArr[2] = "shouldRecordInitializerForProperty";
                break;
            case 67:
                objArr[2] = "classCanHaveAbstractFakeOverride";
                break;
            case DiskCachePriority.TOP_USED_4 /* 68 */:
                objArr[2] = "classCanHaveAbstractDeclaration";
                break;
            case 69:
                objArr[2] = "classCanHaveOpenMembers";
                break;
            case 70:
                objArr[2] = "getAllOverriddenDescriptors";
                break;
            case 72:
            case 73:
                objArr[2] = "collectAllOverriddenDescriptors";
                break;
            case 74:
                objArr[2] = "getAllOverriddenDeclarations";
                break;
            case 76:
                objArr[2] = "isSingletonOrAnonymousObject";
                break;
            case 77:
                objArr[2] = "canHaveDeclaredConstructors";
                break;
            case 78:
                objArr[2] = "getJvmName";
                break;
            case 79:
                objArr[2] = "findJvmNameAnnotation";
                break;
            case EventCenter.EVENT_CPU_HIGH_LOAD /* 80 */:
                objArr[2] = "hasJvmNameAnnotation";
                break;
            case EventCenter.EVENT_CPU_LOAD /* 81 */:
                objArr[2] = "getContainingSourceFile";
                break;
            case 84:
                objArr[2] = "getAllDescriptors";
                break;
            case 86:
            case 87:
                objArr[2] = "getFunctionByName";
                break;
            case 89:
            case EventCenter.EVENT_POWER_CONNECTED /* 90 */:
                objArr[2] = "getFunctionByNameOrNull";
                break;
            case EventCenter.EVENT_POWER_DISCONNECTED /* 91 */:
            case 92:
                objArr[2] = "getPropertyByName";
                break;
            case 94:
                objArr[2] = "getDirectMember";
                break;
            default:
                objArr[2] = "getDispatchReceiverParameterIfNeeded";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case CrashStatKey.ANR_BG_CRASH_TIMES /* 43 */:
            case CrashStatKey.UNEXP_CRASH_NATIVE_TIMES /* 47 */:
            case CrashStatKey.UNEXP_EXCESSIVE_RESOURCE_USAGE_TIMES /* 49 */:
            case 50:
            case 51:
            case 52:
            case 53:
            case EventCenter.EVENT_HONOR_STABILITY_ANR /* 59 */:
            case EventCenter.EVENT_HONOR_KILLED /* 61 */:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case ScrollFrameCollector.MOVIE_JANK_FRAME_TIME /* 83 */:
            case DiskCachePriority.TOP_USED_5 /* 85 */:
            case 88:
            case 93:
            case 95:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static void b(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.a aVar, @NotNull LinkedHashSet linkedHashSet) {
        if (aVar == null) {
            a(72);
            throw null;
        }
        if (linkedHashSet.contains(aVar)) {
            return;
        }
        Iterator<? extends kotlin.reflect.jvm.internal.impl.descriptors.a> it = aVar.z0().k().iterator();
        while (it.hasNext()) {
            kotlin.reflect.jvm.internal.impl.descriptors.a aVarZ0 = it.next().z0();
            b(aVarZ0, linkedHashSet);
            linkedHashSet.add(aVarZ0);
        }
    }

    @NotNull
    public static kotlin.reflect.jvm.internal.impl.descriptors.d c(@NotNull e0 e0Var) {
        if (e0Var == null) {
            a(45);
            throw null;
        }
        e1 e1VarF0 = e0Var.F0();
        if (e1VarF0 == null) {
            a(46);
            throw null;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.d dVar = (kotlin.reflect.jvm.internal.impl.descriptors.d) e1VarF0.b();
        if (dVar != null) {
            return dVar;
        }
        a(47);
        throw null;
    }

    @NotNull
    public static z d(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        if (iVar == null) {
            a(21);
            throw null;
        }
        z zVarE = e(iVar);
        if (zVarE != null) {
            return zVarE;
        }
        a(22);
        throw null;
    }

    @Nullable
    public static z e(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        if (iVar == null) {
            a(23);
            throw null;
        }
        while (iVar != null) {
            if (iVar instanceof z) {
                return (z) iVar;
            }
            if (iVar instanceof j0) {
                return ((j0) iVar).getModule();
            }
            iVar = iVar.d();
        }
        return null;
    }

    @NotNull
    public static v0 f(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        if (iVar == null) {
            a(81);
            throw null;
        }
        if (iVar instanceof p0) {
            iVar = ((p0) iVar).P();
        }
        boolean z = iVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.l;
        v0.a aVar = v0.a;
        if (z) {
            ((kotlin.reflect.jvm.internal.impl.descriptors.l) iVar).f().getClass();
        }
        return aVar;
    }

    @NotNull
    public static kotlin.reflect.jvm.internal.impl.name.d g(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        if (iVar != null) {
            kotlin.reflect.jvm.internal.impl.name.c cVarH = h(iVar);
            return cVarH != null ? cVarH.a : g(iVar.d()).a(iVar.getName());
        }
        a(2);
        throw null;
    }

    @Nullable
    public static kotlin.reflect.jvm.internal.impl.name.c h(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        if (iVar == null) {
            a(5);
            throw null;
        }
        if ((iVar instanceof z) || qw1.i.f(iVar)) {
            return kotlin.reflect.jvm.internal.impl.name.c.c;
        }
        if (iVar instanceof j0) {
            return ((j0) iVar).c();
        }
        if (iVar instanceof d0) {
            return ((d0) iVar).c();
        }
        return null;
    }

    @Nullable
    public static <D extends kotlin.reflect.jvm.internal.impl.descriptors.i> D i(@Nullable kotlin.reflect.jvm.internal.impl.descriptors.i iVar, @NotNull Class<D> cls, boolean z) {
        if (iVar == null) {
            return null;
        }
        if (z) {
            iVar = (D) iVar.d();
        }
        while (iVar != null) {
            if (cls.isInstance(iVar)) {
                return (D) iVar;
            }
            iVar = (D) iVar.d();
        }
        return null;
    }

    @Nullable
    public static kotlin.reflect.jvm.internal.impl.descriptors.d j(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar) {
        if (dVar == null) {
            a(44);
            throw null;
        }
        Iterator<e0> it = dVar.g().getSupertypes().iterator();
        while (it.hasNext()) {
            kotlin.reflect.jvm.internal.impl.descriptors.d dVarC = c(it.next());
            if (dVarC.getKind() != ClassKind.INTERFACE) {
                return dVarC;
            }
        }
        return null;
    }

    public static boolean k(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        if (iVar != null) {
            return n(iVar, ClassKind.CLASS) && iVar.getName().equals(kotlin.reflect.jvm.internal.impl.name.h.a);
        }
        a(34);
        throw null;
    }

    public static boolean l(@Nullable kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        return n(iVar, ClassKind.OBJECT) && ((kotlin.reflect.jvm.internal.impl.descriptors.d) iVar).T();
    }

    public static boolean m(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        if (iVar != null) {
            return n(iVar, ClassKind.ENUM_ENTRY);
        }
        a(36);
        throw null;
    }

    public static boolean n(@Nullable kotlin.reflect.jvm.internal.impl.descriptors.i iVar, @NotNull ClassKind classKind) {
        if (classKind != null) {
            return (iVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) && ((kotlin.reflect.jvm.internal.impl.descriptors.d) iVar).getKind() == classKind;
        }
        a(37);
        throw null;
    }

    public static boolean o(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        if (iVar == null) {
            a(1);
            throw null;
        }
        while (iVar != null) {
            if (k(iVar) || ((iVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.m) && ((kotlin.reflect.jvm.internal.impl.descriptors.m) iVar).getVisibility() == kotlin.reflect.jvm.internal.impl.descriptors.p.f)) {
                return true;
            }
            iVar = iVar.d();
        }
        return false;
    }

    public static boolean p(@NotNull e0 e0Var, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar) {
        if (e0Var == null) {
            a(30);
            throw null;
        }
        if (dVar == null) {
            a(31);
            throw null;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = e0Var.F0().b();
        if (fVarB == null) {
            return false;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.i iVarZ0 = fVarB.z0();
        return (iVarZ0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.f) && dVar.g().equals(((kotlin.reflect.jvm.internal.impl.descriptors.f) iVarZ0).g());
    }

    public static boolean q(@Nullable kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        return (n(iVar, ClassKind.CLASS) || n(iVar, ClassKind.INTERFACE)) && ((kotlin.reflect.jvm.internal.impl.descriptors.d) iVar).p() == Modality.SEALED;
    }

    public static boolean r(@NotNull e0 e0Var, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar) {
        if (e0Var == null) {
            a(32);
            throw null;
        }
        if (dVar == null) {
            a(33);
            throw null;
        }
        if (p(e0Var, dVar)) {
            return true;
        }
        Iterator<e0> it = e0Var.F0().getSupertypes().iterator();
        while (it.hasNext()) {
            if (r(it.next(), dVar)) {
                return true;
            }
        }
        return false;
    }

    public static boolean s(@Nullable kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        return iVar != null && (iVar.d() instanceof d0);
    }

    @NotNull
    public static <D extends CallableMemberDescriptor> D t(@NotNull D d) {
        if (d == null) {
            a(58);
            throw null;
        }
        while (d.getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            Collection<? extends CallableMemberDescriptor> collectionK = d.k();
            if (collectionK.isEmpty()) {
                throw new IllegalStateException("Fake override should have at least one overridden descriptor: " + d);
            }
            d = (D) collectionK.iterator().next();
        }
        return d;
    }
}
