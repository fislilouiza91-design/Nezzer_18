package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nJavaToKotlinClassMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JavaToKotlinClassMap.kt\norg/jetbrains/kotlin/builtins/jvm/JavaToKotlinClassMap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,227:1\n50#1,2:229\n50#1,2:231\n50#1,2:233\n50#1,2:235\n50#1,2:237\n50#1,2:239\n50#1,2:241\n50#1,2:243\n1#2:228\n*S KotlinDebug\n*F\n+ 1 JavaToKotlinClassMap.kt\norg/jetbrains/kotlin/builtins/jvm/JavaToKotlinClassMap\n*L\n55#1:229,2\n56#1:231,2\n57#1:233,2\n58#1:235,2\n59#1:237,2\n60#1:239,2\n61#1:241,2\n62#1:243,2\n*E\n"})
public final class c {

    @NotNull
    public static final String a;

    @NotNull
    public static final String b;

    @NotNull
    public static final String c;

    @NotNull
    public static final String d;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.b e;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c f;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.b g;

    @NotNull
    public static final HashMap<kotlin.reflect.jvm.internal.impl.name.d, kotlin.reflect.jvm.internal.impl.name.b> h;

    @NotNull
    public static final HashMap<kotlin.reflect.jvm.internal.impl.name.d, kotlin.reflect.jvm.internal.impl.name.b> i;

    @NotNull
    public static final HashMap<kotlin.reflect.jvm.internal.impl.name.d, kotlin.reflect.jvm.internal.impl.name.c> j;

    @NotNull
    public static final HashMap<kotlin.reflect.jvm.internal.impl.name.d, kotlin.reflect.jvm.internal.impl.name.c> k;

    @NotNull
    public static final HashMap<kotlin.reflect.jvm.internal.impl.name.b, kotlin.reflect.jvm.internal.impl.name.b> l;

    @NotNull
    public static final HashMap<kotlin.reflect.jvm.internal.impl.name.b, kotlin.reflect.jvm.internal.impl.name.b> m;

    @NotNull
    public static final List<a> n;

    public static final class a {

        @NotNull
        public final kotlin.reflect.jvm.internal.impl.name.b a;

        @NotNull
        public final kotlin.reflect.jvm.internal.impl.name.b b;

        @NotNull
        public final kotlin.reflect.jvm.internal.impl.name.b c;

        public a(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull kotlin.reflect.jvm.internal.impl.name.b bVar2, @NotNull kotlin.reflect.jvm.internal.impl.name.b bVar3) {
            this.a = bVar;
            this.b = bVar2;
            this.c = bVar3;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.i.a(this.a, aVar.a) && kotlin.jvm.internal.i.a(this.b, aVar.b) && kotlin.jvm.internal.i.a(this.c, aVar.c);
        }

        public final int hashCode() {
            return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
        }

        @NotNull
        public final String toString() {
            return "PlatformMutabilityMapping(javaClass=" + this.a + ", kotlinReadOnly=" + this.b + ", kotlinMutable=" + this.c + ')';
        }
    }

