package jw1;

import java.util.ArrayList;
import kotlin.Pair;
import kotlin.collections.s;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.b0;
import kotlin.reflect.jvm.internal.impl.types.c1;
import kotlin.reflect.jvm.internal.impl.types.i1;
import kotlin.reflect.jvm.internal.impl.types.k0;
import kotlin.reflect.jvm.internal.impl.types.k1;
import kotlin.reflect.jvm.internal.impl.types.l1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nCapturedTypeConstructor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CapturedTypeConstructor.kt\norg/jetbrains/kotlin/resolve/calls/inference/CapturedTypeConstructorKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,153:1\n1563#2:154\n1634#2,3:155\n37#3:158\n36#3,3:159\n*S KotlinDebug\n*F\n+ 1 CapturedTypeConstructor.kt\norg/jetbrains/kotlin/resolve/calls/inference/CapturedTypeConstructorKt\n*L\n125#1:154\n125#1:155,3\n127#1:158\n127#1:159,3\n*E\n"})
public final class f {
    public static final i1 a(i1 i1Var, z0 z0Var) {
        if (z0Var == null || i1Var.b() == Variance.INVARIANT) {
            return i1Var;
        }
        if (z0Var.i() != i1Var.b()) {
            c cVar = new c(i1Var);
            c1.b.getClass();
            return new k1(new a(i1Var, cVar, false, c1.c));
        }
        if (!i1Var.a()) {
            return new k1(i1Var.getType());
        }
        LockBasedStorageManager.a NO_LOCKS = LockBasedStorageManager.e;
        i.e(NO_LOCKS, "NO_LOCKS");
        return new k1(new k0(NO_LOCKS, new d(i1Var)));
    }

    public static l1 b(l1 l1Var) {
        if (!(l1Var instanceof b0)) {
            return new e(l1Var);
        }
        b0 b0Var = (b0) l1Var;
        i1[] i1VarArr = b0Var.c;
        i.f(i1VarArr, "<this>");
        z0[] other = b0Var.b;
        i.f(other, "other");
        int iMin = Math.min(i1VarArr.length, other.length);
        ArrayList<Pair> arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(new Pair(i1VarArr[i], other[i]));
        }
        ArrayList arrayList2 = new ArrayList(s.m(arrayList));
        for (Pair pair : arrayList) {
            arrayList2.add(a((i1) pair.getFirst(), (z0) pair.getSecond()));
        }
        return new b0(other, (i1[]) arrayList2.toArray(new i1[0]), true);
    }
}
