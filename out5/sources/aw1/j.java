package aw1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.renderer.s;
import kotlin.reflect.jvm.internal.impl.types.c1;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.i1;
import kotlin.reflect.jvm.internal.impl.types.n0;
import kotlin.reflect.jvm.internal.impl.types.s1;
import kotlin.reflect.jvm.internal.impl.types.x;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nRawType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RawType.kt\norg/jetbrains/kotlin/load/java/lazy/types/RawTypeImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,98:1\n1740#2,3:99\n1563#2:102\n1634#2,3:103\n*S KotlinDebug\n*F\n+ 1 RawType.kt\norg/jetbrains/kotlin/load/java/lazy/types/RawTypeImpl\n*L\n80#1:99,3\n61#1:102\n61#1:103,3\n*E\n"})
public final class j extends x {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull n0 lowerBound, @NotNull n0 upperBound) {
        super(lowerBound, upperBound);
        kotlin.jvm.internal.i.f(lowerBound, "lowerBound");
        kotlin.jvm.internal.i.f(upperBound, "upperBound");
        kotlin.reflect.jvm.internal.impl.types.checker.d.a.d(lowerBound, upperBound);
    }

    public static final ArrayList P0(s sVar, e0 e0Var) {
        List<i1> listD0 = e0Var.D0();
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(listD0));
        Iterator<T> it = listD0.iterator();
        while (it.hasNext()) {
            arrayList.add(sVar.e0((i1) it.next()));
        }
        return arrayList;
    }

    public static final String Q0(String str, String str2) {
        if (!w.v(str, '<')) {
            return str;
        }
        return w.T('<', str, str) + '<' + str2 + '>' + w.S(str, '>');
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.s1
    public final s1 J0(boolean z) {
        return new j(this.b.J0(z), this.c.J0(z));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.s1
    public final s1 L0(c1 newAttributes) {
        kotlin.jvm.internal.i.f(newAttributes, "newAttributes");
        return new j(this.b.L0(newAttributes), this.c.L0(newAttributes));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.x
    @NotNull
    public final n0 M0() {
        return this.b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.x
    @NotNull
    public final String N0(@NotNull s sVar, @NotNull s sVar2) {
        n0 n0Var = this.b;
        String strY = sVar.Y(n0Var);
        n0 n0Var2 = this.c;
        String strY2 = sVar.Y(n0Var2);
        if (sVar2.d.n()) {
            return "raw (" + strY + ".." + strY2 + ')';
        }
        if (n0Var2.D0().isEmpty()) {
            return sVar.F(strY, strY2, sw1.c.e(this));
        }
        ArrayList arrayListP0 = P0(sVar, n0Var);
        ArrayList arrayListP1 = P0(sVar, n0Var2);
        String strN = y.N(arrayListP0, ", ", null, null, i.a, 30);
        ArrayList arrayListO0 = y.o0(arrayListP0, arrayListP1);
        if (!arrayListO0.isEmpty()) {
            Iterator it = arrayListO0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    strY2 = Q0(strY2, strN);
                    break;
                }
                Pair pair = (Pair) it.next();
                String str = (String) pair.getFirst();
                String str2 = (String) pair.getSecond();
                if (!kotlin.jvm.internal.i.a(str, w.I(str2, "out ")) && !str2.equals("*")) {
                    break;
                }
            }
        } else {
            strY2 = Q0(strY2, strN);
            break;
        }
        String strQ0 = Q0(strY, strN);
        return kotlin.jvm.internal.i.a(strQ0, strY2) ? strQ0 : sVar.F(strQ0, strY2, sw1.c.e(this));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.s1
    @NotNull
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public final x K0(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.f kotlinTypeRefiner) {
        kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new j((n0) kotlinTypeRefiner.a(this.b), (n0) kotlinTypeRefiner.a(this.c));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.x, kotlin.reflect.jvm.internal.impl.types.e0
    @NotNull
    public final nw1.j l() {
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = F0().b();
        kotlin.reflect.jvm.internal.impl.descriptors.d dVar = fVarB instanceof kotlin.reflect.jvm.internal.impl.descriptors.d ? (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB : null;
        if (dVar != null) {
            nw1.j jVarH0 = dVar.h0(new h());
            kotlin.jvm.internal.i.e(jVarH0, "getMemberScope(...)");
            return jVarH0;
        }
        throw new IllegalStateException(("Incorrect classifier: " + F0().b()).toString());
    }
}
