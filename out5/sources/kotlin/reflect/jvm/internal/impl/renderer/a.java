package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.ArrayList;
import kotlin.collections.l0;
import kotlin.reflect.jvm.internal.impl.descriptors.d0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface a {

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.renderer.a$a, reason: collision with other inner class name */
    public static final class C0104a implements a {

        @NotNull
        public static final C0104a a = new C0104a();

        @Override // kotlin.reflect.jvm.internal.impl.renderer.a
        @NotNull
        public final String a(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.f fVar, @NotNull s sVar) {
            if (fVar instanceof z0) {
                kotlin.reflect.jvm.internal.impl.name.f name = ((z0) fVar).getName();
                kotlin.jvm.internal.i.e(name, "getName(...)");
                return sVar.P(name, false);
            }
            kotlin.reflect.jvm.internal.impl.name.d dVarG = iw1.h.g(fVar);
            kotlin.jvm.internal.i.e(dVarG, "getFqName(...)");
            return sVar.H(dVarG);
        }
    }

    public static final class b implements a {

        @NotNull
        public static final b a = new b();

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.reflect.jvm.internal.impl.descriptors.f] */
        /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.reflect.jvm.internal.impl.descriptors.i] */
        /* JADX WARN: Type inference failed for: r2v2, types: [kotlin.reflect.jvm.internal.impl.descriptors.i] */
        @Override // kotlin.reflect.jvm.internal.impl.renderer.a
        @NotNull
        public final String a(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.f fVar, @NotNull s sVar) {
            if (fVar instanceof z0) {
                kotlin.reflect.jvm.internal.impl.name.f name = ((z0) fVar).getName();
                kotlin.jvm.internal.i.e(name, "getName(...)");
                return sVar.P(name, false);
            }
            ArrayList arrayList = new ArrayList();
            do {
                arrayList.add(fVar.getName());
                fVar = fVar.d();
            } while (fVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.d);
            return a0.b(new l0(arrayList));
        }
    }

    public static final class c implements a {

        @NotNull
        public static final c a = new c();

        public static String b(kotlin.reflect.jvm.internal.impl.descriptors.f fVar) {
            String strB;
            kotlin.reflect.jvm.internal.impl.name.f name = fVar.getName();
            kotlin.jvm.internal.i.e(name, "getName(...)");
            String strA = a0.a(name);
            if (!(fVar instanceof z0)) {
                kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = fVar.d();
                kotlin.jvm.internal.i.e(iVarD, "getContainingDeclaration(...)");
                if (iVarD instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) {
                    strB = b((kotlin.reflect.jvm.internal.impl.descriptors.f) iVarD);
                } else if (iVarD instanceof d0) {
                    kotlin.reflect.jvm.internal.impl.name.d dVar = ((d0) iVarD).c().a;
                    kotlin.jvm.internal.i.f(dVar, "<this>");
                    strB = a0.b(kotlin.reflect.jvm.internal.impl.name.d.e(dVar));
                } else {
                    strB = null;
                }
                if (strB != null && !strB.equals("")) {
                    return ah1.e.a('.', strB, strA);
                }
            }
            return strA;
        }

        @Override // kotlin.reflect.jvm.internal.impl.renderer.a
        @NotNull
        public final String a(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.f fVar, @NotNull s sVar) {
            return b(fVar);
        }
    }

    @NotNull
    String a(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.f fVar, @NotNull s sVar);
}
