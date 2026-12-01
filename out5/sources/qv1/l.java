package qv1;

import com.taobao.metrickit.event.EventCenter;
import com.taobao.monitor.impl.common.ThreadSwitcher;
import com.taobao.monitor.impl.data.fps.ScrollFrameCollector;
import com.taobao.pexode.mimetype.MimeTypeCheckUtil;
import com.taobao.phenix.cache.disk.DiskCachePriority;
import com.taobao.phenix.loader.file.FileLoader;
import com.twitter.sdk.android.core.TwitterAuthConfig;
import com.uc.crashsdk.export.CrashStatKey;
import com.uc.crashsdk.export.ExitType;
import com.uc.webview.export.extension.UCCore;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.d0;
import kotlin.reflect.jvm.internal.impl.descriptors.n0;
import kotlin.reflect.jvm.internal.impl.descriptors.p0;
import kotlin.reflect.jvm.internal.impl.descriptors.t;
import kotlin.reflect.jvm.internal.impl.descriptors.z;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.d1;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.k1;
import kotlin.reflect.jvm.internal.impl.types.p1;
import kotlin.reflect.jvm.internal.impl.types.s1;
import kotlin.reflect.jvm.internal.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv1.h0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class l {
    public static final kotlin.reflect.jvm.internal.impl.name.f e = kotlin.reflect.jvm.internal.impl.name.f.k("<built-ins module>");
    public h0 a;
    public final kotlin.reflect.jvm.internal.impl.storage.i<a> b;
    public final kotlin.reflect.jvm.internal.impl.storage.g<kotlin.reflect.jvm.internal.impl.name.f, kotlin.reflect.jvm.internal.impl.descriptors.d> c;
    public final LockBasedStorageManager d;

    public static class a {
        public final EnumMap a;
        public final HashMap b;

        public a() {
            throw null;
        }

        public a(EnumMap enumMap, HashMap map, HashMap map2) {
            this.a = enumMap;
            this.b = map2;
        }
    }

    public l(@NotNull LockBasedStorageManager lockBasedStorageManager) {
        this.d = lockBasedStorageManager;
        lockBasedStorageManager.b(new s(this, 2));
        this.b = new LockBasedStorageManager.h(lockBasedStorageManager, new j(this));
        this.c = lockBasedStorageManager.e(new k(this));
    }

    public static boolean A(@NotNull e0 e0Var, @NotNull kotlin.reflect.jvm.internal.impl.name.d dVar) {
        if (e0Var == null) {
            a(97);
            throw null;
        }
        if (dVar != null) {
            return I(e0Var.F0(), dVar);
        }
        a(98);
        throw null;
    }

    public static boolean B(@NotNull e0 e0Var, @NotNull kotlin.reflect.jvm.internal.impl.name.d dVar) {
        if (dVar != null) {
            return A(e0Var, dVar) && !e0Var.G0();
        }
        a(ThreadSwitcher.WHAT_ASYNC_LIFECYCLE_DESTROY);
        throw null;
    }

    public static boolean C(@NotNull t tVar) {
        if (tVar.z0().getAnnotations().S(n.a.m)) {
            return true;
        }
        if (!(tVar instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) tVar;
        boolean zI = n0Var.I();
        tv1.n0 getter = n0Var.getGetter();
        p0 setter = n0Var.getSetter();
        if (getter == null || !C(getter)) {
            return false;
        }
        if (zI) {
            return setter != null && C(setter);
        }
        return true;
    }

    public static boolean D(@NotNull e0 e0Var, @NotNull kotlin.reflect.jvm.internal.impl.name.d dVar) {
        if (dVar != null) {
            return !e0Var.G0() && A(e0Var, dVar);
        }
        a(106);
        throw null;
    }

    public static boolean E(@NotNull e0 e0Var) {
        if (e0Var == null) {
            a(136);
            throw null;
        }
        if (e0Var != null) {
            return A(e0Var, n.a.b) && !p1.e(e0Var);
        }
        a(138);
        throw null;
    }

    public static boolean F(@NotNull e0 e0Var) {
        if (e0Var != null) {
            kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = e0Var.F0().b();
            return (fVarB == null || r(fVarB) == null) ? false : true;
        }
        a(91);
        throw null;
    }

    public static boolean G(@NotNull e0 e0Var) {
        if (e0Var == null) {
            a(94);
            throw null;
        }
        if (e0Var.G0()) {
            return false;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = e0Var.F0().b();
        if (!(fVarB instanceof kotlin.reflect.jvm.internal.impl.descriptors.d)) {
            return false;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.d dVar = (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB;
        if (dVar != null) {
            return t(dVar) != null;
        }
        a(96);
        throw null;
    }

    public static boolean H(@Nullable e0 e0Var) {
        return D(e0Var, n.a.f);
    }

    public static boolean I(@NotNull e1 e1Var, @NotNull kotlin.reflect.jvm.internal.impl.name.d dVar) {
        if (e1Var == null) {
            a(101);
            throw null;
        }
        if (dVar != null) {
            kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = e1Var.b();
            return (fVarB instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) && b((kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB, dVar);
        }
        a(102);
        throw null;
    }

    public static boolean J(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.f fVar) {
        if (fVar == null) {
            a(10);
            throw null;
        }
        for (kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = fVar; iVarD != null; iVarD = iVarD.d()) {
            if (iVarD instanceof d0) {
                return ((d0) iVarD).c().c(n.k);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:33:0x0058 A[FALL_THROUGH] */
    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        if (i != 11 && i != 13 && i != 15 && i != 69 && i != 74 && i != 81 && i != 84 && i != 86 && i != 87) {
            switch (i) {
                default:
                    switch (i) {
                        default:
                            switch (i) {
                                default:
                                    switch (i) {
                                        case CrashStatKey.UNEXP_PERMISSION_CHANGE_TIMES /* 55 */:
                                        case CrashStatKey.UNEXP_USER_REQUESTED_TIMES /* 56 */:
                                        case CrashStatKey.UNEXP_USER_STOPPED_TIMES /* 57 */:
                                        case 58:
                                        case EventCenter.EVENT_HONOR_STABILITY_ANR /* 59 */:
                                        case 60:
                                        case EventCenter.EVENT_HONOR_KILLED /* 61 */:
                                        case 62:
                                        case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 48:
                                case CrashStatKey.UNEXP_EXCESSIVE_RESOURCE_USAGE_TIMES /* 49 */:
                                case 50:
                                case 51:
                                case 52:
                                case 53:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case FileLoader.LOCAL_FILE /* 33 */:
                        case 34:
                        case 35:
                        case FileLoader.LOCAL_RES /* 36 */:
                        case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case CrashStatKey.ANR_BG_CRASH_TIMES /* 43 */:
                        case CrashStatKey.ANR_FAKE_FG_TIMES /* 44 */:
                        case CrashStatKey.ANR_FAKE_BG_TIMES /* 45 */:
                        case CrashStatKey.UNEXP_CRASH_JAVA_TIMES /* 46 */:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 11 && i != 13 && i != 15 && i != 69 && i != 74 && i != 81 && i != 84 && i != 86 && i != 87) {
            switch (i) {
                default:
                    switch (i) {
                        default:
                            switch (i) {
                                default:
                                    switch (i) {
                                        case CrashStatKey.UNEXP_PERMISSION_CHANGE_TIMES /* 55 */:
                                        case CrashStatKey.UNEXP_USER_REQUESTED_TIMES /* 56 */:
                                        case CrashStatKey.UNEXP_USER_STOPPED_TIMES /* 57 */:
                                        case 58:
                                        case EventCenter.EVENT_HONOR_STABILITY_ANR /* 59 */:
                                        case 60:
                                        case EventCenter.EVENT_HONOR_KILLED /* 61 */:
                                        case 62:
                                        case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
                                            break;
                                        default:
                                            i2 = 3;
                                            break;
                                    }
                                case 48:
                                case CrashStatKey.UNEXP_EXCESSIVE_RESOURCE_USAGE_TIMES /* 49 */:
                                case 50:
                                case 51:
                                case 52:
                                case 53:
                                    i2 = 2;
                                    break;
                            }
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case FileLoader.LOCAL_FILE /* 33 */:
                        case 34:
                        case 35:
                        case FileLoader.LOCAL_RES /* 36 */:
                        case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case CrashStatKey.ANR_BG_CRASH_TIMES /* 43 */:
                        case CrashStatKey.ANR_FAKE_FG_TIMES /* 44 */:
                        case CrashStatKey.ANR_FAKE_BG_TIMES /* 45 */:
                        case CrashStatKey.UNEXP_CRASH_JAVA_TIMES /* 46 */:
                            i2 = 2;
                            break;
                    }
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    i2 = 2;
                    break;
            }
        } else {
            i2 = 2;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
            case 72:
                objArr[0] = "module";
                break;
            case 2:
                objArr[0] = "computation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case FileLoader.LOCAL_FILE /* 33 */:
            case 34:
            case 35:
            case FileLoader.LOCAL_RES /* 36 */:
            case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case CrashStatKey.ANR_BG_CRASH_TIMES /* 43 */:
            case CrashStatKey.ANR_FAKE_FG_TIMES /* 44 */:
            case CrashStatKey.ANR_FAKE_BG_TIMES /* 45 */:
            case CrashStatKey.UNEXP_CRASH_JAVA_TIMES /* 46 */:
            case 48:
            case CrashStatKey.UNEXP_EXCESSIVE_RESOURCE_USAGE_TIMES /* 49 */:
            case 50:
            case 51:
            case 52:
            case 53:
            case CrashStatKey.UNEXP_PERMISSION_CHANGE_TIMES /* 55 */:
            case CrashStatKey.UNEXP_USER_REQUESTED_TIMES /* 56 */:
            case CrashStatKey.UNEXP_USER_STOPPED_TIMES /* 57 */:
            case 58:
            case EventCenter.EVENT_HONOR_STABILITY_ANR /* 59 */:
            case 60:
            case EventCenter.EVENT_HONOR_KILLED /* 61 */:
            case 62:
            case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 74:
            case EventCenter.EVENT_CPU_LOAD /* 81 */:
            case 84:
            case 86:
            case 87:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 9:
            case 10:
            case 76:
            case 77:
            case 89:
            case 96:
            case 103:
            case 107:
            case ExitType.UNEXP_REASON_CRASH_JAVA /* 108 */:
            case 143:
            case 146:
            case 147:
            case 149:
            case 157:
            case 158:
            case 159:
                objArr[0] = "descriptor";
                break;
            case 12:
            case ExitType.UNEXP_BACKGROUND_CRASH /* 98 */:
            case 100:
            case 102:
            case 104:
            case 106:
            case ThreadSwitcher.WHAT_ASYNC_LIFECYCLE_DESTROY /* 135 */:
                objArr[0] = "fqName";
                break;
            case 14:
                objArr[0] = "simpleName";
                break;
            case 16:
            case 17:
            case 54:
            case 88:
            case EventCenter.EVENT_POWER_CONNECTED /* 90 */:
            case EventCenter.EVENT_POWER_DISCONNECTED /* 91 */:
            case 92:
            case 93:
            case 94:
            case 95:
            case ExitType.UNEXP_FOREGROUND_CRASH /* 97 */:
            case 99:
            case 105:
            case ExitType.UNEXP_REASON_CRASH_NATIVE /* 109 */:
            case 110:
            case 111:
            case ExitType.UNEXP_REASON_INITIALIZATION_FAILURE /* 113 */:
            case ExitType.UNEXP_REASON_OTHER_KILLED_BY_SYSTEM /* 114 */:
            case ExitType.UNEXP_REASON_PACKAGE_STATE_CHANGE /* 115 */:
            case ExitType.UNEXP_REASON_PACKAGE_UPDATED /* 116 */:
            case ExitType.UNEXP_REASON_PERMISSION_CHANGE /* 117 */:
            case ExitType.UNEXP_REASON_USER_REQUESTED /* 118 */:
            case ExitType.UNEXP_REASON_REASON_USER_STOPPED /* 119 */:
            case ThreadSwitcher.WHAT_FPS /* 120 */:
            case ThreadSwitcher.WHAT_BLOCK_FPS /* 121 */:
            case ThreadSwitcher.WHAT_HITCH_RATE /* 122 */:
            case 123:
            case 124:
            case ScrollFrameCollector.MOVIE_BIG_JANK_FRAME_TIME /* 125 */:
            case 126:
            case 127:
            case 128:
            case 129:
            case 130:
            case ThreadSwitcher.WHAT_ASYNC_LIFECYCLE_START /* 131 */:
            case ThreadSwitcher.WHAT_ASYNC_LIFECYCLE_RESUME /* 132 */:
            case ThreadSwitcher.WHAT_ASYNC_LIFECYCLE_PAUSE /* 133 */:
            case ThreadSwitcher.WHAT_ASYNC_LIFECYCLE_STOP /* 134 */:
            case 136:
            case 137:
            case 138:
            case 139:
            case TwitterAuthConfig.DEFAULT_AUTH_REQUEST_CODE /* 140 */:
            case 141:
            case 142:
            case 144:
            case 145:
            case 148:
            case 150:
            case 151:
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 161:
                objArr[0] = "type";
                break;
            case CrashStatKey.UNEXP_CRASH_NATIVE_TIMES /* 47 */:
                objArr[0] = "classSimpleName";
                break;
            case DiskCachePriority.TOP_USED_4 /* 68 */:
            case 70:
                objArr[0] = "arrayType";
                break;
            case 71:
                objArr[0] = "notNullArrayType";
                break;
            case 73:
                objArr[0] = "primitiveType";
                break;
            case 75:
                objArr[0] = "kotlinType";
                break;
            case 78:
            case 82:
                objArr[0] = "projectionType";
                break;
            case 79:
            case ScrollFrameCollector.MOVIE_JANK_FRAME_TIME /* 83 */:
            case DiskCachePriority.TOP_USED_5 /* 85 */:
                objArr[0] = "argument";
                break;
            case EventCenter.EVENT_CPU_HIGH_LOAD /* 80 */:
                objArr[0] = "annotations";
                break;
            case 101:
                objArr[0] = "typeConstructor";
                break;
            case ExitType.UNEXP_REASON_FREEZER /* 112 */:
                objArr[0] = "classDescriptor";
                break;
            case 160:
                objArr[0] = "declarationDescriptor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i == 11) {
            objArr[1] = "getBuiltInsPackageScope";
        } else if (i == 13) {
            objArr[1] = "getBuiltInClassByFqName";
        } else if (i == 15) {
            objArr[1] = "getBuiltInClassByName";
        } else if (i == 69) {
            objArr[1] = "getArrayElementType";
        } else if (i == 74) {
            objArr[1] = "getPrimitiveArrayKotlinType";
        } else if (i == 81 || i == 84) {
            objArr[1] = "getArrayType";
        } else if (i == 86) {
            objArr[1] = "getEnumType";
        } else if (i != 87) {
            switch (i) {
                case 3:
                    objArr[1] = "getAdditionalClassPartsProvider";
                    break;
                case 4:
                    objArr[1] = "getPlatformDependentDeclarationFilter";
                    break;
                case 5:
                    objArr[1] = "getClassDescriptorFactories";
                    break;
                case 6:
                    objArr[1] = "getStorageManager";
                    break;
                case 7:
                    objArr[1] = "getBuiltInsModule";
                    break;
                case 8:
                    objArr[1] = "getBuiltInPackagesImportedByDefault";
                    break;
                default:
                    switch (i) {
                        case 18:
                            objArr[1] = "getSuspendFunction";
                            break;
                        case 19:
                            objArr[1] = "getKFunction";
                            break;
                        case 20:
                            objArr[1] = "getKSuspendFunction";
                            break;
                        case 21:
                            objArr[1] = "getKClass";
                            break;
                        case 22:
                            objArr[1] = "getKType";
                            break;
                        case 23:
                            objArr[1] = "getKCallable";
                            break;
                        case 24:
                            objArr[1] = "getKProperty";
                            break;
                        case 25:
                            objArr[1] = "getKProperty0";
                            break;
                        case 26:
                            objArr[1] = "getKProperty1";
                            break;
                        case 27:
                            objArr[1] = "getKProperty2";
                            break;
                        case 28:
                            objArr[1] = "getKMutableProperty0";
                            break;
                        case 29:
                            objArr[1] = "getKMutableProperty1";
                            break;
                        case 30:
                            objArr[1] = "getKMutableProperty2";
                            break;
                        case 31:
                            objArr[1] = "getIterator";
                            break;
                        case 32:
                            objArr[1] = "getIterable";
                            break;
                        case FileLoader.LOCAL_FILE /* 33 */:
                            objArr[1] = "getMutableIterable";
                            break;
                        case 34:
                            objArr[1] = "getMutableIterator";
                            break;
                        case 35:
                            objArr[1] = "getCollection";
                            break;
                        case FileLoader.LOCAL_RES /* 36 */:
                            objArr[1] = "getMutableCollection";
                            break;
                        case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
                            objArr[1] = "getList";
                            break;
                        case 38:
                            objArr[1] = "getMutableList";
                            break;
                        case 39:
                            objArr[1] = "getSet";
                            break;
                        case 40:
                            objArr[1] = "getMutableSet";
                            break;
                        case 41:
                            objArr[1] = "getMap";
                            break;
                        case 42:
                            objArr[1] = "getMutableMap";
                            break;
                        case CrashStatKey.ANR_BG_CRASH_TIMES /* 43 */:
                            objArr[1] = "getMapEntry";
                            break;
                        case CrashStatKey.ANR_FAKE_FG_TIMES /* 44 */:
                            objArr[1] = "getMutableMapEntry";
                            break;
                        case CrashStatKey.ANR_FAKE_BG_TIMES /* 45 */:
                            objArr[1] = "getListIterator";
                            break;
                        case CrashStatKey.UNEXP_CRASH_JAVA_TIMES /* 46 */:
                            objArr[1] = "getMutableListIterator";
                            break;
                        default:
                            switch (i) {
                                case 48:
                                    objArr[1] = "getBuiltInTypeByClassName";
                                    break;
                                case CrashStatKey.UNEXP_EXCESSIVE_RESOURCE_USAGE_TIMES /* 49 */:
                                    objArr[1] = "getNothingType";
                                    break;
                                case 50:
                                    objArr[1] = "getNullableNothingType";
                                    break;
                                case 51:
                                    objArr[1] = "getAnyType";
                                    break;
                                case 52:
                                    objArr[1] = "getNullableAnyType";
                                    break;
                                case 53:
                                    objArr[1] = "getDefaultBound";
                                    break;
                                default:
                                    switch (i) {
                                        case CrashStatKey.UNEXP_PERMISSION_CHANGE_TIMES /* 55 */:
                                            objArr[1] = "getPrimitiveKotlinType";
                                            break;
                                        case CrashStatKey.UNEXP_USER_REQUESTED_TIMES /* 56 */:
                                            objArr[1] = "getNumberType";
                                            break;
                                        case CrashStatKey.UNEXP_USER_STOPPED_TIMES /* 57 */:
                                            objArr[1] = "getByteType";
                                            break;
                                        case 58:
                                            objArr[1] = "getShortType";
                                            break;
                                        case EventCenter.EVENT_HONOR_STABILITY_ANR /* 59 */:
                                            objArr[1] = "getIntType";
                                            break;
                                        case 60:
                                            objArr[1] = "getLongType";
                                            break;
                                        case EventCenter.EVENT_HONOR_KILLED /* 61 */:
                                            objArr[1] = "getFloatType";
                                            break;
                                        case 62:
                                            objArr[1] = "getDoubleType";
                                            break;
                                        case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                                            objArr[1] = "getCharType";
                                            break;
                                        case 64:
                                            objArr[1] = "getBooleanType";
                                            break;
                                        case 65:
                                            objArr[1] = "getUnitType";
                                            break;
                                        case 66:
                                            objArr[1] = "getStringType";
                                            break;
                                        case 67:
                                            objArr[1] = "getIterableType";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "getAnnotationType";
        }
        switch (i) {
            case 1:
                objArr[2] = "setBuiltInsModule";
                break;
            case 2:
                objArr[2] = "setPostponedBuiltinsModuleComputation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case FileLoader.LOCAL_FILE /* 33 */:
            case 34:
            case 35:
            case FileLoader.LOCAL_RES /* 36 */:
            case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case CrashStatKey.ANR_BG_CRASH_TIMES /* 43 */:
            case CrashStatKey.ANR_FAKE_FG_TIMES /* 44 */:
            case CrashStatKey.ANR_FAKE_BG_TIMES /* 45 */:
            case CrashStatKey.UNEXP_CRASH_JAVA_TIMES /* 46 */:
            case 48:
            case CrashStatKey.UNEXP_EXCESSIVE_RESOURCE_USAGE_TIMES /* 49 */:
            case 50:
            case 51:
            case 52:
            case 53:
            case CrashStatKey.UNEXP_PERMISSION_CHANGE_TIMES /* 55 */:
            case CrashStatKey.UNEXP_USER_REQUESTED_TIMES /* 56 */:
            case CrashStatKey.UNEXP_USER_STOPPED_TIMES /* 57 */:
            case 58:
            case EventCenter.EVENT_HONOR_STABILITY_ANR /* 59 */:
            case 60:
            case EventCenter.EVENT_HONOR_KILLED /* 61 */:
            case 62:
            case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 74:
            case EventCenter.EVENT_CPU_LOAD /* 81 */:
            case 84:
            case 86:
            case 87:
                break;
            case 9:
                objArr[2] = "isBuiltIn";
                break;
            case 10:
                objArr[2] = "isUnderKotlinPackage";
                break;
            case 12:
                objArr[2] = "getBuiltInClassByFqName";
                break;
            case 14:
                objArr[2] = "getBuiltInClassByName";
                break;
            case 16:
                objArr[2] = "getPrimitiveClassDescriptor";
                break;
            case 17:
                objArr[2] = "getPrimitiveArrayClassDescriptor";
                break;
            case CrashStatKey.UNEXP_CRASH_NATIVE_TIMES /* 47 */:
                objArr[2] = "getBuiltInTypeByClassName";
                break;
            case 54:
                objArr[2] = "getPrimitiveKotlinType";
                break;
            case DiskCachePriority.TOP_USED_4 /* 68 */:
                objArr[2] = "getArrayElementType";
                break;
            case 70:
                objArr[2] = "getArrayElementTypeOrNull";
                break;
            case 71:
            case 72:
                objArr[2] = "getElementTypeForUnsignedArray";
                break;
            case 73:
                objArr[2] = "getPrimitiveArrayKotlinType";
                break;
            case 75:
                objArr[2] = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
                break;
            case 76:
            case 93:
                objArr[2] = "getPrimitiveType";
                break;
            case 77:
                objArr[2] = "getPrimitiveArrayType";
                break;
            case 78:
            case 79:
            case EventCenter.EVENT_CPU_HIGH_LOAD /* 80 */:
            case 82:
            case ScrollFrameCollector.MOVIE_JANK_FRAME_TIME /* 83 */:
                objArr[2] = "getArrayType";
                break;
            case DiskCachePriority.TOP_USED_5 /* 85 */:
                objArr[2] = "getEnumType";
                break;
            case 88:
                objArr[2] = "isArray";
                break;
            case 89:
            case EventCenter.EVENT_POWER_CONNECTED /* 90 */:
                objArr[2] = "isArrayOrPrimitiveArray";
                break;
            case EventCenter.EVENT_POWER_DISCONNECTED /* 91 */:
                objArr[2] = "isPrimitiveArray";
                break;
            case 92:
                objArr[2] = "getPrimitiveArrayElementType";
                break;
            case 94:
                objArr[2] = "isPrimitiveType";
                break;
            case 95:
                objArr[2] = "isPrimitiveTypeOrNullablePrimitiveType";
                break;
            case 96:
                objArr[2] = "isPrimitiveClass";
                break;
            case ExitType.UNEXP_FOREGROUND_CRASH /* 97 */:
            case ExitType.UNEXP_BACKGROUND_CRASH /* 98 */:
            case 99:
            case 100:
                objArr[2] = "isConstructedFromGivenClass";
                break;
            case 101:
            case 102:
                objArr[2] = "isTypeConstructorForGivenClass";
                break;
            case 103:
            case 104:
                objArr[2] = "classFqNameEquals";
                break;
            case 105:
            case 106:
                objArr[2] = "isNotNullConstructedFromGivenClass";
                break;
            case 107:
                objArr[2] = "isSpecialClassWithNoSupertypes";
                break;
            case ExitType.UNEXP_REASON_CRASH_JAVA /* 108 */:
            case ExitType.UNEXP_REASON_CRASH_NATIVE /* 109 */:
                objArr[2] = "isAny";
                break;
            case 110:
            case ExitType.UNEXP_REASON_FREEZER /* 112 */:
                objArr[2] = "isBoolean";
                break;
            case 111:
                objArr[2] = "isBooleanOrNullableBoolean";
                break;
            case ExitType.UNEXP_REASON_INITIALIZATION_FAILURE /* 113 */:
                objArr[2] = "isNumber";
                break;
            case ExitType.UNEXP_REASON_OTHER_KILLED_BY_SYSTEM /* 114 */:
                objArr[2] = "isChar";
                break;
            case ExitType.UNEXP_REASON_PACKAGE_STATE_CHANGE /* 115 */:
                objArr[2] = "isCharOrNullableChar";
                break;
            case ExitType.UNEXP_REASON_PACKAGE_UPDATED /* 116 */:
                objArr[2] = "isInt";
                break;
            case ExitType.UNEXP_REASON_PERMISSION_CHANGE /* 117 */:
                objArr[2] = "isByte";
                break;
            case ExitType.UNEXP_REASON_USER_REQUESTED /* 118 */:
                objArr[2] = "isLong";
                break;
            case ExitType.UNEXP_REASON_REASON_USER_STOPPED /* 119 */:
                objArr[2] = "isLongOrNullableLong";
                break;
            case ThreadSwitcher.WHAT_FPS /* 120 */:
                objArr[2] = "isShort";
                break;
            case ThreadSwitcher.WHAT_BLOCK_FPS /* 121 */:
                objArr[2] = "isFloat";
                break;
            case ThreadSwitcher.WHAT_HITCH_RATE /* 122 */:
                objArr[2] = "isFloatOrNullableFloat";
                break;
            case 123:
                objArr[2] = "isDouble";
                break;
            case 124:
                objArr[2] = "isUByte";
                break;
            case ScrollFrameCollector.MOVIE_BIG_JANK_FRAME_TIME /* 125 */:
                objArr[2] = "isUShort";
                break;
            case 126:
                objArr[2] = "isUInt";
                break;
            case 127:
                objArr[2] = "isULong";
                break;
            case 128:
                objArr[2] = "isUByteArray";
                break;
            case 129:
                objArr[2] = "isUShortArray";
                break;
            case 130:
                objArr[2] = "isUIntArray";
                break;
            case ThreadSwitcher.WHAT_ASYNC_LIFECYCLE_START /* 131 */:
                objArr[2] = "isULongArray";
                break;
            case ThreadSwitcher.WHAT_ASYNC_LIFECYCLE_RESUME /* 132 */:
                objArr[2] = "isUnsignedArrayType";
                break;
            case ThreadSwitcher.WHAT_ASYNC_LIFECYCLE_PAUSE /* 133 */:
                objArr[2] = "isDoubleOrNullableDouble";
                break;
            case ThreadSwitcher.WHAT_ASYNC_LIFECYCLE_STOP /* 134 */:
            case ThreadSwitcher.WHAT_ASYNC_LIFECYCLE_DESTROY /* 135 */:
                objArr[2] = "isConstructedFromGivenClassAndNotNullable";
                break;
            case 136:
                objArr[2] = "isNothing";
                break;
            case 137:
                objArr[2] = "isNullableNothing";
                break;
            case 138:
                objArr[2] = "isNothingOrNullableNothing";
                break;
            case 139:
                objArr[2] = "isAnyOrNullableAny";
                break;
            case TwitterAuthConfig.DEFAULT_AUTH_REQUEST_CODE /* 140 */:
                objArr[2] = "isNullableAny";
                break;
            case 141:
                objArr[2] = "isDefaultBound";
                break;
            case 142:
                objArr[2] = "isUnit";
                break;
            case 143:
                objArr[2] = "mayReturnNonUnitValue";
                break;
            case 144:
                objArr[2] = "isUnitOrNullableUnit";
                break;
            case 145:
                objArr[2] = "isBooleanOrSubtype";
                break;
            case 146:
                objArr[2] = "isMemberOfAny";
                break;
            case 147:
            case 148:
                objArr[2] = "isEnum";
                break;
            case 149:
            case 150:
                objArr[2] = "isComparable";
                break;
            case 151:
                objArr[2] = "isCollectionOrNullableCollection";
                break;
            case 152:
                objArr[2] = "isListOrNullableList";
                break;
            case 153:
                objArr[2] = "isSetOrNullableSet";
                break;
            case 154:
                objArr[2] = "isMapOrNullableMap";
                break;
            case 155:
                objArr[2] = "isIterableOrNullableIterable";
                break;
            case 156:
                objArr[2] = "isThrowableOrNullableThrowable";
                break;
            case 157:
                objArr[2] = "isThrowable";
                break;
            case 158:
                objArr[2] = "isKClass";
                break;
            case 159:
                objArr[2] = "isNonPrimitiveArray";
                break;
            case 160:
                objArr[2] = "isDeprecated";
                break;
            case 161:
                objArr[2] = "isNotNullOrNullableFunctionSupertype";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 11 && i != 13 && i != 15 && i != 69 && i != 74 && i != 81 && i != 84 && i != 86 && i != 87) {
            switch (i) {
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    switch (i) {
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case FileLoader.LOCAL_FILE /* 33 */:
                        case 34:
                        case 35:
                        case FileLoader.LOCAL_RES /* 36 */:
                        case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case CrashStatKey.ANR_BG_CRASH_TIMES /* 43 */:
                        case CrashStatKey.ANR_FAKE_FG_TIMES /* 44 */:
                        case CrashStatKey.ANR_FAKE_BG_TIMES /* 45 */:
                        case CrashStatKey.UNEXP_CRASH_JAVA_TIMES /* 46 */:
                            break;
                        default:
                            switch (i) {
                                case 48:
                                case CrashStatKey.UNEXP_EXCESSIVE_RESOURCE_USAGE_TIMES /* 49 */:
                                case 50:
                                case 51:
                                case 52:
                                case 53:
                                    break;
                                default:
                                    switch (i) {
                                        case CrashStatKey.UNEXP_PERMISSION_CHANGE_TIMES /* 55 */:
                                        case CrashStatKey.UNEXP_USER_REQUESTED_TIMES /* 56 */:
                                        case CrashStatKey.UNEXP_USER_STOPPED_TIMES /* 57 */:
                                        case 58:
                                        case EventCenter.EVENT_HONOR_STABILITY_ANR /* 59 */:
                                        case 60:
                                        case EventCenter.EVENT_HONOR_KILLED /* 61 */:
                                        case 62:
                                        case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
                                            break;
                                        default:
                                            throw new IllegalArgumentException(str2);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        throw new IllegalStateException(str2);
    }

    public static boolean b(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar, @NotNull kotlin.reflect.jvm.internal.impl.name.d dVar2) {
        if (dVar == null) {
            a(103);
            throw null;
        }
        if (dVar2 != null) {
            return dVar.getName().equals(dVar2.f()) && dVar2.equals(iw1.h.g(dVar));
        }
        a(104);
        throw null;
    }

    @Nullable
    public static PrimitiveType r(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.f fVar) {
        if (fVar == null) {
            a(77);
            throw null;
        }
        if (n.a.e0.contains(fVar.getName())) {
            return (PrimitiveType) n.a.g0.get(iw1.h.g(fVar));
        }
        return null;
    }

    @Nullable
    public static PrimitiveType t(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar) {
        if (dVar == null) {
            a(76);
            throw null;
        }
        if (n.a.d0.contains(dVar.getName())) {
            return (PrimitiveType) n.a.f0.get(iw1.h.g(dVar));
        }
        return null;
    }

    public static boolean x(@NotNull e0 e0Var) {
        if (e0Var != null) {
            return A(e0Var, n.a.a);
        }
        a(139);
        throw null;
    }

    public static boolean y(@NotNull e0 e0Var) {
        if (e0Var != null) {
            return A(e0Var, n.a.g);
        }
        a(88);
        throw null;
    }

    public static boolean z(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar) {
        if (iVar != null) {
            return iw1.h.i(iVar, c.class, false) != null;
        }
        a(9);
        throw null;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, kotlin.e] */
    public final void c(boolean z) {
        kotlin.reflect.jvm.internal.impl.name.f moduleName = e;
        kotlin.jvm.internal.i.f(moduleName, "moduleName");
        LockBasedStorageManager lockBasedStorageManager = this.d;
        h0 h0Var = new h0(moduleName, lockBasedStorageManager, this, 48);
        this.a = h0Var;
        b.a.getClass();
        h0Var.h = ((b) b.a.b.getValue()).a(lockBasedStorageManager, this.a, m(), p(), d(), z);
        h0 h0Var2 = this.a;
        h0Var2.getClass();
        List descriptors = kotlin.collections.o.z(new h0[]{h0Var2});
        kotlin.jvm.internal.i.f(descriptors, "descriptors");
        EmptySet friends = EmptySet.INSTANCE;
        kotlin.jvm.internal.i.f(friends, "friends");
        h0Var2.g = new tv1.e0(descriptors, friends, EmptyList.INSTANCE, friends);
    }

    @NotNull
    public sv1.a d() {
        return sv1.a.C0155a.a;
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.n0 e() {
        kotlin.reflect.jvm.internal.impl.types.n0 n0VarN = k("Any").n();
        if (n0VarN != null) {
            return n0VarN;
        }
        a(51);
        throw null;
    }

    @NotNull
    public final e0 f(@NotNull e0 e0Var) {
        if (e0Var == null) {
            a(68);
            throw null;
        }
        e0 e0VarG = g(e0Var);
        if (e0VarG != null) {
            return e0VarG;
        }
        throw new IllegalStateException("not array: " + e0Var);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    @Nullable
    public final e0 g(@NotNull e0 e0Var) {
        kotlin.reflect.jvm.internal.impl.name.b bVarF;
        kotlin.reflect.jvm.internal.impl.name.b bVar;
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarA;
        kotlin.reflect.jvm.internal.impl.types.n0 n0VarN;
        if (e0Var == null) {
            a(70);
            throw null;
        }
        if (!y(e0Var)) {
            s1 s1VarG = p1.g(e0Var, false);
            e0 e0Var2 = (e0) this.b.invoke().b.get(s1VarG);
            if (e0Var2 != null) {
                return e0Var2;
            }
            int i = iw1.h.a;
            kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = s1VarG.F0().b();
            z zVarE = fVarB == null ? null : iw1.h.e(fVarB);
            if (zVarE != null) {
                kotlin.reflect.jvm.internal.impl.descriptors.f fVarB2 = s1VarG.F0().b();
                if (fVarB2 == null) {
                    n0VarN = null;
                } else {
                    Set<kotlin.reflect.jvm.internal.impl.name.f> set = p.a;
                    kotlin.reflect.jvm.internal.impl.name.f name = fVarB2.getName();
                    kotlin.jvm.internal.i.f(name, "name");
                    if (!p.d.contains(name) || (bVarF = DescriptorUtilsKt.f(fVarB2)) == null || (bVar = p.b.get(bVarF)) == null || (dVarA = FindClassInModuleKt.a(zVarE, bVar)) == null) {
                        n0VarN = null;
                    } else {
                        n0VarN = dVarA.n();
                    }
                }
                if (n0VarN != null) {
                    return n0VarN;
                }
            }
        } else if (e0Var.D0().size() == 1) {
            return e0Var.D0().get(0).getType();
        }
        return null;
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.n0 h(@NotNull Variance variance, @NotNull e0 e0Var, @NotNull rv1.g gVar) {
        if (variance == null) {
            a(78);
            throw null;
        }
        if (e0Var != null) {
            return kotlin.reflect.jvm.internal.impl.types.h0.b(d1.b(gVar), k("Array"), Collections.singletonList(new k1(e0Var, variance)));
        }
        a(79);
        throw null;
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.n0 i(@NotNull Variance variance, @NotNull s1 s1Var) {
        if (variance == null) {
            a(82);
            throw null;
        }
        if (s1Var != null) {
            return h(variance, s1Var, rv1.g.a.a);
        }
        a(83);
        throw null;
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.d j(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar) {
        if (cVar == null) {
            a(12);
            throw null;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarB = kotlin.reflect.jvm.internal.impl.descriptors.o.b(l(), cVar, NoLookupLocation.FROM_BUILTINS);
        if (dVarB != null) {
            return dVarB;
        }
        a(13);
        throw null;
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.d k(@NotNull String str) {
        if (str != null) {
            return (kotlin.reflect.jvm.internal.impl.descriptors.d) ((LockBasedStorageManager.k) this.c).invoke(kotlin.reflect.jvm.internal.impl.name.f.i(str));
        }
        a(14);
        throw null;
    }

    @NotNull
    public final h0 l() {
        this.a.getClass();
        h0 h0Var = this.a;
        if (h0Var != null) {
            return h0Var;
        }
        a(7);
        throw null;
    }

    @NotNull
    public Iterable<sv1.b> m() {
        List listSingletonList = Collections.singletonList(new kotlin.reflect.jvm.internal.impl.builtins.functions.a(this.d, l()));
        if (listSingletonList != null) {
            return listSingletonList;
        }
        a(5);
        throw null;
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.n0 n() {
        kotlin.reflect.jvm.internal.impl.types.n0 n0VarN = k("Nothing").n();
        if (n0VarN != null) {
            return n0VarN;
        }
        a(49);
        throw null;
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.n0 o() {
        kotlin.reflect.jvm.internal.impl.types.n0 n0VarJ0 = e().J0(true);
        if (n0VarJ0 != null) {
            return n0VarJ0;
        }
        a(52);
        throw null;
    }

    @NotNull
    public sv1.c p() {
        return sv1.c.b.a;
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.n0 q(@NotNull PrimitiveType primitiveType) {
        if (primitiveType == null) {
            a(73);
            throw null;
        }
        kotlin.reflect.jvm.internal.impl.types.n0 n0Var = (kotlin.reflect.jvm.internal.impl.types.n0) this.b.invoke().a.get(primitiveType);
        if (n0Var != null) {
            return n0Var;
        }
        a(74);
        throw null;
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.n0 s(@NotNull PrimitiveType primitiveType) {
        if (primitiveType == null) {
            a(54);
            throw null;
        }
        kotlin.reflect.jvm.internal.impl.types.n0 n0VarN = k(primitiveType.getTypeName().b()).n();
        if (n0VarN != null) {
            return n0VarN;
        }
        a(55);
        throw null;
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.n0 u() {
        kotlin.reflect.jvm.internal.impl.types.n0 n0VarN = k("String").n();
        if (n0VarN != null) {
            return n0VarN;
        }
        a(66);
        throw null;
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.d v(int i) {
        return j(n.f.a(kotlin.reflect.jvm.internal.impl.name.f.i(kotlin.reflect.jvm.internal.impl.builtins.functions.e.d.c.b + i)));
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.n0 w() {
        kotlin.reflect.jvm.internal.impl.types.n0 n0VarN = k("Unit").n();
        if (n0VarN != null) {
            return n0VarN;
        }
        a(65);
        throw null;
    }
}
