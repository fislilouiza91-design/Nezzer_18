package kotlin.reflect.jvm.internal.impl.name;

import com.taobao.securityjni.BuildConfig;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.h0;
import kotlin.collections.o;
import kotlin.collections.o0;
import kotlin.collections.s;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nStandardClassIds.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StandardClassIds.kt\norg/jetbrains/kotlin/name/StandardClassIds\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,300:1\n1285#2,2:301\n1299#2,4:303\n1285#2,2:307\n1299#2,4:309\n*S KotlinDebug\n*F\n+ 1 StandardClassIds.kt\norg/jetbrains/kotlin/name/StandardClassIds\n*L\n101#1:301,2\n101#1:303,4\n105#1:307,2\n105#1:309,4\n*E\n"})
public final class i {

    @NotNull
    public static final c a;

    @NotNull
    public static final c b;

    @NotNull
    public static final c c;

    @NotNull
    public static final c d;

    @NotNull
    public static final c e;

    @NotNull
    public static final c f;

    @NotNull
    public static final c g;

    @NotNull
    public static final b h;

    @NotNull
    public static final b i;

    @NotNull
    public static final b j;

    @NotNull
    public static final b k;

    @NotNull
    public static final b l;

    @NotNull
    public static final b m;

    @NotNull
    public static final b n;

    @NotNull
    public static final b o;

    @NotNull
    public static final b p;

    @NotNull
    public static final b q;

    @NotNull
    public static final Set<b> r;

    @NotNull
    public static final Set<b> s;

    @NotNull
    public static final b t;

    @NotNull
    public static final b u;

    @NotNull
    public static final b v;

    @NotNull
    public static final b w;

    static {
        c cVar = new c("kotlin");
        a = cVar;
        c cVarA = cVar.a(f.i("reflect"));
        b = cVarA;
        c cVarA2 = cVar.a(f.i("collections"));
        c = cVarA2;
        cVar.a(f.i("sequences"));
        c cVarA3 = cVar.a(f.i("ranges"));
        d = cVarA3;
        c cVarA4 = cVar.a(f.i("jvm"));
        cVar.a(f.i("annotations")).a(f.i("jvm"));
        cVarA4.a(f.i(BuildConfig.FLAVOR));
        cVarA4.a(f.i("functions"));
        c cVarA5 = cVar.a(f.i("annotation"));
        e = cVarA5;
        c cVarA6 = cVar.a(f.i(BuildConfig.FLAVOR));
        cVarA6.a(f.i("ir"));
        c cVarA7 = cVar.a(f.i("coroutines"));
        f = cVarA7;
        cVarA7.a(f.i("intrinsics"));
        g = cVar.a(f.i("enums"));
        cVar.a(f.i("contracts"));
        c cVarA8 = cVar.a(f.i("concurrent")).a(f.i("atomics"));
        cVar.a(f.i("test"));
        cVar.a(f.i("text"));
        o.A(new c[]{cVar, cVarA2, cVarA3, cVarA5});
        o.A(new c[]{cVar, cVarA2, cVarA3, cVarA5, cVarA, cVarA6, cVarA7, cVarA8});
        j.a("Nothing");
        h = j.a("Unit");
        i = j.a("Any");
        j = j.a("Enum");
        j.a("Annotation");
        k = j.a("Array");
        b bVarA = j.a("Boolean");
        b bVarA2 = j.a("Char");
        b bVarA3 = j.a("Byte");
        b bVarA4 = j.a("Short");
        b bVarA5 = j.a("Int");
        b bVarA6 = j.a("Long");
        b bVarA7 = j.a("Float");
        b bVarA8 = j.a("Double");
        l = j.f(bVarA3);
        m = j.f(bVarA4);
        n = j.f(bVarA5);
        o = j.f(bVarA6);
        j.a("CharSequence");
        p = j.a("String");
        j.a("Throwable");
        j.a("Cloneable");
        j.e("KProperty");
        j.e("KMutableProperty");
        j.e("KProperty0");
        j.e("KMutableProperty0");
        j.e("KProperty1");
        j.e("KMutableProperty1");
        j.e("KProperty2");
        j.e("KMutableProperty2");
        q = j.e("KFunction");
        j.e("KClass");
        j.e("KCallable");
        j.e("KType");
        j.a("Comparable");
        j.a("Number");
        j.a("Function");
        Set<b> setA = o.A(new b[]{bVarA, bVarA2, bVarA3, bVarA4, bVarA5, bVarA6, bVarA7, bVarA8});
        r = setA;
        o.A(new b[]{bVarA3, bVarA4, bVarA5, bVarA6});
        int iA = h0.a(s.m(setA));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Object obj : setA) {
            linkedHashMap.put(obj, j.d(((b) obj).f()));
        }
        j.c(linkedHashMap);
        Set<b> setA2 = o.A(new b[]{l, m, n, o});
        s = setA2;
        int iA2 = h0.a(s.m(setA2));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA2 >= 16 ? iA2 : 16);
        for (Object obj2 : setA2) {
            linkedHashMap2.put(obj2, j.d(((b) obj2).f()));
        }
        j.c(linkedHashMap2);
        Set<b> set = r;
        Set<b> set2 = s;
        LinkedHashSet linkedHashSetC = o0.c(set, set2);
        b bVar = p;
        o0.d(linkedHashSetC, bVar);
        c packageFqName = f;
        f fVarI = f.i("Continuation");
        kotlin.jvm.internal.i.f(packageFqName, "packageFqName");
        c cVar2 = c.c;
        c.a.a(fVarI).a.c();
        j.b("Iterator");
        j.b("Iterable");
        j.b("Collection");
        j.b("List");
        j.b("ListIterator");
        j.b("Set");
        b bVarB = j.b("Map");
        j.b("AbstractMap");
        j.b("MutableIterator");
        j.b("CharIterator");
        j.b("MutableIterable");
        j.b("MutableCollection");
        t = j.b("MutableList");
        j.b("MutableListIterator");
        u = j.b("MutableSet");
        b bVarB2 = j.b("MutableMap");
        v = bVarB2;
        bVarB.d(f.i("Entry"));
        bVarB2.d(f.i("MutableEntry"));
        j.a("Result");
        c packageFqName2 = d;
        f fVarI2 = f.i("IntRange");
        kotlin.jvm.internal.i.f(packageFqName2, "packageFqName");
        c.a.a(fVarI2).a.c();
        f fVarI3 = f.i("LongRange");
        kotlin.jvm.internal.i.f(packageFqName2, "packageFqName");
        c.a.a(fVarI3).a.c();
        f fVarI4 = f.i("CharRange");
        kotlin.jvm.internal.i.f(packageFqName2, "packageFqName");
        c.a.a(fVarI4).a.c();
        c packageFqName3 = e;
        f fVarI5 = f.i("AnnotationRetention");
        kotlin.jvm.internal.i.f(packageFqName3, "packageFqName");
        c.a.a(fVarI5).a.c();
        f fVarI6 = f.i("AnnotationTarget");
        kotlin.jvm.internal.i.f(packageFqName3, "packageFqName");
        c.a.a(fVarI6).a.c();
        j.a("DeprecationLevel");
        w = new b(g, f.i("EnumEntries"));
        o0.d(o0.d(o0.d(o0.d(o0.c(set, set2), bVar), h), i), j);
    }
}
