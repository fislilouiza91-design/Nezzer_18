package kotlin.reflect.jvm.internal.impl.resolve;

import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import com.taobao.metrickit.event.EventCenter;
import com.taobao.monitor.impl.data.fps.ScrollFrameCollector;
import com.taobao.pexode.mimetype.MimeTypeCheckUtil;
import com.taobao.phenix.cache.disk.DiskCachePriority;
import com.taobao.phenix.loader.file.FileLoader;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import com.uc.crashsdk.export.CrashStatKey;
import com.uc.crashsdk.export.ExitType;
import com.uc.webview.export.extension.UCCore;
import iw1.h;
import iw1.k;
import iw1.l;
import iw1.m;
import iw1.n;
import iw1.o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.ServiceLoader;
import kotlin.Pair;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.descriptors.n0;
import kotlin.reflect.jvm.internal.impl.descriptors.p;
import kotlin.reflect.jvm.internal.impl.descriptors.p0;
import kotlin.reflect.jvm.internal.impl.descriptors.q;
import kotlin.reflect.jvm.internal.impl.descriptors.q0;
import kotlin.reflect.jvm.internal.impl.descriptors.t;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.a0;
import kotlin.reflect.jvm.internal.impl.types.checker.d;
import kotlin.reflect.jvm.internal.impl.types.checker.e;
import kotlin.reflect.jvm.internal.impl.types.checker.f;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv1.l0;
import tv1.m0;
import tv1.z;
import xw1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class OverridingUtil {
    public static final List<ExternalOverridabilityCondition> d = y.i0(ServiceLoader.load(ExternalOverridabilityCondition.class, ExternalOverridabilityCondition.class.getClassLoader()));
    public static final OverridingUtil e;
    public static final a f;
    public final f.a a;
    public final e.a b;
    public final d.a c;

    public static class OverrideCompatibilityInfo {
        public static final OverrideCompatibilityInfo c = new OverrideCompatibilityInfo(Result.OVERRIDABLE, "SUCCESS");
        public final Result a;
        public final String b;

        public enum Result {
            OVERRIDABLE,
            INCOMPATIBLE,
            CONFLICT
        }

        public OverrideCompatibilityInfo(@NotNull Result result, @NotNull String str) {
            if (result == null) {
                a(3);
                throw null;
            }
            this.a = result;
            this.b = str;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0031  */
        public static /* synthetic */ void a(int i) {
            String str = (i == 1 || i == 2 || i == 3 || i == 4) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[(i == 1 || i == 2 || i == 3 || i == 4) ? 3 : 2];
            if (i == 1 || i == 2) {
                objArr[0] = "debugMessage";
            } else if (i == 3) {
                objArr[0] = "success";
            } else if (i != 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
            } else {
                objArr[0] = "debugMessage";
            }
            switch (i) {
                case 1:
                case 2:
                case 3:
                case 4:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
                    break;
                case 5:
                    objArr[1] = "getResult";
                    break;
                case 6:
                    objArr[1] = "getDebugMessage";
                    break;
                default:
                    objArr[1] = "success";
                    break;
            }
            if (i == 1) {
                objArr[2] = "incompatible";
            } else if (i == 2) {
                objArr[2] = "conflict";
            } else if (i == 3 || i == 4) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i != 1 && i != 2 && i != 3 && i != 4) {
                throw new IllegalStateException(str2);
            }
            throw new IllegalArgumentException(str2);
        }

        @NotNull
        public static OverrideCompatibilityInfo c(@NotNull String str) {
            return new OverrideCompatibilityInfo(Result.INCOMPATIBLE, str);
        }

        @NotNull
        public final Result b() {
            Result result = this.a;
            if (result != null) {
                return result;
            }
            a(5);
            throw null;
        }

        public final String toString() {
            return this.a + ": " + this.b;
        }
    }

    public static class a implements d.a {
        public static /* synthetic */ void b(int i) {
            Object[] objArr = new Object[3];
            if (i != 1) {
                objArr[0] = "a";
            } else {
                objArr[0] = "b";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
            objArr[2] = "equals";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.d.a
        public final boolean a(@NotNull e1 e1Var, @NotNull e1 e1Var2) {
            if (e1Var == null) {
                b(0);
                throw null;
            }
            if (e1Var2 != null) {
                return e1Var.equals(e1Var2);
            }
            b(1);
            throw null;
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[Modality.values().length];
            c = iArr;
            try {
                iArr[Modality.FINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[Modality.SEALED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                c[Modality.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                c[Modality.ABSTRACT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[OverrideCompatibilityInfo.Result.values().length];
            b = iArr2;
            try {
                iArr2[OverrideCompatibilityInfo.Result.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[OverrideCompatibilityInfo.Result.CONFLICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[OverrideCompatibilityInfo.Result.INCOMPATIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[ExternalOverridabilityCondition.Result.values().length];
            a = iArr3;
            try {
                iArr3[ExternalOverridabilityCondition.Result.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[ExternalOverridabilityCondition.Result.INCOMPATIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[ExternalOverridabilityCondition.Result.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    static {
        a aVar = new a();
        f = aVar;
        e = new OverridingUtil(aVar, f.a.a, e.a.a);
    }

    public OverridingUtil(@NotNull d.a aVar, @NotNull f.a aVar2, @NotNull e.a aVar3) {
        if (aVar == null) {
            a(5);
            throw null;
        }
        if (aVar2 == null) {
            a(6);
            throw null;
        }
        if (aVar3 == null) {
            a(7);
            throw null;
        }
        this.c = aVar;
        this.a = aVar2;
        this.b = aVar3;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:33:0x0058 A[FALL_THROUGH] */
    public static /* synthetic */ void a(int i) {
        String str;
        int i2;
        if (i != 11 && i != 12 && i != 16 && i != 21 && i != 93 && i != 96 && i != 101 && i != 42 && i != 43) {
            switch (i) {
                default:
                    switch (i) {
                        default:
                            switch (i) {
                                default:
                                    switch (i) {
                                        case 88:
                                        case 89:
                                        case EventCenter.EVENT_POWER_CONNECTED /* 90 */:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 78:
                                case 79:
                                case EventCenter.EVENT_CPU_HIGH_LOAD /* 80 */:
                                case EventCenter.EVENT_CPU_LOAD /* 81 */:
                                case 82:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 30:
                        case 31:
                        case 32:
                        case FileLoader.LOCAL_FILE /* 33 */:
                        case 34:
                        case 35:
                        case FileLoader.LOCAL_RES /* 36 */:
                        case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 24:
                case 25:
                case 26:
                case 27:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 11 && i != 12 && i != 16 && i != 21 && i != 93 && i != 96 && i != 101 && i != 42 && i != 43) {
            switch (i) {
                default:
                    switch (i) {
                        default:
                            switch (i) {
                                default:
                                    switch (i) {
                                        case 88:
                                        case 89:
                                        case EventCenter.EVENT_POWER_CONNECTED /* 90 */:
                                            break;
                                        default:
                                            i2 = 3;
                                            break;
                                    }
                                case 78:
                                case 79:
                                case EventCenter.EVENT_CPU_HIGH_LOAD /* 80 */:
                                case EventCenter.EVENT_CPU_LOAD /* 81 */:
                                case 82:
                                    i2 = 2;
                                    break;
                            }
                        case 30:
                        case 31:
                        case 32:
                        case FileLoader.LOCAL_FILE /* 33 */:
                        case 34:
                        case 35:
                        case FileLoader.LOCAL_RES /* 36 */:
                        case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
                            i2 = 2;
                            break;
                    }
                case 24:
                case 25:
                case 26:
                case 27:
                    i2 = 2;
                    break;
            }
        } else {
            i2 = 2;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
            case 7:
                objArr[0] = "kotlinTypePreparator";
                break;
            case 2:
                objArr[0] = "customSubtype";
                break;
            case 3:
            case 6:
            default:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 4:
                objArr[0] = "equalityAxioms";
                break;
            case 5:
                objArr[0] = "axioms";
                break;
            case 8:
            case 9:
                objArr[0] = "candidateSet";
                break;
            case 10:
                objArr[0] = "transformFirst";
                break;
            case 11:
            case 12:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 30:
            case 31:
            case 32:
            case FileLoader.LOCAL_FILE /* 33 */:
            case 34:
            case 35:
            case FileLoader.LOCAL_RES /* 36 */:
            case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
            case 42:
            case CrashStatKey.ANR_BG_CRASH_TIMES /* 43 */:
            case 78:
            case 79:
            case EventCenter.EVENT_CPU_HIGH_LOAD /* 80 */:
            case EventCenter.EVENT_CPU_LOAD /* 81 */:
            case 82:
            case 88:
            case 89:
            case EventCenter.EVENT_POWER_CONNECTED /* 90 */:
            case 93:
            case 96:
            case 101:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                break;
            case 13:
                objArr[0] = "f";
                break;
            case 14:
                objArr[0] = "g";
                break;
            case 15:
            case 17:
                objArr[0] = "descriptor";
                break;
            case 18:
                objArr[0] = MtopConnection.KEY_RESULT;
                break;
            case 19:
            case 22:
            case 28:
            case 38:
                objArr[0] = "superDescriptor";
                break;
            case 20:
            case 23:
            case 29:
            case 39:
                objArr[0] = "subDescriptor";
                break;
            case 40:
                objArr[0] = "firstParameters";
                break;
            case 41:
                objArr[0] = "secondParameters";
                break;
            case CrashStatKey.ANR_FAKE_FG_TIMES /* 44 */:
                objArr[0] = "typeInSuper";
                break;
            case CrashStatKey.ANR_FAKE_BG_TIMES /* 45 */:
                objArr[0] = "typeInSub";
                break;
            case CrashStatKey.UNEXP_CRASH_JAVA_TIMES /* 46 */:
            case CrashStatKey.UNEXP_EXCESSIVE_RESOURCE_USAGE_TIMES /* 49 */:
            case 75:
                objArr[0] = "typeCheckerState";
                break;
            case CrashStatKey.UNEXP_CRASH_NATIVE_TIMES /* 47 */:
                objArr[0] = "superTypeParameter";
                break;
            case 48:
                objArr[0] = "subTypeParameter";
                break;
            case 50:
                objArr[0] = OfficialTabModelKey.NAME;
                break;
            case 51:
                objArr[0] = "membersFromSupertypes";
                break;
            case 52:
                objArr[0] = "membersFromCurrent";
                break;
            case 53:
            case EventCenter.EVENT_HONOR_STABILITY_ANR /* 59 */:
            case 62:
            case 84:
            case 87:
            case 94:
                objArr[0] = "current";
                break;
            case 54:
            case 60:
            case 64:
            case DiskCachePriority.TOP_USED_5 /* 85 */:
            case 104:
                objArr[0] = "strategy";
                break;
            case CrashStatKey.UNEXP_PERMISSION_CHANGE_TIMES /* 55 */:
                objArr[0] = "overriding";
                break;
            case CrashStatKey.UNEXP_USER_REQUESTED_TIMES /* 56 */:
                objArr[0] = "fromSuper";
                break;
            case CrashStatKey.UNEXP_USER_STOPPED_TIMES /* 57 */:
                objArr[0] = "fromCurrent";
                break;
            case 58:
                objArr[0] = "descriptorsFromSuper";
                break;
            case EventCenter.EVENT_HONOR_KILLED /* 61 */:
            case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                objArr[0] = "notOverridden";
                break;
            case 65:
            case 67:
            case 71:
                objArr[0] = "a";
                break;
            case 66:
            case DiskCachePriority.TOP_USED_4 /* 68 */:
            case 73:
                objArr[0] = "b";
                break;
            case 69:
                objArr[0] = "candidate";
                break;
            case 70:
            case 86:
            case EventCenter.EVENT_POWER_DISCONNECTED /* 91 */:
            case 107:
                objArr[0] = "descriptors";
                break;
            case 72:
                objArr[0] = "aReturnType";
                break;
            case 74:
                objArr[0] = "bReturnType";
                break;
            case 76:
            case ScrollFrameCollector.MOVIE_JANK_FRAME_TIME /* 83 */:
                objArr[0] = "overridables";
                break;
            case 77:
            case 99:
                objArr[0] = "descriptorByHandle";
                break;
            case 92:
                objArr[0] = "classModality";
                break;
            case 95:
                objArr[0] = "toFilter";
                break;
            case ExitType.UNEXP_FOREGROUND_CRASH /* 97 */:
            case 102:
                objArr[0] = "overrider";
                break;
            case ExitType.UNEXP_BACKGROUND_CRASH /* 98 */:
            case 103:
                objArr[0] = "extractFrom";
                break;
            case 100:
                objArr[0] = "onConflict";
                break;
            case 105:
            case 106:
                objArr[0] = "memberDescriptor";
                break;
        }
        if (i == 11 || i == 12) {
            objArr[1] = "filterOverrides";
        } else if (i == 16) {
            objArr[1] = "getOverriddenDeclarations";
        } else if (i == 21) {
            objArr[1] = "isOverridableBy";
        } else if (i == 93) {
            objArr[1] = "getMinimalModality";
        } else if (i == 96) {
            objArr[1] = "filterVisibleFakeOverrides";
        } else if (i == 101) {
            objArr[1] = "extractMembersOverridableInBothWays";
        } else if (i != 42 && i != 43) {
            switch (i) {
                case 24:
                case 25:
                case 26:
                case 27:
                    objArr[1] = "isOverridableBy";
                    break;
                default:
                    switch (i) {
                        case 30:
                        case 31:
                        case 32:
                        case FileLoader.LOCAL_FILE /* 33 */:
                        case 34:
                        case 35:
                        case FileLoader.LOCAL_RES /* 36 */:
                        case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
                            objArr[1] = "isOverridableByWithoutExternalConditions";
                            break;
                        default:
                            switch (i) {
                                case 78:
                                case 79:
                                case EventCenter.EVENT_CPU_HIGH_LOAD /* 80 */:
                                case EventCenter.EVENT_CPU_LOAD /* 81 */:
                                case 82:
                                    objArr[1] = "selectMostSpecificMember";
                                    break;
                                default:
                                    switch (i) {
                                        case 88:
                                        case 89:
                                        case EventCenter.EVENT_POWER_CONNECTED /* 90 */:
                                            objArr[1] = "determineModalityForFakeOverride";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "createTypeCheckerState";
        }
        switch (i) {
            case 1:
            case 2:
                objArr[2] = "createWithTypePreparatorAndCustomSubtype";
                break;
            case 3:
            case 4:
                objArr[2] = "create";
                break;
            case 5:
            case 6:
            case 7:
                objArr[2] = "<init>";
                break;
            case 8:
                objArr[2] = "filterOutOverridden";
                break;
            case 9:
            case 10:
                objArr[2] = "filterOverrides";
                break;
            case 11:
            case 12:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 30:
            case 31:
            case 32:
            case FileLoader.LOCAL_FILE /* 33 */:
            case 34:
            case 35:
            case FileLoader.LOCAL_RES /* 36 */:
            case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
            case 42:
            case CrashStatKey.ANR_BG_CRASH_TIMES /* 43 */:
            case 78:
            case 79:
            case EventCenter.EVENT_CPU_HIGH_LOAD /* 80 */:
            case EventCenter.EVENT_CPU_LOAD /* 81 */:
            case 82:
            case 88:
            case 89:
            case EventCenter.EVENT_POWER_CONNECTED /* 90 */:
            case 93:
            case 96:
            case 101:
                break;
            case 13:
            case 14:
                objArr[2] = "overrides";
                break;
            case 15:
                objArr[2] = "getOverriddenDeclarations";
                break;
            case 17:
            case 18:
                objArr[2] = "collectOverriddenDeclarations";
                break;
            case 19:
            case 20:
            case 22:
            case 23:
                objArr[2] = "isOverridableBy";
                break;
            case 28:
            case 29:
                objArr[2] = "isOverridableByWithoutExternalConditions";
                break;
            case 38:
            case 39:
                objArr[2] = "getBasicOverridabilityProblem";
                break;
            case 40:
            case 41:
                objArr[2] = "createTypeCheckerState";
                break;
            case CrashStatKey.ANR_FAKE_FG_TIMES /* 44 */:
            case CrashStatKey.ANR_FAKE_BG_TIMES /* 45 */:
            case CrashStatKey.UNEXP_CRASH_JAVA_TIMES /* 46 */:
                objArr[2] = "areTypesEquivalent";
                break;
            case CrashStatKey.UNEXP_CRASH_NATIVE_TIMES /* 47 */:
            case 48:
            case CrashStatKey.UNEXP_EXCESSIVE_RESOURCE_USAGE_TIMES /* 49 */:
                objArr[2] = "areTypeParametersEquivalent";
                break;
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
                objArr[2] = "generateOverridesInFunctionGroup";
                break;
            case CrashStatKey.UNEXP_PERMISSION_CHANGE_TIMES /* 55 */:
            case CrashStatKey.UNEXP_USER_REQUESTED_TIMES /* 56 */:
                objArr[2] = "isVisibleForOverride";
                break;
            case CrashStatKey.UNEXP_USER_STOPPED_TIMES /* 57 */:
            case 58:
            case EventCenter.EVENT_HONOR_STABILITY_ANR /* 59 */:
            case 60:
                objArr[2] = "extractAndBindOverridesForMember";
                break;
            case EventCenter.EVENT_HONOR_KILLED /* 61 */:
                objArr[2] = "allHasSameContainingDeclaration";
                break;
            case 62:
            case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
            case 64:
                objArr[2] = "createAndBindFakeOverrides";
                break;
            case 65:
            case 66:
                objArr[2] = "isMoreSpecific";
                break;
            case 67:
            case DiskCachePriority.TOP_USED_4 /* 68 */:
                objArr[2] = "isVisibilityMoreSpecific";
                break;
            case 69:
            case 70:
                objArr[2] = "isMoreSpecificThenAllOf";
                break;
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
                objArr[2] = "isReturnTypeMoreSpecific";
                break;
            case 76:
            case 77:
                objArr[2] = "selectMostSpecificMember";
                break;
            case ScrollFrameCollector.MOVIE_JANK_FRAME_TIME /* 83 */:
            case 84:
            case DiskCachePriority.TOP_USED_5 /* 85 */:
                objArr[2] = "createAndBindFakeOverride";
                break;
            case 86:
            case 87:
                objArr[2] = "determineModalityForFakeOverride";
                break;
            case EventCenter.EVENT_POWER_DISCONNECTED /* 91 */:
            case 92:
                objArr[2] = "getMinimalModality";
                break;
            case 94:
            case 95:
                objArr[2] = "filterVisibleFakeOverrides";
                break;
            case ExitType.UNEXP_FOREGROUND_CRASH /* 97 */:
            case ExitType.UNEXP_BACKGROUND_CRASH /* 98 */:
            case 99:
            case 100:
            case 102:
            case 103:
            case 104:
                objArr[2] = "extractMembersOverridableInBothWays";
                break;
            case 105:
                objArr[2] = "resolveUnknownVisibilityForMember";
                break;
            case 106:
                objArr[2] = "computeVisibilityToInherit";
                break;
            case 107:
                objArr[2] = "findMaxVisibility";
                break;
            default:
                objArr[2] = "createWithTypeRefiner";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 11 && i != 12 && i != 16 && i != 21 && i != 93 && i != 96 && i != 101 && i != 42 && i != 43) {
            switch (i) {
                case 24:
                case 25:
                case 26:
                case 27:
                    break;
                default:
                    switch (i) {
                        case 30:
                        case 31:
                        case 32:
                        case FileLoader.LOCAL_FILE /* 33 */:
                        case 34:
                        case 35:
                        case FileLoader.LOCAL_RES /* 36 */:
                        case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
                            break;
                        default:
                            switch (i) {
                                case 78:
                                case 79:
                                case EventCenter.EVENT_CPU_HIGH_LOAD /* 80 */:
                                case EventCenter.EVENT_CPU_LOAD /* 81 */:
                                case 82:
                                    break;
                                default:
                                    switch (i) {
                                        case 88:
                                        case 89:
                                        case EventCenter.EVENT_POWER_CONNECTED /* 90 */:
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

    public static boolean b(@NotNull e0 e0Var, @NotNull e0 e0Var2, @NotNull TypeCheckerState typeCheckerState) {
        if (e0Var == null) {
            a(44);
            throw null;
        }
        if (e0Var2 == null) {
            a(45);
            throw null;
        }
        if (i0.a(e0Var) && i0.a(e0Var2)) {
            return true;
        }
        return kotlin.reflect.jvm.internal.impl.types.f.e(typeCheckerState, e0Var.I0(), e0Var2.I0());
    }

    public static void c(@NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull LinkedHashSet linkedHashSet) {
        if (callableMemberDescriptor == null) {
            a(17);
            throw null;
        }
        if (callableMemberDescriptor.getKind().isReal()) {
            linkedHashSet.add(callableMemberDescriptor);
            return;
        }
        if (callableMemberDescriptor.k().isEmpty()) {
            throw new IllegalStateException("No overridden descriptors found for (fake override) " + callableMemberDescriptor);
        }
        Iterator<? extends CallableMemberDescriptor> it = callableMemberDescriptor.k().iterator();
        while (it.hasNext()) {
            c(it.next(), linkedHashSet);
        }
    }

    public static ArrayList d(kotlin.reflect.jvm.internal.impl.descriptors.a aVar) {
        q0 q0VarJ = aVar.J();
        ArrayList arrayList = new ArrayList();
        if (q0VarJ != null) {
            arrayList.add(q0VarJ.getType());
        }
        Iterator<f1> it = aVar.e().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getType());
        }
        return arrayList;
    }

    public static void e(@NotNull Collection collection, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar, @NotNull k kVar) {
        Modality modalityP;
        if (collection == null) {
            a(83);
            throw null;
        }
        if (dVar == null) {
            a(84);
            throw null;
        }
        m mVar = new m(dVar, 0);
        Collection collection2 = collection;
        i.f(collection2, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection2) {
            if (((Boolean) mVar.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        if (!zIsEmpty) {
            collection = arrayList;
        }
        Iterator it = collection.iterator();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            if (!it.hasNext()) {
                if (dVar.b0() && dVar.p() != Modality.ABSTRACT && dVar.p() != Modality.SEALED) {
                    z = true;
                }
                if (z2 && !z3) {
                    modalityP = Modality.OPEN;
                    if (modalityP != null) {
                        break;
                    }
                    a(89);
                    throw null;
                }
                if (!z2 && z3) {
                    modalityP = z ? dVar.p() : Modality.ABSTRACT;
                    if (modalityP != null) {
                        break;
                    }
                    a(90);
                    throw null;
                }
                HashSet<CallableMemberDescriptor> hashSet = new HashSet();
                for (CallableMemberDescriptor callableMemberDescriptor : collection) {
                    if (callableMemberDescriptor == null) {
                        a(15);
                        throw null;
                    }
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    c(callableMemberDescriptor, linkedHashSet);
                    hashSet.addAll(linkedHashSet);
                }
                if (!hashSet.isEmpty()) {
                }
                if (hashSet.size() > 1) {
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    for (Object obj2 : hashSet) {
                        Iterator it2 = linkedHashSet2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                linkedHashSet2.add(obj2);
                                break;
                            }
                            Pair pair = new Pair((kotlin.reflect.jvm.internal.impl.descriptors.a) obj2, (kotlin.reflect.jvm.internal.impl.descriptors.a) it2.next());
                            kotlin.reflect.jvm.internal.impl.descriptors.a aVar = (kotlin.reflect.jvm.internal.impl.descriptors.a) pair.component1();
                            kotlin.reflect.jvm.internal.impl.descriptors.a aVar2 = (kotlin.reflect.jvm.internal.impl.descriptors.a) pair.component2();
                            if (!q(aVar, aVar2)) {
                                if (q(aVar2, aVar)) {
                                    break;
                                }
                            } else {
                                it2.remove();
                            }
                        }
                    }
                    hashSet = linkedHashSet2;
                }
                Modality modalityP2 = dVar.p();
                if (modalityP2 == null) {
                    a(92);
                    throw null;
                }
                Modality modality = Modality.ABSTRACT;
                for (CallableMemberDescriptor callableMemberDescriptor2 : hashSet) {
                    Modality modalityP3 = (z && callableMemberDescriptor2.p() == Modality.ABSTRACT) ? modalityP2 : callableMemberDescriptor2.p();
                    if (modalityP3.compareTo(modality) < 0) {
                        modality = modalityP3;
                    }
                }
                if (modality != null) {
                    modalityP = modality;
                    break;
                } else {
                    a(93);
                    throw null;
                }
            }
            CallableMemberDescriptor callableMemberDescriptor3 = (CallableMemberDescriptor) it.next();
            int i = b.c[callableMemberDescriptor3.p().ordinal()];
            if (i == 1) {
                modalityP = Modality.FINAL;
                if (modalityP != null) {
                    break;
                }
                a(88);
                throw null;
            }
            if (i == 2) {
                throw new IllegalStateException("Member cannot have SEALED modality: " + callableMemberDescriptor3);
            }
            if (i == 3) {
                z2 = true;
            } else if (i == 4) {
                z3 = true;
            }
        }
        CallableMemberDescriptor callableMemberDescriptorK0 = ((CallableMemberDescriptor) s(collection, new l())).k0(dVar, modalityP, zIsEmpty ? p.h : p.g, CallableMemberDescriptor.Kind.FAKE_OVERRIDE);
        kVar.c(callableMemberDescriptorK0, collection);
        kVar.a(callableMemberDescriptorK0);
    }

    @NotNull
    public static ArrayList g(@NotNull Object obj, @NotNull LinkedList linkedList, @NotNull kv1.l lVar, @NotNull kv1.l lVar2) {
        if (obj == null) {
            a(97);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj);
        kotlin.reflect.jvm.internal.impl.descriptors.a aVar = (kotlin.reflect.jvm.internal.impl.descriptors.a) lVar.invoke(obj);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.reflect.jvm.internal.impl.descriptors.a aVar2 = (kotlin.reflect.jvm.internal.impl.descriptors.a) lVar.invoke(next);
            if (obj == next) {
                it.remove();
            } else {
                OverrideCompatibilityInfo.Result resultJ = j(aVar, aVar2);
                if (resultJ == OverrideCompatibilityInfo.Result.OVERRIDABLE) {
                    arrayList.add(next);
                    it.remove();
                } else if (resultJ == OverrideCompatibilityInfo.Result.CONFLICT) {
                    lVar2.invoke(next);
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    @Nullable
    public static OverrideCompatibilityInfo i(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.a aVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.a aVar2) {
        boolean z;
        OverrideCompatibilityInfo overrideCompatibilityInfoC;
        if (aVar == null) {
            a(38);
            throw null;
        }
        if (aVar2 == null) {
            a(39);
            throw null;
        }
        boolean z2 = aVar instanceof t;
        if ((z2 && !(aVar2 instanceof t)) || (((z = aVar instanceof n0)) && !(aVar2 instanceof n0))) {
            return OverrideCompatibilityInfo.c("Member kind mismatch");
        }
        if (!z2 && !z) {
            throw new IllegalArgumentException("This type of CallableDescriptor cannot be checked for overridability: " + aVar);
        }
        if (!aVar.getName().equals(aVar2.getName())) {
            return OverrideCompatibilityInfo.c("Name mismatch");
        }
        if ((aVar.J() == null) != (aVar2.J() == null)) {
            overrideCompatibilityInfoC = OverrideCompatibilityInfo.c("Receiver presence mismatch");
        } else {
            overrideCompatibilityInfoC = aVar.e().size() != aVar2.e().size() ? OverrideCompatibilityInfo.c("Value parameter number mismatch") : null;
        }
        if (overrideCompatibilityInfoC != null) {
            return overrideCompatibilityInfoC;
        }
        return null;
    }

    @Nullable
    public static OverrideCompatibilityInfo.Result j(kotlin.reflect.jvm.internal.impl.descriptors.a aVar, kotlin.reflect.jvm.internal.impl.descriptors.a aVar2) {
        OverridingUtil overridingUtil = e;
        OverrideCompatibilityInfo.Result resultB = overridingUtil.l(aVar2, aVar, null).b();
        OverrideCompatibilityInfo.Result resultB2 = overridingUtil.m(aVar, aVar2, null, false).b();
        OverrideCompatibilityInfo.Result result = OverrideCompatibilityInfo.Result.OVERRIDABLE;
        if (resultB == result && resultB2 == result) {
            return result;
        }
        OverrideCompatibilityInfo.Result result2 = OverrideCompatibilityInfo.Result.CONFLICT;
        return (resultB == result2 || resultB2 == result2) ? result2 : OverrideCompatibilityInfo.Result.INCOMPATIBLE;
    }

    public static boolean k(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.a aVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.a aVar2) {
        if (aVar == null) {
            a(65);
            throw null;
        }
        if (aVar2 == null) {
            a(66);
            throw null;
        }
        e0 returnType = aVar.getReturnType();
        e0 returnType2 = aVar2.getReturnType();
        if (!p(aVar, aVar2)) {
            return false;
        }
        TypeCheckerState typeCheckerStateF = e.f(aVar.getTypeParameters(), aVar2.getTypeParameters());
        if (aVar instanceof t) {
            return o(aVar, returnType, aVar2, returnType2, typeCheckerStateF);
        }
        if (!(aVar instanceof n0)) {
            throw new IllegalArgumentException("Unexpected callable: " + aVar.getClass());
        }
        n0 n0Var = (n0) aVar;
        n0 n0Var2 = (n0) aVar2;
        p0 setter = n0Var.getSetter();
        p0 setter2 = n0Var2.getSetter();
        if (!((setter == null || setter2 == null) ? true : p(setter, setter2))) {
            return false;
        }
        if (n0Var.I() && n0Var2.I()) {
            return kotlin.reflect.jvm.internal.impl.types.f.e(typeCheckerStateF, returnType.I0(), returnType2.I0());
        }
        return (n0Var.I() || !n0Var2.I()) && o(aVar, returnType, aVar2, returnType2, typeCheckerStateF);
    }

    public static boolean o(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.a aVar, @NotNull e0 e0Var, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.a aVar2, @NotNull e0 e0Var2, @NotNull TypeCheckerState typeCheckerState) {
        if (aVar == null) {
            a(71);
            throw null;
        }
        if (e0Var == null) {
            a(72);
            throw null;
        }
        if (aVar2 == null) {
            a(73);
            throw null;
        }
        if (e0Var2 != null) {
            return kotlin.reflect.jvm.internal.impl.types.f.i(kotlin.reflect.jvm.internal.impl.types.f.a, typeCheckerState, e0Var.I0(), e0Var2.I0());
        }
        a(74);
        throw null;
    }

    public static boolean p(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.a aVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.a aVar2) {
        if (aVar == null) {
            a(67);
            throw null;
        }
        if (aVar2 != null) {
            Integer numB = p.b(aVar.getVisibility(), aVar2.getVisibility());
            return numB == null || numB.intValue() >= 0;
        }
        a(68);
        throw null;
    }

    public static boolean q(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.a aVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.a aVar2) {
        if (aVar == null) {
            a(13);
            throw null;
        }
        if (aVar2 == null) {
            a(14);
            throw null;
        }
        boolean zEquals = aVar.equals(aVar2);
        kotlin.reflect.jvm.internal.impl.resolve.a aVar3 = kotlin.reflect.jvm.internal.impl.resolve.a.a;
        if (!zEquals && aVar3.a(aVar.z0(), aVar2.z0(), false)) {
            return true;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.a aVarZ0 = aVar2.z0();
        int i = h.a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        h.b(aVar.z0(), linkedHashSet);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            if (aVar3.a(aVarZ0, (kotlin.reflect.jvm.internal.impl.descriptors.a) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    public static void r(@NotNull CallableMemberDescriptor callableMemberDescriptor, @Nullable yv1.a.C0165a c0165a) {
        q qVar;
        q qVarD;
        q qVar2;
        if (callableMemberDescriptor == null) {
            a(105);
            throw null;
        }
        for (CallableMemberDescriptor callableMemberDescriptor2 : callableMemberDescriptor.k()) {
            if (callableMemberDescriptor2.getVisibility() == p.g) {
                r(callableMemberDescriptor2, c0165a);
            }
        }
        if (callableMemberDescriptor.getVisibility() != p.g) {
            return;
        }
        Collection<? extends CallableMemberDescriptor> collectionK = callableMemberDescriptor.k();
        if (collectionK == null) {
            a(107);
            throw null;
        }
        if (!collectionK.isEmpty()) {
            Iterator<? extends CallableMemberDescriptor> it = collectionK.iterator();
            loop3: while (true) {
                qVar = null;
                while (true) {
                    if (!it.hasNext()) {
                        break loop3;
                    }
                    q visibility = it.next().getVisibility();
                    if (qVar != null) {
                        Integer numB = p.b(visibility, qVar);
                        if (numB != null) {
                            if (numB.intValue() > 0) {
                            }
                        }
                    }
                    qVar = visibility;
                }
            }
            if (qVar == null) {
                qVarD = null;
                break;
            }
            Iterator<? extends CallableMemberDescriptor> it2 = collectionK.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    qVarD = qVar;
                    break;
                }
                Integer numB2 = p.b(qVar, it2.next().getVisibility());
                if (numB2 == null || numB2.intValue() < 0) {
                    qVarD = null;
                    break;
                }
            }
        } else {
            qVarD = p.k;
        }
        if (qVarD == null) {
            qVarD = null;
            break;
        }
        if (callableMemberDescriptor.getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            for (CallableMemberDescriptor callableMemberDescriptor3 : collectionK) {
                if (callableMemberDescriptor3.p() != Modality.ABSTRACT && !callableMemberDescriptor3.getVisibility().equals(qVarD)) {
                    qVarD = null;
                    break;
                }
            }
        } else {
            qVarD = qVarD.d();
        }
        if (qVarD == null) {
            if (c0165a != null) {
                c0165a.invoke(callableMemberDescriptor);
            }
            qVar2 = p.e;
        } else {
            qVar2 = qVarD;
        }
        if (callableMemberDescriptor instanceof m0) {
            m0 m0Var = (m0) callableMemberDescriptor;
            if (qVar2 == null) {
                m0.Z(20);
                throw null;
            }
            m0Var.j = qVar2;
            Iterator it3 = ((n0) callableMemberDescriptor).s().iterator();
            while (it3.hasNext()) {
                r((kotlin.reflect.jvm.internal.impl.descriptors.m0) it3.next(), qVarD == null ? null : c0165a);
            }
            return;
        }
        if (callableMemberDescriptor instanceof z) {
            z zVar = (z) callableMemberDescriptor;
            if (qVar2 != null) {
                zVar.l = qVar2;
                return;
            } else {
                z.Z(10);
                throw null;
            }
        }
        l0 l0Var = (l0) callableMemberDescriptor;
        l0Var.k = qVar2;
        if (qVar2 != l0Var.P().getVisibility()) {
            l0Var.e = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static <H> H s(@NotNull Collection<H> collection, @NotNull kv1.l<H, kotlin.reflect.jvm.internal.impl.descriptors.a> lVar) {
        H h;
        if (collection.size() == 1) {
            H h2 = (H) y.F(collection);
            if (h2 != null) {
                return h2;
            }
            a(78);
            throw null;
        }
        ArrayList arrayList = new ArrayList(2);
        ArrayList arrayList2 = new ArrayList(s.m(collection));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList2.add(lVar.invoke(it.next()));
        }
        H h3 = (H) y.F(collection);
        kotlin.reflect.jvm.internal.impl.descriptors.a aVar = (kotlin.reflect.jvm.internal.impl.descriptors.a) lVar.invoke(h3);
        for (H h4 : collection) {
            kotlin.reflect.jvm.internal.impl.descriptors.a aVar2 = (kotlin.reflect.jvm.internal.impl.descriptors.a) lVar.invoke(h4);
            if (aVar2 == null) {
                a(69);
                throw null;
            }
            Iterator it2 = arrayList2.iterator();
            do {
                if (!it2.hasNext()) {
                    arrayList.add(h4);
                    break;
                }
            } while (k(aVar2, (kotlin.reflect.jvm.internal.impl.descriptors.a) it2.next()));
            if (k(aVar2, aVar) && !k(aVar, aVar2)) {
                h3 = h4;
            }
        }
        if (arrayList.isEmpty()) {
            if (h3 != null) {
                return h3;
            }
            a(79);
            throw null;
        }
        if (arrayList.size() == 1) {
            H h5 = (H) y.F(arrayList);
            if (h5 != null) {
                return h5;
            }
            a(80);
            throw null;
        }
        Iterator it3 = arrayList.iterator();
        do {
            if (!it3.hasNext()) {
                h = null;
                break;
            }
            h = (H) it3.next();
        } while (a0.a(((kotlin.reflect.jvm.internal.impl.descriptors.a) lVar.invoke(h)).getReturnType()));
        if (h != null) {
            return h;
        }
        H h6 = (H) y.F(arrayList);
        if (h6 != null) {
            return h6;
        }
        a(82);
        throw null;
    }

    @NotNull
    public final TypeCheckerState f(@NotNull List<z0> list, @NotNull List<z0> list2) {
        if (list == null) {
            a(40);
            throw null;
        }
        if (list2 == null) {
            a(41);
            throw null;
        }
        boolean zIsEmpty = list.isEmpty();
        f.a aVar = this.a;
        d.a aVar2 = this.c;
        e.a aVar3 = this.b;
        if (zIsEmpty) {
            return new iw1.p(null, aVar2, aVar, aVar3).q0();
        }
        HashMap map = new HashMap();
        for (int i = 0; i < list.size(); i++) {
            map.put(list.get(i).g(), list2.get(i).g());
        }
        return new iw1.p(map, aVar2, aVar, aVar3).q0();
    }

    public final void h(@NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Collection collection, @NotNull Collection collection2, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar, @NotNull k kVar) {
        Integer numB;
        if (fVar == null) {
            a(50);
            throw null;
        }
        if (collection == null) {
            a(51);
            throw null;
        }
        if (collection2 == null) {
            a(52);
            throw null;
        }
        if (dVar == null) {
            a(53);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) it.next();
            if (callableMemberDescriptor == null) {
                a(57);
                throw null;
            }
            ArrayList arrayList = new ArrayList(collection.size());
            g gVar = new g();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                CallableMemberDescriptor callableMemberDescriptor2 = (CallableMemberDescriptor) it2.next();
                OverrideCompatibilityInfo.Result resultB = l(callableMemberDescriptor2, callableMemberDescriptor, dVar).b();
                boolean z = !p.e(callableMemberDescriptor2.getVisibility()) && p.c(p.m, callableMemberDescriptor2, callableMemberDescriptor) == null;
                int i = b.b[resultB.ordinal()];
                if (i == 1) {
                    if (z) {
                        gVar.add(callableMemberDescriptor2);
                    }
                    arrayList.add(callableMemberDescriptor2);
                } else if (i == 2) {
                    if (z) {
                        kVar.b(callableMemberDescriptor2, callableMemberDescriptor);
                    }
                    arrayList.add(callableMemberDescriptor2);
                }
            }
            kVar.c(callableMemberDescriptor, gVar);
            linkedHashSet.removeAll(arrayList);
        }
        if (linkedHashSet.size() >= 2) {
            kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = ((CallableMemberDescriptor) linkedHashSet.iterator().next()).d();
            if (!linkedHashSet.isEmpty()) {
                Iterator it3 = linkedHashSet.iterator();
                while (it3.hasNext()) {
                    if (((CallableMemberDescriptor) it3.next()).d() != iVarD) {
                        LinkedList<CallableMemberDescriptor> linkedList = new LinkedList(linkedHashSet);
                        while (!linkedList.isEmpty()) {
                            linkedList.isEmpty();
                            CallableMemberDescriptor callableMemberDescriptor3 = null;
                            for (CallableMemberDescriptor callableMemberDescriptor4 : linkedList) {
                                if (callableMemberDescriptor3 == null || ((numB = p.b(callableMemberDescriptor3.getVisibility(), callableMemberDescriptor4.getVisibility())) != null && numB.intValue() < 0)) {
                                    callableMemberDescriptor3 = callableMemberDescriptor4;
                                }
                            }
                            i.c(callableMemberDescriptor3);
                            e(g(callableMemberDescriptor3, linkedList, new n(), new o(kVar, callableMemberDescriptor3)), dVar, kVar);
                        }
                        return;
                    }
                }
            }
        }
        Iterator it4 = linkedHashSet.iterator();
        while (it4.hasNext()) {
            e(Collections.singleton((CallableMemberDescriptor) it4.next()), dVar, kVar);
        }
    }

    @NotNull
    public final OverrideCompatibilityInfo l(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.a aVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.a aVar2, @Nullable kotlin.reflect.jvm.internal.impl.descriptors.d dVar) {
        if (aVar == null) {
            a(19);
            throw null;
        }
        if (aVar2 != null) {
            return m(aVar, aVar2, dVar, false);
        }
        a(20);
        throw null;
    }

    @NotNull
    public final OverrideCompatibilityInfo m(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.a aVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.a aVar2, @Nullable kotlin.reflect.jvm.internal.impl.descriptors.d dVar, boolean z) {
        if (aVar == null) {
            a(22);
            throw null;
        }
        if (aVar2 == null) {
            a(23);
            throw null;
        }
        OverrideCompatibilityInfo overrideCompatibilityInfoN = n(aVar, aVar2, z);
        boolean z2 = overrideCompatibilityInfoN.b() == OverrideCompatibilityInfo.Result.OVERRIDABLE;
        List<ExternalOverridabilityCondition> list = d;
        for (ExternalOverridabilityCondition externalOverridabilityCondition : list) {
            if (externalOverridabilityCondition.a() != ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY && (!z2 || externalOverridabilityCondition.a() != ExternalOverridabilityCondition.Contract.SUCCESS_ONLY)) {
                int i = b.a[externalOverridabilityCondition.b(aVar, aVar2, dVar).ordinal()];
                if (i == 1) {
                    z2 = true;
                } else if (i == 2) {
                    return OverrideCompatibilityInfo.c("External condition");
                }
            }
        }
        if (!z2) {
            return overrideCompatibilityInfoN;
        }
        for (ExternalOverridabilityCondition externalOverridabilityCondition2 : list) {
            if (externalOverridabilityCondition2.a() == ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY) {
                int i2 = b.a[externalOverridabilityCondition2.b(aVar, aVar2, dVar).ordinal()];
                if (i2 == 1) {
                    throw new IllegalStateException("Contract violation in " + externalOverridabilityCondition2.getClass().getName() + " condition. It's not supposed to end with success");
                }
                if (i2 == 2) {
                    return OverrideCompatibilityInfo.c("External condition");
                }
            }
        }
        OverrideCompatibilityInfo overrideCompatibilityInfo = OverrideCompatibilityInfo.c;
        if (overrideCompatibilityInfo != null) {
            return overrideCompatibilityInfo;
        }
        OverrideCompatibilityInfo.a(0);
        throw null;
    }

    @NotNull
    public final OverrideCompatibilityInfo n(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.a aVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.a aVar2, boolean z) {
        if (aVar == null) {
            a(28);
            throw null;
        }
        if (aVar2 == null) {
            a(29);
            throw null;
        }
        OverrideCompatibilityInfo overrideCompatibilityInfoI = i(aVar, aVar2);
        if (overrideCompatibilityInfoI != null) {
            return overrideCompatibilityInfoI;
        }
        ArrayList arrayListD = d(aVar);
        ArrayList arrayListD2 = d(aVar2);
        List<z0> typeParameters = aVar.getTypeParameters();
        List<z0> typeParameters2 = aVar2.getTypeParameters();
        if (typeParameters.size() != typeParameters2.size()) {
            for (int i = 0; i < arrayListD.size(); i++) {
                if (!d.a.c((e0) arrayListD.get(i), (e0) arrayListD2.get(i))) {
                    return OverrideCompatibilityInfo.c("Type parameter number mismatch");
                }
            }
            return new OverrideCompatibilityInfo(OverrideCompatibilityInfo.Result.CONFLICT, "Type parameter number mismatch");
        }
        TypeCheckerState typeCheckerStateF = f(typeParameters, typeParameters2);
        for (int i2 = 0; i2 < typeParameters.size(); i2++) {
            z0 z0Var = typeParameters.get(i2);
            z0 z0Var2 = typeParameters2.get(i2);
            if (z0Var == null) {
                a(47);
                throw null;
            }
            if (z0Var2 == null) {
                a(48);
                throw null;
            }
            List<e0> upperBounds = z0Var.getUpperBounds();
            ArrayList arrayList = new ArrayList(z0Var2.getUpperBounds());
            if (upperBounds.size() == arrayList.size()) {
                for (e0 e0Var : upperBounds) {
                    ListIterator listIterator = arrayList.listIterator();
                    do {
                        if (listIterator.hasNext()) {
                        }
                    } while (!b(e0Var, (e0) listIterator.next(), typeCheckerStateF));
                    listIterator.remove();
                }
            }
            return OverrideCompatibilityInfo.c("Type parameter bounds mismatch");
        }
        for (int i3 = 0; i3 < arrayListD.size(); i3++) {
            if (!b((e0) arrayListD.get(i3), (e0) arrayListD2.get(i3), typeCheckerStateF)) {
                return OverrideCompatibilityInfo.c("Value parameter type mismatch");
            }
        }
        if ((aVar instanceof t) && (aVar2 instanceof t) && ((t) aVar).isSuspend() != ((t) aVar2).isSuspend()) {
            return new OverrideCompatibilityInfo(OverrideCompatibilityInfo.Result.CONFLICT, "Incompatible suspendability");
        }
        if (z) {
            e0 returnType = aVar.getReturnType();
            e0 returnType2 = aVar2.getReturnType();
            if (returnType != null && returnType2 != null && ((!i0.a(returnType2) || !i0.a(returnType)) && !kotlin.reflect.jvm.internal.impl.types.f.i(kotlin.reflect.jvm.internal.impl.types.f.a, typeCheckerStateF, returnType2.I0(), returnType.I0()))) {
                return new OverrideCompatibilityInfo(OverrideCompatibilityInfo.Result.CONFLICT, "Return type mismatch");
            }
        }
        OverrideCompatibilityInfo overrideCompatibilityInfo = OverrideCompatibilityInfo.c;
        if (overrideCompatibilityInfo != null) {
            return overrideCompatibilityInfo;
        }
        OverrideCompatibilityInfo.a(0);
        throw null;
    }
}
