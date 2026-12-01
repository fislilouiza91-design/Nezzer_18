package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Iterator;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.q0;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.types.p1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nmethodSignatureMapping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 methodSignatureMapping.kt\norg/jetbrains/kotlin/load/kotlin/MethodSignatureMappingKt\n+ 2 SignatureBuildingComponents.kt\norg/jetbrains/kotlin/load/kotlin/SignatureBuildingComponentsKt\n*L\n1#1,200:1\n13#2:201\n*S KotlinDebug\n*F\n+ 1 methodSignatureMapping.kt\norg/jetbrains/kotlin/load/kotlin/MethodSignatureMappingKt\n*L\n81#1:201\n*E\n"})
public final class a0 {
    /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
    public static String a(kotlin.reflect.jvm.internal.impl.descriptors.t tVar, int i) {
        String strB;
        boolean z = (i & 1) != 0;
        boolean z2 = (i & 2) != 0;
        kotlin.jvm.internal.i.f(tVar, "<this>");
        StringBuilder sb = new StringBuilder();
        if (z2) {
            if (tVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.h) {
                strB = "<init>";
            } else {
                strB = tVar.getName().b();
                kotlin.jvm.internal.i.e(strB, "asString(...)");
            }
            sb.append(strB);
        }
        sb.append("(");
        q0 q0VarJ = tVar.J();
        xw1.e eVar = xw1.e.a;
        if (q0VarJ != null) {
            kotlin.reflect.jvm.internal.impl.types.e0 type = q0VarJ.getType();
            kotlin.jvm.internal.i.e(type, "getType(...)");
            sb.append((r) k.b(type, f0.k, eVar));
        }
        Iterator<f1> it = tVar.e().iterator();
        while (it.hasNext()) {
            kotlin.reflect.jvm.internal.impl.types.e0 type2 = it.next().getType();
            kotlin.jvm.internal.i.e(type2, "getType(...)");
            sb.append((r) k.b(type2, f0.k, eVar));
        }
        sb.append(")");
        if (z) {
            if (tVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.h) {
                sb.append("V");
            } else {
                kotlin.reflect.jvm.internal.impl.types.e0 returnType = tVar.getReturnType();
                kotlin.jvm.internal.i.c(returnType);
                kotlin.reflect.jvm.internal.impl.name.f fVar = qv1.l.e;
                if (qv1.l.D(returnType, qv1.n.a.d)) {
                    kotlin.reflect.jvm.internal.impl.types.e0 returnType2 = tVar.getReturnType();
                    kotlin.jvm.internal.i.c(returnType2);
                    if (!p1.e(returnType2) && !(tVar instanceof o0)) {
                        sb.append("V");
                    }
                }
                kotlin.reflect.jvm.internal.impl.types.e0 returnType3 = tVar.getReturnType();
                kotlin.jvm.internal.i.c(returnType3);
                sb.append((r) k.b(returnType3, f0.k, eVar));
            }
        }
        return sb.toString();
    }

    @Nullable
    public static final String b(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.a aVar) {
        kotlin.jvm.internal.i.f(aVar, "<this>");
        if (!iw1.h.o(aVar)) {
            kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = aVar.d();
            kotlin.reflect.jvm.internal.impl.descriptors.d dVar = iVarD instanceof kotlin.reflect.jvm.internal.impl.descriptors.d ? (kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD : null;
            if (dVar != null && !dVar.getName().b) {
                kotlin.reflect.jvm.internal.impl.descriptors.a aVarZ0 = aVar.z0();
                t0 t0Var = aVarZ0 instanceof t0 ? (t0) aVarZ0 : null;
                if (t0Var != null) {
                    return z.a(dVar, a(t0Var, 3));
                }
            }
        }
        return null;
    }
}
