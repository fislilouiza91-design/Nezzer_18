package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nAbstractTypeChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/AbstractNullabilityChecker\n+ 2 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/TypeCheckerState\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,884:1\n140#2,13:885\n153#2,13:899\n140#2,13:912\n153#2,13:926\n1#3:898\n1#3:925\n*S KotlinDebug\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/AbstractNullabilityChecker\n*L\n828#1:885,13\n828#1:899,13\n842#1:912,13\n842#1:926,13\n828#1:898\n842#1:925\n*E\n"})
public final class c {
    public static boolean a(@NotNull TypeCheckerState typeCheckerState, @NotNull rw1.e type, @NotNull TypeCheckerState.a supertypesPolicy) {
        kotlin.jvm.internal.i.f(typeCheckerState, "<this>");
        kotlin.jvm.internal.i.f(type, "type");
        kotlin.jvm.internal.i.f(supertypesPolicy, "supertypesPolicy");
        kotlin.reflect.jvm.internal.impl.types.checker.b bVar = typeCheckerState.c;
        if ((bVar.M(type) && !bVar.p(type)) || bVar.K(type)) {
            return true;
        }
        typeCheckerState.b();
        ArrayDeque<rw1.e> arrayDeque = typeCheckerState.g;
        kotlin.jvm.internal.i.c(arrayDeque);
        xw1.g gVar = typeCheckerState.h;
        kotlin.jvm.internal.i.c(gVar);
        arrayDeque.push(type);
        while (!arrayDeque.isEmpty()) {
            rw1.e eVarPop = arrayDeque.pop();
            kotlin.jvm.internal.i.c(eVarPop);
            if (gVar.add(eVarPop)) {
                TypeCheckerState.a aVar = bVar.p(eVarPop) ? TypeCheckerState.a.c.a : supertypesPolicy;
                if (kotlin.jvm.internal.i.a(aVar, TypeCheckerState.a.c.a)) {
                    aVar = null;
                }
                if (aVar == null) {
                    continue;
                } else {
                    Iterator<rw1.d> it = bVar.Z(bVar.n(eVarPop)).iterator();
                    while (it.hasNext()) {
                        rw1.e eVarA = aVar.a(typeCheckerState, it.next());
                        if ((bVar.M(eVarA) && !bVar.p(eVarA)) || bVar.K(eVarA)) {
                            typeCheckerState.a();
                            return true;
                        }
                        arrayDeque.add(eVarA);
                    }
                }
            }
        }
        typeCheckerState.a();
        return false;
    }

    public static boolean b(TypeCheckerState typeCheckerState, rw1.e eVar, rw1.i iVar) {
        kotlin.reflect.jvm.internal.impl.types.checker.b bVar = typeCheckerState.c;
        if (bVar.D(eVar)) {
            return true;
        }
        if (bVar.p(eVar)) {
            return false;
        }
        if (typeCheckerState.b && bVar.u(eVar)) {
            return true;
        }
        return bVar.A(bVar.n(eVar), iVar);
    }
}
