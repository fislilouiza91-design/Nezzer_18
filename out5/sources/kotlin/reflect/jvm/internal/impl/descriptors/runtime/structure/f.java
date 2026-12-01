package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import androidx.lifecycle.r0;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nreflectClassUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 reflectClassUtil.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectClassUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,99:1\n1563#2:100\n1634#2,3:101\n1563#2:104\n1634#2,3:105\n1573#2:108\n1604#2,4:109\n*S KotlinDebug\n*F\n+ 1 reflectClassUtil.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectClassUtilKt\n*L\n34#1:100\n34#1:101,3\n35#1:104\n35#1:105,3\n50#1:108\n50#1:109,4\n*E\n"})
public final class f {

    @NotNull
    public static final List<kotlin.reflect.d<? extends Object>> a;

    @NotNull
    public static final Map<Class<? extends Object>, Class<? extends Object>> b;

    @NotNull
    public static final Map<Class<? extends Object>, Class<? extends Object>> c;

    @NotNull
    public static final Map<Class<? extends kotlin.c<?>>, Integer> d;

    static {
        int i = 0;
        kotlin.jvm.internal.m mVar = kotlin.jvm.internal.l.a;
        List<kotlin.reflect.d<? extends Object>> listG = kotlin.collections.r.g(mVar.getOrCreateKotlinClass(Boolean.TYPE), mVar.getOrCreateKotlinClass(Byte.TYPE), mVar.getOrCreateKotlinClass(Character.TYPE), mVar.getOrCreateKotlinClass(Double.TYPE), mVar.getOrCreateKotlinClass(Float.TYPE), mVar.getOrCreateKotlinClass(Integer.TYPE), mVar.getOrCreateKotlinClass(Long.TYPE), mVar.getOrCreateKotlinClass(Short.TYPE));
        a = listG;
        List<kotlin.reflect.d<? extends Object>> list = listG;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            kotlin.reflect.d dVar = (kotlin.reflect.d) it.next();
            arrayList.add(new Pair(jv1.a.c(dVar), jv1.a.d(dVar)));
        }
        b = i0.p(arrayList);
        List<kotlin.reflect.d<? extends Object>> list2 = a;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(list2));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            kotlin.reflect.d dVar2 = (kotlin.reflect.d) it2.next();
            arrayList2.add(new Pair(jv1.a.d(dVar2), jv1.a.c(dVar2)));
        }
        c = i0.p(arrayList2);
        List listG2 = kotlin.collections.r.g(kv1.a.class, kv1.l.class, kv1.p.class, kv1.q.class, kv1.r.class, kv1.s.class, kv1.t.class, kv1.u.class, kv1.v.class, kv1.w.class, kv1.b.class, kv1.c.class, kv1.d.class, kv1.e.class, kv1.f.class, kv1.g.class, kv1.h.class, kv1.i.class, kv1.j.class, kv1.k.class, kv1.m.class, kv1.n.class, kv1.o.class);
        ArrayList arrayList3 = new ArrayList(kotlin.collections.s.m(listG2));
        for (Object obj : listG2) {
            int i2 = i + 1;
            if (i < 0) {
                kotlin.collections.r.l();
                throw null;
            }
            arrayList3.add(new Pair((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        d = i0.p(arrayList3);
    }

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.b a(@NotNull Class<?> cls) {
        kotlin.jvm.internal.i.f(cls, "<this>");
        if (cls.isPrimitive()) {
            throw new IllegalArgumentException(r0.a(cls, "Can't compute ClassId for primitive type: "));
        }
        if (cls.isArray()) {
            throw new IllegalArgumentException(r0.a(cls, "Can't compute ClassId for array type: "));
        }
        if (cls.getEnclosingMethod() != null || cls.getEnclosingConstructor() != null || cls.getSimpleName().length() == 0) {
            kotlin.reflect.jvm.internal.impl.name.c cVar = new kotlin.reflect.jvm.internal.impl.name.c(cls.getName());
            return new kotlin.reflect.jvm.internal.impl.name.b(cVar.b(), kotlin.reflect.jvm.internal.impl.name.c.a.a(cVar.a.f()), true);
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass != null) {
            return a(declaringClass).d(kotlin.reflect.jvm.internal.impl.name.f.i(cls.getSimpleName()));
        }
        kotlin.reflect.jvm.internal.impl.name.c cVar2 = new kotlin.reflect.jvm.internal.impl.name.c(cls.getName());
        return new kotlin.reflect.jvm.internal.impl.name.b(cVar2.b(), cVar2.a.f());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    public static final String b(@NotNull Class<?> cls) {
        kotlin.jvm.internal.i.f(cls, "<this>");
        if (!cls.isPrimitive()) {
            if (cls.isArray()) {
                return kotlin.text.t.q(cls.getName(), '.', '/');
            }
            return "L" + kotlin.text.t.q(cls.getName(), '.', '/') + ';';
        }
        String name = cls.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    return "D";
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    return "I";
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    return "B";
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    return "C";
                }
                break;
            case 3327612:
                if (name.equals("long")) {
                    return "J";
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    return "V";
                }
                break;
            case 64711720:
                if (name.equals("boolean")) {
                    return "Z";
                }
                break;
            case 97526364:
                if (name.equals("float")) {
                    return "F";
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    return "S";
                }
                break;
        }
        throw new IllegalArgumentException(r0.a(cls, "Unsupported primitive type: "));
    }

    @NotNull
    public static final List<Type> c(@NotNull Type type) {
        kotlin.jvm.internal.i.f(type, "<this>");
        if (!(type instanceof ParameterizedType)) {
            return EmptyList.INSTANCE;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() != null) {
            return kotlin.sequences.v.l(kotlin.sequences.v.i(kotlin.sequences.s.c(type, d.a), e.a));
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        kotlin.jvm.internal.i.e(actualTypeArguments, "getActualTypeArguments(...)");
        return kotlin.collections.o.z(actualTypeArguments);
    }

    @NotNull
    public static final ClassLoader d(@NotNull Class<?> cls) {
        kotlin.jvm.internal.i.f(cls, "<this>");
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        kotlin.jvm.internal.i.e(systemClassLoader, "getSystemClassLoader(...)");
        return systemClassLoader;
    }
}
