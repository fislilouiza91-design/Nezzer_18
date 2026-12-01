package kotlin.reflect.jvm.internal.calls;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.o;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nAnnotationConstructorCaller.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotationConstructorCaller.kt\nkotlin/reflect/jvm/internal/calls/AnnotationConstructorCallerKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,181:1\n11228#2:182\n11563#2,3:183\n37#3:186\n36#3,3:187\n18#3:197\n1563#4:190\n1634#4,3:191\n1740#4,3:194\n*S KotlinDebug\n*F\n+ 1 AnnotationConstructorCaller.kt\nkotlin/reflect/jvm/internal/calls/AnnotationConstructorCallerKt\n*L\n75#1:182\n75#1:183,3\n75#1:186\n75#1:187,3\n173#1:197\n102#1:190\n102#1:191,3\n106#1:194,3\n*E\n"})
public final class d {
    @NotNull
    public static final <T> T a(@NotNull final Class<T> annotationClass, @NotNull final Map<String, ? extends Object> map, @NotNull final List<Method> methods) {
        kotlin.jvm.internal.i.f(annotationClass, "annotationClass");
        kotlin.jvm.internal.i.f(methods, "methods");
        final kotlin.e eVarB = kotlin.f.b(new a(map, 0));
        final kotlin.e eVarB2 = kotlin.f.b(new b(annotationClass, map));
        T t = (T) Proxy.newProxyInstance(annotationClass.getClassLoader(), new Class[]{annotationClass}, new InvocationHandler(annotationClass, map, eVarB2, eVarB, methods) { // from class: kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt$$Lambda$2
            public final Class a;
            public final Map b;
            public final kotlin.e c;
            public final kotlin.e d;
            public final List e;

            {
                this.a = annotationClass;
                this.b = map;
                this.c = eVarB2;
                this.d = eVarB;
                this.e = methods;
            }

            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) throws IllegalAccessException, InvocationTargetException {
                boolean zA;
                boolean z;
                String name = method.getName();
                Class cls = this.a;
                if (name != null) {
                    int iHashCode = name.hashCode();
                    if (iHashCode != -1776922004) {
                        if (iHashCode != 147696667) {
                            if (iHashCode == 1444986633 && name.equals("annotationType")) {
                                return cls;
                            }
                        } else if (name.equals("hashCode")) {
                            return Integer.valueOf(((Number) this.d.getValue()).intValue());
                        }
                    } else if (name.equals("toString")) {
                        return (String) this.c.getValue();
                    }
                }
                boolean zA2 = kotlin.jvm.internal.i.a(name, "equals");
                Map map2 = this.b;
                boolean z2 = false;
                if (!zA2 || objArr == null || objArr.length != 1) {
                    if (map2.containsKey(name)) {
                        return map2.get(name);
                    }
                    StringBuilder sb = new StringBuilder("Method is not supported: ");
                    sb.append(method);
                    sb.append(" (args: ");
                    if (objArr == null) {
                        objArr = new Object[0];
                    }
                    sb.append(o.z(objArr));
                    sb.append(')');
                    throw new KotlinReflectionInternalError(sb.toString());
                }
                Object objW = o.w(objArr);
                Annotation annotation = objW instanceof Annotation ? (Annotation) objW : null;
                if (kotlin.jvm.internal.i.a(annotation != null ? jv1.a.b(jv1.a.a(annotation)) : null, cls)) {
                    List list = this.e;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z = true;
                                break;
                            }
                            Method method2 = (Method) it.next();
                            Object obj2 = map2.get(method2.getName());
                            Object objInvoke = method2.invoke(objW, new Object[0]);
                            if (obj2 instanceof boolean[]) {
                                kotlin.jvm.internal.i.d(objInvoke, "null cannot be cast to non-null type kotlin.BooleanArray");
                                zA = Arrays.equals((boolean[]) obj2, (boolean[]) objInvoke);
                            } else if (obj2 instanceof char[]) {
                                kotlin.jvm.internal.i.d(objInvoke, "null cannot be cast to non-null type kotlin.CharArray");
                                zA = Arrays.equals((char[]) obj2, (char[]) objInvoke);
                            } else if (obj2 instanceof byte[]) {
                                kotlin.jvm.internal.i.d(objInvoke, "null cannot be cast to non-null type kotlin.ByteArray");
                                zA = Arrays.equals((byte[]) obj2, (byte[]) objInvoke);
                            } else if (obj2 instanceof short[]) {
                                kotlin.jvm.internal.i.d(objInvoke, "null cannot be cast to non-null type kotlin.ShortArray");
                                zA = Arrays.equals((short[]) obj2, (short[]) objInvoke);
                            } else if (obj2 instanceof int[]) {
                                kotlin.jvm.internal.i.d(objInvoke, "null cannot be cast to non-null type kotlin.IntArray");
                                zA = Arrays.equals((int[]) obj2, (int[]) objInvoke);
                            } else if (obj2 instanceof float[]) {
                                kotlin.jvm.internal.i.d(objInvoke, "null cannot be cast to non-null type kotlin.FloatArray");
                                zA = Arrays.equals((float[]) obj2, (float[]) objInvoke);
                            } else if (obj2 instanceof long[]) {
                                kotlin.jvm.internal.i.d(objInvoke, "null cannot be cast to non-null type kotlin.LongArray");
                                zA = Arrays.equals((long[]) obj2, (long[]) objInvoke);
                            } else if (obj2 instanceof double[]) {
                                kotlin.jvm.internal.i.d(objInvoke, "null cannot be cast to non-null type kotlin.DoubleArray");
                                zA = Arrays.equals((double[]) obj2, (double[]) objInvoke);
                            } else if (obj2 instanceof Object[]) {
                                kotlin.jvm.internal.i.d(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
                                zA = Arrays.equals((Object[]) obj2, (Object[]) objInvoke);
                            } else {
                                zA = kotlin.jvm.internal.i.a(obj2, objInvoke);
                            }
                            if (!zA) {
                                z = false;
                                break;
                            }
                        }
                    } else {
                        z = true;
                        break;
                    }
                    if (z) {
                        z2 = true;
                    }
                }
                return Boolean.valueOf(z2);
            }
        });
        kotlin.jvm.internal.i.d(t, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.createAnnotationInstance");
        return t;
    }
}
