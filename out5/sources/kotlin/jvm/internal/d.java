package kotlin.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.SinceKotlin;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kv1.u;
import kv1.v;
import kv1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nClassReference.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassReference.kt\nkotlin/jvm/internal/ClassReference\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,205:1\n1573#2:206\n1604#2,4:207\n1267#2,4:211\n1252#2,4:217\n465#3:215\n415#3:216\n*S KotlinDebug\n*F\n+ 1 ClassReference.kt\nkotlin/jvm/internal/ClassReference\n*L\n107#1:206\n107#1:207,4\n155#1:211,4\n163#1:217,4\n163#1:215\n163#1:216\n*E\n"})
public final class d implements kotlin.reflect.d<Object>, c {

    @NotNull
    public static final Map<Class<? extends kotlin.c<?>>, Integer> b;

    @NotNull
    public static final HashMap<String, String> c;

    @NotNull
    public static final LinkedHashMap d;

    @NotNull
    public final Class<?> a;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        int i = 0;
        List listG = kotlin.collections.r.g(kv1.a.class, kv1.l.class, kv1.p.class, kv1.q.class, kv1.r.class, kv1.s.class, kv1.t.class, u.class, v.class, w.class, kv1.b.class, kv1.c.class, kv1.d.class, kv1.e.class, kv1.f.class, kv1.g.class, kv1.h.class, kv1.i.class, kv1.j.class, kv1.k.class, kv1.m.class, kv1.n.class, kv1.o.class);
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(listG));
        for (Object obj : listG) {
            int i2 = i + 1;
            if (i < 0) {
                kotlin.collections.r.l();
                throw null;
            }
            arrayList.add(new Pair((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        b = i0.p(arrayList);
        HashMap mapA = android.taobao.windvane.jsbridge.c.a("boolean", "kotlin.Boolean", "char", "kotlin.Char");
        mapA.put("byte", "kotlin.Byte");
        mapA.put("short", "kotlin.Short");
        mapA.put("int", "kotlin.Int");
        mapA.put("float", "kotlin.Float");
        mapA.put("long", "kotlin.Long");
        mapA.put("double", "kotlin.Double");
        HashMap map = new HashMap();
        map.put("java.lang.Boolean", "kotlin.Boolean");
        map.put("java.lang.Character", "kotlin.Char");
        map.put("java.lang.Byte", "kotlin.Byte");
        map.put("java.lang.Short", "kotlin.Short");
        map.put("java.lang.Integer", "kotlin.Int");
        map.put("java.lang.Float", "kotlin.Float");
        map.put("java.lang.Long", "kotlin.Long");
        map.put("java.lang.Double", "kotlin.Double");
        HashMap<String, String> map2 = new HashMap<>();
        map2.put("java.lang.Object", "kotlin.Any");
        map2.put("java.lang.String", "kotlin.String");
        map2.put("java.lang.CharSequence", "kotlin.CharSequence");
        map2.put("java.lang.Throwable", "kotlin.Throwable");
        map2.put("java.lang.Cloneable", "kotlin.Cloneable");
        map2.put("java.lang.Number", "kotlin.Number");
        map2.put("java.lang.Comparable", "kotlin.Comparable");
        map2.put("java.lang.Enum", "kotlin.Enum");
        map2.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map2.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map2.put("java.util.Iterator", "kotlin.collections.Iterator");
        map2.put("java.util.Collection", "kotlin.collections.Collection");
        map2.put("java.util.List", "kotlin.collections.List");
        map2.put("java.util.Set", "kotlin.collections.Set");
        map2.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map2.put("java.util.Map", "kotlin.collections.Map");
        map2.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map2.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map2.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map2.putAll(mapA);
        map2.putAll(map);
        Collection<String> collectionValues = mapA.values();
        i.e(collectionValues, "<get-values>(...)");
        for (String str : collectionValues) {
            StringBuilder sb = new StringBuilder("kotlin.jvm.internal.");
            i.c(str);
            sb.append(kotlin.text.w.S(str, '.'));
            sb.append("CompanionObject");
            Pair pair = new Pair(sb.toString(), str.concat(".Companion"));
            map2.put(pair.getFirst(), pair.getSecond());
        }
        for (Map.Entry<Class<? extends kotlin.c<?>>, Integer> entry : b.entrySet()) {
            Class<? extends kotlin.c<?>> key = entry.getKey();
            int iIntValue = entry.getValue().intValue();
            map2.put(key.getName(), "kotlin.Function" + iIntValue);
        }
        c = map2;
        LinkedHashMap linkedHashMap = new LinkedHashMap(h0.a(map2.size()));
        for (Map.Entry entry2 : map2.entrySet()) {
            Object key2 = entry2.getKey();
            String str2 = (String) entry2.getValue();
            i.c(str2);
            linkedHashMap.put(key2, kotlin.text.w.S(str2, '.'));
        }
        d = linkedHashMap;
    }

    public d(@NotNull Class<?> jClass) {
        i.f(jClass, "jClass");
        this.a = jClass;
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof d) && jv1.a.c(this).equals(jv1.a.c((kotlin.reflect.d) obj));
    }

    @Override // kotlin.jvm.internal.c
    @NotNull
    public final Class<?> getJClass() {
        return this.a;
    }

    @Override // kotlin.reflect.d
    @Nullable
    public final String getQualifiedName() {
        String str;
        Class<?> jClass = this.a;
        i.f(jClass, "jClass");
        String strConcat = null;
        if (jClass.isAnonymousClass() || jClass.isLocalClass()) {
            return null;
        }
        boolean zIsArray = jClass.isArray();
        HashMap<String, String> map = c;
        if (!zIsArray) {
            String str2 = map.get(jClass.getName());
            return str2 == null ? jClass.getCanonicalName() : str2;
        }
        Class<?> componentType = jClass.getComponentType();
        if (componentType.isPrimitive() && (str = map.get(componentType.getName())) != null) {
            strConcat = str.concat("Array");
        }
        return strConcat == null ? "kotlin.Array" : strConcat;
    }

    @Override // kotlin.reflect.d
    @Nullable
    public final String getSimpleName() {
        String str;
        Class<?> jClass = this.a;
        i.f(jClass, "jClass");
        String strConcat = null;
        if (jClass.isAnonymousClass()) {
            return null;
        }
        if (!jClass.isLocalClass()) {
            boolean zIsArray = jClass.isArray();
            LinkedHashMap linkedHashMap = d;
            if (!zIsArray) {
                String str2 = (String) linkedHashMap.get(jClass.getName());
                return str2 == null ? jClass.getSimpleName() : str2;
            }
            Class<?> componentType = jClass.getComponentType();
            if (componentType.isPrimitive() && (str = (String) linkedHashMap.get(componentType.getName())) != null) {
                strConcat = str.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = jClass.getSimpleName();
        Method enclosingMethod = jClass.getEnclosingMethod();
        if (enclosingMethod != null) {
            return kotlin.text.w.Q(simpleName, enclosingMethod.getName() + '$');
        }
        Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            return kotlin.text.w.P(simpleName);
        }
        return kotlin.text.w.Q(simpleName, enclosingConstructor.getName() + '$');
    }

    @Override // kotlin.reflect.d
    @NotNull
    public final List<kotlin.reflect.p> getSupertypes() {
        throw new KotlinReflectionNotSupportedError();
    }

    @Override // kotlin.reflect.d
    @NotNull
    public final List<kotlin.reflect.q> getTypeParameters() {
        throw new KotlinReflectionNotSupportedError();
    }

    public final int hashCode() {
        return jv1.a.c(this).hashCode();
    }

    @Override // kotlin.reflect.d
    @SinceKotlin(version = "1.1")
    public final boolean isInstance(@Nullable Object obj) {
        Class<?> jClass = this.a;
        i.f(jClass, "jClass");
        Map<Class<? extends kotlin.c<?>>, Integer> map = b;
        i.d(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = map.get(jClass);
        if (num != null) {
            return p.f(num.intValue(), obj);
        }
        if (jClass.isPrimitive()) {
            jClass = jv1.a.c(jv1.a.e(jClass));
        }
        return jClass.isInstance(obj);
    }

    @Override // kotlin.reflect.d
    public final boolean isValue() {
        throw new KotlinReflectionNotSupportedError();
    }

    @NotNull
    public final String toString() {
        return this.a + " (Kotlin reflection is not available)";
    }
}
