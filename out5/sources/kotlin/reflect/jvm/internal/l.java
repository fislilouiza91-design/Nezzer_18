package kotlin.reflect.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class l {

    @SourceDebugExtension({"SMAP\nRuntimeTypeMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RuntimeTypeMapper.kt\nkotlin/reflect/jvm/internal/JvmFunctionSignature$FakeJavaAnnotationConstructor\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,302:1\n6482#2:303\n*S KotlinDebug\n*F\n+ 1 RuntimeTypeMapper.kt\nkotlin/reflect/jvm/internal/JvmFunctionSignature$FakeJavaAnnotationConstructor\n*L\n88#1:303\n*E\n"})
    public static final class a extends l {

        @NotNull
        public final List<Method> a;

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.l$a$a, reason: collision with other inner class name */
        @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 RuntimeTypeMapper.kt\nkotlin/reflect/jvm/internal/JvmFunctionSignature$FakeJavaAnnotationConstructor\n*L\n1#1,102:1\n88#2:103\n*E\n"})
        public static final class C0110a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return fv1.a.a(((Method) t).getName(), ((Method) t2).getName());
            }
        }

        public a(@NotNull Class<?> jClass) {
            kotlin.jvm.internal.i.f(jClass, "jClass");
            Method[] declaredMethods = jClass.getDeclaredMethods();
            kotlin.jvm.internal.i.e(declaredMethods, "getDeclaredMethods(...)");
            this.a = kotlin.collections.o.x(declaredMethods, new C0110a());
        }

        @Override // kotlin.reflect.jvm.internal.l
        @NotNull
        public final String a() {
            return kotlin.collections.y.N(this.a, "", "<init>(", ")V", k.a, 24);
        }
    }

    public static final class b extends l {

        @NotNull
        public final Constructor<?> a;

        public b(@NotNull Constructor<?> constructor) {
            kotlin.jvm.internal.i.f(constructor, "constructor");
            this.a = constructor;
        }

        @Override // kotlin.reflect.jvm.internal.l
        @NotNull
        public final String a() {
            Class<?>[] parameterTypes = this.a.getParameterTypes();
            kotlin.jvm.internal.i.e(parameterTypes, "getParameterTypes(...)");
            return kotlin.collections.o.t(parameterTypes, "", "<init>(", ")V", m.a, 24);
        }
    }

    public static final class c extends l {

        @NotNull
        public final Method a;

        public c(@NotNull Method method) {
            kotlin.jvm.internal.i.f(method, "method");
            this.a = method;
        }

        @Override // kotlin.reflect.jvm.internal.l
        @NotNull
        public final String a() {
            return com.google.android.play.core.splitinstall.internal.q.c(this.a);
        }
    }

    public static final class d extends l {

        @NotNull
        public final hw1.d.b a;

        @NotNull
        public final String b;

        public d(@NotNull hw1.d.b bVar) {
            this.a = bVar;
            this.b = bVar.a();
        }

        @Override // kotlin.reflect.jvm.internal.l
        @NotNull
        public final String a() {
            return this.b;
        }
    }

    public static final class e extends l {

        @NotNull
        public final hw1.d.b a;

        @NotNull
        public final String b;

        public e(@NotNull hw1.d.b bVar) {
            this.a = bVar;
            this.b = bVar.a();
        }

        @Override // kotlin.reflect.jvm.internal.l
        @NotNull
        public final String a() {
            return this.b;
        }
    }

    @NotNull
    public abstract String a();
}
