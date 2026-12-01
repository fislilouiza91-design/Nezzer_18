package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv1.p0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nErasedOverridabilityCondition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ErasedOverridabilityCondition.kt\norg/jetbrains/kotlin/load/java/ErasedOverridabilityCondition\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,63:1\n1255#2,2:64\n*S KotlinDebug\n*F\n+ 1 ErasedOverridabilityCondition.kt\norg/jetbrains/kotlin/load/java/ErasedOverridabilityCondition\n*L\n44#1:64,2\n*E\n"})
public final class m implements ExternalOverridabilityCondition {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[OverridingUtil.OverrideCompatibilityInfo.Result.values().length];
            try {
                iArr[OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    @NotNull
    public final ExternalOverridabilityCondition.Contract a() {
        return ExternalOverridabilityCondition.Contract.SUCCESS_ONLY;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    @NotNull
    public final ExternalOverridabilityCondition.Result b(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.a superDescriptor, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.a subDescriptor, @Nullable kotlin.reflect.jvm.internal.impl.descriptors.d dVar) {
        kotlin.jvm.internal.i.f(superDescriptor, "superDescriptor");
        kotlin.jvm.internal.i.f(subDescriptor, "subDescriptor");
        if (subDescriptor instanceof JavaMethodDescriptor) {
            JavaMethodDescriptor javaMethodDescriptor = (JavaMethodDescriptor) subDescriptor;
            if (javaMethodDescriptor.getTypeParameters().isEmpty()) {
                OverridingUtil.OverrideCompatibilityInfo overrideCompatibilityInfoI = OverridingUtil.i(superDescriptor, subDescriptor);
                if ((overrideCompatibilityInfoI != null ? overrideCompatibilityInfoI.b() : null) != null) {
                    return ExternalOverridabilityCondition.Result.UNKNOWN;
                }
                List<f1> listE = javaMethodDescriptor.e();
                kotlin.jvm.internal.i.e(listE, "getValueParameters(...)");
                kotlin.sequences.x xVarJ = kotlin.sequences.v.j(kotlin.collections.y.y(listE), l.a);
                kotlin.reflect.jvm.internal.impl.types.e0 e0Var = javaMethodDescriptor.g;
                kotlin.jvm.internal.i.c(e0Var);
                kotlin.sequences.f fVarB = kotlin.sequences.s.b(kotlin.collections.o.i(new kotlin.sequences.i[]{xVarJ, kotlin.collections.o.i(new Object[]{e0Var})}));
                p0 p0Var = javaMethodDescriptor.i;
                List elements = kotlin.collections.r.h(p0Var != null ? p0Var.getType() : null);
                kotlin.jvm.internal.i.f(elements, "elements");
                kotlin.sequences.f.a aVar = new kotlin.sequences.f.a(kotlin.sequences.s.b(kotlin.collections.o.i(new kotlin.sequences.i[]{fVarB, kotlin.collections.y.y(elements)})));
                while (aVar.hasNext()) {
                    kotlin.reflect.jvm.internal.impl.types.e0 e0Var2 = (kotlin.reflect.jvm.internal.impl.types.e0) aVar.next();
                    if (!e0Var2.D0().isEmpty() && !(e0Var2.I0() instanceof aw1.j)) {
                        return ExternalOverridabilityCondition.Result.UNKNOWN;
                    }
                }
                kotlin.reflect.jvm.internal.impl.descriptors.a aVarB = superDescriptor.b(TypeSubstitutor.e(new aw1.h()));
                if (aVarB == null) {
                    return ExternalOverridabilityCondition.Result.UNKNOWN;
                }
                if (aVarB instanceof t0) {
                    t0 t0Var = (t0) aVarB;
                    List<z0> typeParameters = t0Var.getTypeParameters();
                    kotlin.jvm.internal.i.e(typeParameters, "getTypeParameters(...)");
                    if (!typeParameters.isEmpty()) {
                        aVarB = t0Var.y0().a(EmptyList.INSTANCE).build();
                        kotlin.jvm.internal.i.c(aVarB);
                    }
                }
                OverridingUtil.OverrideCompatibilityInfo.Result resultB = OverridingUtil.e.n(aVarB, subDescriptor, false).b();
                kotlin.jvm.internal.i.e(resultB, "getResult(...)");
                return a.a[resultB.ordinal()] == 1 ? ExternalOverridabilityCondition.Result.OVERRIDABLE : ExternalOverridabilityCondition.Result.UNKNOWN;
            }
        }
        return ExternalOverridabilityCondition.Result.UNKNOWN;
    }
}
