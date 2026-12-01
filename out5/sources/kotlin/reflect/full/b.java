package kotlin.reflect.full;

import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SinceKotlin;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.reflect.KVariance;
import kotlin.reflect.f;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.c1;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.j1;
import kotlin.reflect.jvm.internal.impl.types.k1;
import kotlin.reflect.jvm.internal.o2;
import kotlin.reflect.jvm.internal.u0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@JvmName(name = "KClassifiers")
@SourceDebugExtension({"SMAP\nKClassifiers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KClassifiers.kt\nkotlin/reflect/full/KClassifiers\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,97:1\n1573#2:98\n1604#2,4:99\n1563#2:103\n1634#2,3:104\n*S KotlinDebug\n*F\n+ 1 KClassifiers.kt\nkotlin/reflect/full/KClassifiers\n*L\n69#1:98\n69#1:99,4\n95#1:103\n95#1:104,3\n*E\n"})
public final class b {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[KVariance.values().length];
            try {
                iArr[KVariance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KVariance.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KVariance.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    @SinceKotlin(version = "1.1")
    @NotNull
    public static final o2 a(@NotNull f fVar, @NotNull List arguments, boolean z, @NotNull List annotations) {
        kotlin.reflect.jvm.internal.impl.descriptors.f descriptor;
        c1 c1Var;
        j1 u0Var;
        i.f(fVar, "<this>");
        i.f(arguments, "arguments");
        i.f(annotations, "annotations");
        u0 u0Var2 = fVar instanceof u0 ? (u0) fVar : null;
        if (u0Var2 == null || (descriptor = u0Var2.getDescriptor()) == null) {
            throw new KotlinReflectionInternalError("Cannot create type for an unsupported classifier: " + fVar + " (" + fVar.getClass() + ')');
        }
        e1 e1VarG = descriptor.g();
        i.e(e1VarG, "getTypeConstructor(...)");
        List<z0> parameters = e1VarG.getParameters();
        i.e(parameters, "getParameters(...)");
        if (parameters.size() != arguments.size()) {
            throw new IllegalArgumentException("Class declares " + parameters.size() + " type parameters, but " + arguments.size() + " were provided.");
        }
        if (annotations.isEmpty()) {
            c1.b.getClass();
            c1Var = c1.c;
        } else {
            c1.b.getClass();
            c1Var = c1.c;
        }
        List<z0> parameters2 = e1VarG.getParameters();
        i.e(parameters2, "getParameters(...)");
        List list = arguments;
        ArrayList arrayList = new ArrayList(s.m(list));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                r.l();
                throw null;
            }
            kotlin.reflect.r rVar = (kotlin.reflect.r) obj;
            o2 o2Var = rVar.b;
            e0 e0Var = o2Var != null ? o2Var.a : null;
            KVariance kVariance = rVar.a;
            int i3 = kVariance == null ? -1 : a.a[kVariance.ordinal()];
            if (i3 == -1) {
                z0 z0Var = parameters2.get(i);
                i.e(z0Var, "get(...)");
                u0Var = new kotlin.reflect.jvm.internal.impl.types.u0(z0Var);
            } else if (i3 == 1) {
                Variance variance = Variance.INVARIANT;
                i.c(e0Var);
                u0Var = new k1(e0Var, variance);
            } else if (i3 == 2) {
                Variance variance2 = Variance.IN_VARIANCE;
                i.c(e0Var);
                u0Var = new k1(e0Var, variance2);
            } else {
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                Variance variance3 = Variance.OUT_VARIANCE;
                i.c(e0Var);
                u0Var = new k1(e0Var, variance3);
            }
            arrayList.add(u0Var);
            i = i2;
        }
        return new o2(h0.c(c1Var, e1VarG, arrayList, z, null), null);
    }
}
