package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.c0;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.descriptors.p;
import kotlin.reflect.jvm.internal.impl.descriptors.t;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rv1.g;
import tv1.q0;
import tv1.x0;
import tv1.z;
import uw1.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nFunctionInvokeDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FunctionInvokeDescriptor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionInvokeDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,161:1\n2746#2,3:162\n1563#2:165\n1634#2,3:166\n1740#2,3:169\n1563#2:172\n1634#2,3:173\n1761#2,3:176\n*S KotlinDebug\n*F\n+ 1 FunctionInvokeDescriptor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionInvokeDescriptor\n*L\n63#1:162,3\n64#1:165\n64#1:166,3\n88#1:169,3\n92#1:172\n92#1:173,3\n106#1:176,3\n*E\n"})
public final class d extends q0 {

    @SourceDebugExtension({"SMAP\nFunctionInvokeDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FunctionInvokeDescriptor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionInvokeDescriptor$Factory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,161:1\n967#2,7:162\n1563#2:169\n1634#2,3:170\n*S KotlinDebug\n*F\n+ 1 FunctionInvokeDescriptor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionInvokeDescriptor$Factory\n*L\n122#1:162,7\n124#1:169\n124#1:170,3\n*E\n"})
    public static final class a {
        @NotNull
        public static d a(@NotNull b functionClass, boolean z) {
            String lowerCase;
            i.f(functionClass, "functionClass");
            d dVar = new d(functionClass, null, CallableMemberDescriptor.Kind.DECLARATION, z);
            kotlin.reflect.jvm.internal.impl.descriptors.q0 q0VarC0 = functionClass.C0();
            EmptyList emptyList = EmptyList.INSTANCE;
            List<z0> list = functionClass.k;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((z0) obj).i() != Variance.IN_VARIANCE) {
                    break;
                }
                arrayList.add(obj);
            }
            b0 b0VarN0 = y.n0(arrayList);
            ArrayList arrayList2 = new ArrayList(s.m(b0VarN0));
            Iterator it = b0VarN0.iterator();
            while (true) {
                c0 c0Var = (c0) it;
                if (!c0Var.a.hasNext()) {
                    dVar.G0(null, q0VarC0, emptyList, emptyList, arrayList2, ((z0) y.P(list)).n(), Modality.ABSTRACT, p.e);
                    d dVar2 = dVar;
                    dVar2.x = true;
                    return dVar2;
                }
                a0 a0Var = (a0) c0Var.next();
                int i = a0Var.a;
                z0 z0Var = (z0) a0Var.b;
                String strB = z0Var.getName().b();
                i.e(strB, "asString(...)");
                if (strB.equals("T")) {
                    lowerCase = "instance";
                } else if (strB.equals("E")) {
                    lowerCase = "receiver";
                } else {
                    lowerCase = strB.toLowerCase(Locale.ROOT);
                    i.e(lowerCase, "toLowerCase(...)");
                }
                d dVar3 = dVar;
                g.a.C0153a c0153a = g.a.a;
                kotlin.reflect.jvm.internal.impl.name.f fVarI = kotlin.reflect.jvm.internal.impl.name.f.i(lowerCase);
                n0 n0VarN = z0Var.n();
                i.e(n0VarN, "getDefaultType(...)");
                arrayList2.add(new x0(dVar3, null, i, c0153a, fVarI, n0VarN, false, false, false, null, u0.a));
                dVar = dVar3;
            }
        }
    }

    public d(kotlin.reflect.jvm.internal.impl.descriptors.i iVar, d dVar, CallableMemberDescriptor.Kind kind, boolean z) {
        super(iVar, dVar, g.a.a, w.g, kind, u0.a);
        this.m = true;
        this.v = z;
        this.w = false;
    }

    @Override // tv1.q0, tv1.z
    @NotNull
    public final z D0(@NotNull CallableMemberDescriptor.Kind kind, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i newOwner, @Nullable t tVar, @NotNull u0 u0Var, @Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull g annotations) {
        i.f(newOwner, "newOwner");
        i.f(kind, "kind");
        i.f(annotations, "annotations");
        return new d(newOwner, (d) tVar, kind, this.v);
    }

    @Override // tv1.z
    @Nullable
    public final z E0(@NotNull z.a configuration) {
        kotlin.reflect.jvm.internal.impl.name.f fVar;
        i.f(configuration, "configuration");
        d dVar = (d) super.E0(configuration);
        if (dVar == null) {
            return null;
        }
        List<f1> listE = dVar.e();
        i.e(listE, "getValueParameters(...)");
        List<f1> list = listE;
        if ((list instanceof Collection) && list.isEmpty()) {
            return dVar;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            e0 type = ((f1) it.next()).getType();
            i.e(type, "getType(...)");
            if (qv1.i.c(type) != null) {
                List<f1> listE2 = dVar.e();
                i.e(listE2, "getValueParameters(...)");
                List<f1> list2 = listE2;
                ArrayList arrayList = new ArrayList(s.m(list2));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    e0 type2 = ((f1) it2.next()).getType();
                    i.e(type2, "getType(...)");
                    arrayList.add(qv1.i.c(type2));
                }
                int size = dVar.e().size() - arrayList.size();
                boolean z = true;
                if (size == 0) {
                    List<f1> listE3 = dVar.e();
                    i.e(listE3, "getValueParameters(...)");
                    ArrayList<Pair> arrayListO0 = y.o0(arrayList, listE3);
                    if (arrayListO0.isEmpty()) {
                        return dVar;
                    }
                    for (Pair pair : arrayListO0) {
                        if (!i.a((kotlin.reflect.jvm.internal.impl.name.f) pair.component1(), ((f1) pair.component2()).getName())) {
                        }
                    }
                    return dVar;
                }
                List<f1> listE4 = dVar.e();
                i.e(listE4, "getValueParameters(...)");
                List<f1> list3 = listE4;
                ArrayList arrayList2 = new ArrayList(s.m(list3));
                for (f1 f1Var : list3) {
                    kotlin.reflect.jvm.internal.impl.name.f name = f1Var.getName();
                    i.e(name, "getName(...)");
                    int index = f1Var.getIndex();
                    int i = index - size;
                    if (i >= 0 && (fVar = (kotlin.reflect.jvm.internal.impl.name.f) arrayList.get(i)) != null) {
                        name = fVar;
                    }
                    arrayList2.add(f1Var.B(dVar, name, index));
                }
                z.a aVarH0 = dVar.H0(TypeSubstitutor.b);
                if (arrayList.isEmpty()) {
                    z = false;
                } else {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        if (((kotlin.reflect.jvm.internal.impl.name.f) it3.next()) == null) {
                        }
                    }
                    z = false;
                }
                aVarH0.v = Boolean.valueOf(z);
                aVarH0.g = arrayList2;
                aVarH0.e = dVar.z0();
                z zVarE0 = super.E0(aVarH0);
                i.c(zVarE0);
                return zVarE0;
            }
        }
        return dVar;
    }

    @Override // tv1.z, kotlin.reflect.jvm.internal.impl.descriptors.x
    public final boolean isExternal() {
        return false;
    }

    @Override // tv1.z, kotlin.reflect.jvm.internal.impl.descriptors.t
    public final boolean isInline() {
        return false;
    }

    @Override // tv1.z, kotlin.reflect.jvm.internal.impl.descriptors.t
    public final boolean y() {
        return false;
    }
}