    static {
        StringBuilder sb = new StringBuilder();
        kotlin.reflect.jvm.internal.impl.builtins.functions.e.a aVar = kotlin.reflect.jvm.internal.impl.builtins.functions.e.a.c;
        sb.append(aVar.a);
        sb.append('.');
        sb.append(aVar.b);
        a = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        kotlin.reflect.jvm.internal.impl.builtins.functions.e.b bVar = kotlin.reflect.jvm.internal.impl.builtins.functions.e.b.c;
        sb2.append(bVar.a);
        sb2.append('.');
        sb2.append(bVar.b);
        b = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        kotlin.reflect.jvm.internal.impl.builtins.functions.e.d dVar = kotlin.reflect.jvm.internal.impl.builtins.functions.e.d.c;
        sb3.append(dVar.a);
        sb3.append('.');
        sb3.append(dVar.b);
        c = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        kotlin.reflect.jvm.internal.impl.builtins.functions.e.c cVar = kotlin.reflect.jvm.internal.impl.builtins.functions.e.c.c;
        sb4.append(cVar.a);
        sb4.append('.');
        sb4.append(cVar.b);
        d = sb4.toString();
        kotlin.reflect.jvm.internal.impl.name.b bVarB = kotlin.reflect.jvm.internal.impl.name.b.a.b(new kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.functions.FunctionN"));
        e = bVarB;
        f = bVarB.a();
        g = kotlin.reflect.jvm.internal.impl.name.i.q;
        d(Class.class);
        h = new HashMap<>();
        i = new HashMap<>();
        j = new HashMap<>();
        k = new HashMap<>();
        l = new HashMap<>();
        m = new HashMap<>();
        kotlin.reflect.jvm.internal.impl.name.b bVarB2 = kotlin.reflect.jvm.internal.impl.name.b.a.b(qv1.n.a.B);
        kotlin.reflect.jvm.internal.impl.name.c cVar2 = qv1.n.a.J;
        kotlin.reflect.jvm.internal.impl.name.c cVar3 = bVarB2.a;
        a aVar2 = new a(d(Iterable.class), bVarB2, new kotlin.reflect.jvm.internal.impl.name.b(cVar3, kotlin.reflect.jvm.internal.impl.name.e.b(cVar2, cVar3), false));
        kotlin.reflect.jvm.internal.impl.name.b bVarB3 = kotlin.reflect.jvm.internal.impl.name.b.a.b(qv1.n.a.A);
        kotlin.reflect.jvm.internal.impl.name.c cVar4 = qv1.n.a.I;
        kotlin.reflect.jvm.internal.impl.name.c cVar5 = bVarB3.a;
        a aVar3 = new a(d(Iterator.class), bVarB3, new kotlin.reflect.jvm.internal.impl.name.b(cVar5, kotlin.reflect.jvm.internal.impl.name.e.b(cVar4, cVar5), false));
        kotlin.reflect.jvm.internal.impl.name.b bVarB4 = kotlin.reflect.jvm.internal.impl.name.b.a.b(qv1.n.a.C);
        kotlin.reflect.jvm.internal.impl.name.c cVar6 = qv1.n.a.K;
        kotlin.reflect.jvm.internal.impl.name.c cVar7 = bVarB4.a;
        a aVar4 = new a(d(Collection.class), bVarB4, new kotlin.reflect.jvm.internal.impl.name.b(cVar7, kotlin.reflect.jvm.internal.impl.name.e.b(cVar6, cVar7), false));
        kotlin.reflect.jvm.internal.impl.name.b bVarB5 = kotlin.reflect.jvm.internal.impl.name.b.a.b(qv1.n.a.D);
        kotlin.reflect.jvm.internal.impl.name.c cVar8 = qv1.n.a.L;
        kotlin.reflect.jvm.internal.impl.name.c cVar9 = bVarB5.a;
        a aVar5 = new a(d(List.class), bVarB5, new kotlin.reflect.jvm.internal.impl.name.b(cVar9, kotlin.reflect.jvm.internal.impl.name.e.b(cVar8, cVar9), false));
        kotlin.reflect.jvm.internal.impl.name.b bVarB6 = kotlin.reflect.jvm.internal.impl.name.b.a.b(qv1.n.a.F);
        kotlin.reflect.jvm.internal.impl.name.c cVar10 = qv1.n.a.N;
        kotlin.reflect.jvm.internal.impl.name.c cVar11 = bVarB6.a;
        a aVar6 = new a(d(Set.class), bVarB6, new kotlin.reflect.jvm.internal.impl.name.b(cVar11, kotlin.reflect.jvm.internal.impl.name.e.b(cVar10, cVar11), false));
        kotlin.reflect.jvm.internal.impl.name.b bVarB7 = kotlin.reflect.jvm.internal.impl.name.b.a.b(qv1.n.a.E);
        kotlin.reflect.jvm.internal.impl.name.c cVar12 = qv1.n.a.M;
        kotlin.reflect.jvm.internal.impl.name.c cVar13 = bVarB7.a;
        a aVar7 = new a(d(ListIterator.class), bVarB7, new kotlin.reflect.jvm.internal.impl.name.b(cVar13, kotlin.reflect.jvm.internal.impl.name.e.b(cVar12, cVar13), false));
        kotlin.reflect.jvm.internal.impl.name.c cVar14 = qv1.n.a.G;
        kotlin.reflect.jvm.internal.impl.name.b bVarB8 = kotlin.reflect.jvm.internal.impl.name.b.a.b(cVar14);
        kotlin.reflect.jvm.internal.impl.name.c cVar15 = qv1.n.a.O;
        kotlin.reflect.jvm.internal.impl.name.c cVar16 = bVarB8.a;
        a aVar8 = new a(d(Map.class), bVarB8, new kotlin.reflect.jvm.internal.impl.name.b(cVar16, kotlin.reflect.jvm.internal.impl.name.e.b(cVar15, cVar16), false));
        kotlin.reflect.jvm.internal.impl.name.b bVarD = kotlin.reflect.jvm.internal.impl.name.b.a.b(cVar14).d(qv1.n.a.H.a.f());
        kotlin.reflect.jvm.internal.impl.name.c cVar17 = qv1.n.a.P;
        kotlin.reflect.jvm.internal.impl.name.c cVar18 = bVarD.a;
        List<a> listG = kotlin.collections.r.g(aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, new a(d(Map.Entry.class), bVarD, new kotlin.reflect.jvm.internal.impl.name.b(cVar18, kotlin.reflect.jvm.internal.impl.name.e.b(cVar17, cVar18), false)));
        n = listG;
        c(Object.class, qv1.n.a.a);
        c(String.class, qv1.n.a.f);
        c(CharSequence.class, qv1.n.a.e);
        b(Throwable.class, qv1.n.a.k);
        c(Cloneable.class, qv1.n.a.c);
        c(Number.class, qv1.n.a.i);
        b(Comparable.class, qv1.n.a.l);
        c(Enum.class, qv1.n.a.j);
        b(Annotation.class, qv1.n.a.s);
        for (a aVar9 : listG) {
            kotlin.reflect.jvm.internal.impl.name.b bVar2 = aVar9.a;
            kotlin.reflect.jvm.internal.impl.name.b bVar3 = aVar9.b;
            a(bVar2, bVar3);
            kotlin.reflect.jvm.internal.impl.name.b bVar4 = aVar9.c;
            i.put(bVar4.a().a, bVar2);
            l.put(bVar4, bVar3);
            m.put(bVar3, bVar4);
            kotlin.reflect.jvm.internal.impl.name.c cVarA = bVar3.a();
            kotlin.reflect.jvm.internal.impl.name.c cVarA2 = bVar4.a();
            j.put(bVar4.a().a, cVarA);
            k.put(cVarA.a, cVarA2);
        }
        for (JvmPrimitiveType jvmPrimitiveType : JvmPrimitiveType.values()) {
            kotlin.reflect.jvm.internal.impl.name.c wrapperFqName = jvmPrimitiveType.getWrapperFqName();
            kotlin.jvm.internal.i.e(wrapperFqName, "getWrapperFqName(...)");
            kotlin.reflect.jvm.internal.impl.name.b bVar5 = new kotlin.reflect.jvm.internal.impl.name.b(wrapperFqName.b(), wrapperFqName.a.f());
            PrimitiveType primitiveType = jvmPrimitiveType.getPrimitiveType();
            kotlin.jvm.internal.i.e(primitiveType, "getPrimitiveType(...)");
            kotlin.reflect.jvm.internal.impl.name.c cVarA3 = qv1.n.l.a(primitiveType.getTypeName());
            a(bVar5, new kotlin.reflect.jvm.internal.impl.name.b(cVarA3.b(), cVarA3.a.f()));
        }
        for (kotlin.reflect.jvm.internal.impl.name.b bVar6 : qv1.d.a) {
            kotlin.reflect.jvm.internal.impl.name.c cVar19 = new kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.internal." + bVar6.f().b() + "CompanionObject");
            a(new kotlin.reflect.jvm.internal.impl.name.b(cVar19.b(), cVar19.a.f()), bVar6.d(kotlin.reflect.jvm.internal.impl.name.h.b));
        }
        for (int i2 = 0; i2 < 23; i2++) {
            kotlin.reflect.jvm.internal.impl.name.c cVar20 = new kotlin.reflect.jvm.internal.impl.name.c(androidx.appcompat.view.menu.c.a(i2, "kotlin.jvm.functions.Function"));
            a(new kotlin.reflect.jvm.internal.impl.name.b(cVar20.b(), cVar20.a.f()), new kotlin.reflect.jvm.internal.impl.name.b(qv1.n.l, kotlin.reflect.jvm.internal.impl.name.f.i("Function" + i2)));
            i.put(new kotlin.reflect.jvm.internal.impl.name.c(b + i2).a, g);
        }
        for (int i3 = 0; i3 < 22; i3++) {
            kotlin.reflect.jvm.internal.impl.builtins.functions.e.c cVar21 = kotlin.reflect.jvm.internal.impl.builtins.functions.e.c.c;
            i.put(new kotlin.reflect.jvm.internal.impl.name.c((cVar21.a + '.' + cVar21.b) + i3).a, g);
        }
        kotlin.reflect.jvm.internal.impl.name.c cVar22 = new kotlin.reflect.jvm.internal.impl.name.c("kotlin.concurrent.atomics.AtomicInt");
        kotlin.reflect.jvm.internal.impl.name.b bVarD2 = d(AtomicInteger.class);
        HashMap<kotlin.reflect.jvm.internal.impl.name.d, kotlin.reflect.jvm.internal.impl.name.b> map = i;
        map.put(cVar22.a, bVarD2);
        map.put(new kotlin.reflect.jvm.internal.impl.name.c("kotlin.concurrent.atomics.AtomicLong").a, d(AtomicLong.class));
        map.put(new kotlin.reflect.jvm.internal.impl.name.c("kotlin.concurrent.atomics.AtomicBoolean").a, d(AtomicBoolean.class));
        map.put(new kotlin.reflect.jvm.internal.impl.name.c("kotlin.concurrent.atomics.AtomicReference").a, d(AtomicReference.class));
        map.put(new kotlin.reflect.jvm.internal.impl.name.c("kotlin.concurrent.atomics.AtomicIntArray").a, d(AtomicIntegerArray.class));
        map.put(new kotlin.reflect.jvm.internal.impl.name.c("kotlin.concurrent.atomics.AtomicLongArray").a, d(AtomicLongArray.class));
        map.put(new kotlin.reflect.jvm.internal.impl.name.c("kotlin.concurrent.atomics.AtomicArray").a, d(AtomicReferenceArray.class));
        map.put(qv1.n.a.b.g().a, d(Void.class));
    }

    public static void a(kotlin.reflect.jvm.internal.impl.name.b bVar, kotlin.reflect.jvm.internal.impl.name.b bVar2) {
        h.put(bVar.a().a, bVar2);
        i.put(bVar2.a().a, bVar);
    }

    public static void b(Class cls, kotlin.reflect.jvm.internal.impl.name.c topLevelFqName) {
        kotlin.reflect.jvm.internal.impl.name.b bVarD = d(cls);
        kotlin.jvm.internal.i.f(topLevelFqName, "topLevelFqName");
        a(bVarD, new kotlin.reflect.jvm.internal.impl.name.b(topLevelFqName.b(), topLevelFqName.a.f()));
    }

    public static void c(Class cls, kotlin.reflect.jvm.internal.impl.name.d dVar) {
        b(cls, dVar.g());
    }

    public static kotlin.reflect.jvm.internal.impl.name.b d(Class cls) {
        if (!cls.isPrimitive()) {
            cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass != null) {
            return d(declaringClass).d(kotlin.reflect.jvm.internal.impl.name.f.i(cls.getSimpleName()));
        }
        String canonicalName = cls.getCanonicalName();
        kotlin.jvm.internal.i.e(canonicalName, "getCanonicalName(...)");
        kotlin.reflect.jvm.internal.impl.name.c cVar = new kotlin.reflect.jvm.internal.impl.name.c(canonicalName);
        return new kotlin.reflect.jvm.internal.impl.name.b(cVar.b(), cVar.a.f());
    }

    public static boolean e(kotlin.reflect.jvm.internal.impl.name.d dVar, String str) {
        Integer numH;
        String str2 = dVar.a;
        if (kotlin.text.t.t(str2, str, false)) {
            String strSubstring = str2.substring(str.length());
            kotlin.jvm.internal.i.e(strSubstring, "substring(...)");
            if ((strSubstring.length() <= 0 || !kotlin.text.b.c(strSubstring.charAt(0), '0', false)) && (numH = kotlin.text.s.h(strSubstring)) != null && numH.intValue() >= 23) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public static kotlin.reflect.jvm.internal.impl.name.b f(@NotNull kotlin.reflect.jvm.internal.impl.name.d kotlinFqName) {
        kotlin.jvm.internal.i.f(kotlinFqName, "kotlinFqName");
        if (e(kotlinFqName, a) || e(kotlinFqName, c)) {
            return e;
        }
        return (e(kotlinFqName, b) || e(kotlinFqName, d)) ? g : i.get(kotlinFqName);
    }
}
