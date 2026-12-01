package vv1;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.collections.o;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.load.kotlin.v;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import qv1.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {
    public static kotlin.reflect.jvm.internal.impl.resolve.constants.f a(Class cls) {
        int i = 0;
        while (cls.isArray()) {
            i++;
            cls = cls.getComponentType();
            kotlin.jvm.internal.i.e(cls, "getComponentType(...)");
        }
        if (!cls.isPrimitive()) {
            kotlin.reflect.jvm.internal.impl.name.b bVarA = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.a(cls);
            String str = kotlin.reflect.jvm.internal.impl.builtins.jvm.c.a;
            kotlin.reflect.jvm.internal.impl.name.c fqName = bVarA.a();
            kotlin.jvm.internal.i.f(fqName, "fqName");
            kotlin.reflect.jvm.internal.impl.name.b bVar = kotlin.reflect.jvm.internal.impl.builtins.jvm.c.h.get(fqName.a);
            if (bVar != null) {
                bVarA = bVar;
            }
            return new kotlin.reflect.jvm.internal.impl.resolve.constants.f(bVarA, i);
        }
        if (cls.equals(Void.TYPE)) {
            kotlin.reflect.jvm.internal.impl.name.c cVarG = n.a.d.g();
            return new kotlin.reflect.jvm.internal.impl.resolve.constants.f(new kotlin.reflect.jvm.internal.impl.name.b(cVarG.b(), cVarG.a.f()), i);
        }
        PrimitiveType primitiveType = JvmPrimitiveType.get(cls.getName()).getPrimitiveType();
        kotlin.jvm.internal.i.e(primitiveType, "getPrimitiveType(...)");
        if (i > 0) {
            kotlin.reflect.jvm.internal.impl.name.c topLevelFqName = primitiveType.getArrayTypeFqName();
            kotlin.jvm.internal.i.f(topLevelFqName, "topLevelFqName");
            return new kotlin.reflect.jvm.internal.impl.resolve.constants.f(new kotlin.reflect.jvm.internal.impl.name.b(topLevelFqName.b(), topLevelFqName.a.f()), i - 1);
        }
        kotlin.reflect.jvm.internal.impl.name.c topLevelFqName2 = primitiveType.getTypeFqName();
        kotlin.jvm.internal.i.f(topLevelFqName2, "topLevelFqName");
        return new kotlin.reflect.jvm.internal.impl.resolve.constants.f(new kotlin.reflect.jvm.internal.impl.name.b(topLevelFqName2.b(), topLevelFqName2.a.f()), i);
    }

    public static void b(v.c cVar, Annotation annotation) throws InvocationTargetException {
        Class clsB = jv1.a.b(jv1.a.a(annotation));
        v.a aVarB = cVar.b(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.a(clsB), new b(annotation));
        if (aVarB != null) {
            c(aVarB, annotation, clsB);
        }
    }

    public static void c(v.a aVar, Annotation annotation, Class cls) throws InvocationTargetException {
        kotlin.jvm.internal.a aVarA = kotlin.jvm.internal.b.a(cls.getDeclaredMethods());
        while (aVarA.hasNext()) {
            Method method = (Method) aVarA.next();
            int i = 0;
            try {
                Object objInvoke = method.invoke(annotation, new Object[0]);
                kotlin.jvm.internal.i.c(objInvoke);
                kotlin.reflect.jvm.internal.impl.name.f fVarI = kotlin.reflect.jvm.internal.impl.name.f.i(method.getName());
                Class<?> enclosingClass = objInvoke.getClass();
                if (enclosingClass.equals(Class.class)) {
                    aVar.d(fVarI, a((Class) objInvoke));
                } else if (h.a.contains(enclosingClass)) {
                    aVar.e(fVarI, objInvoke);
                } else {
                    List<kotlin.reflect.d<? extends Object>> list = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.a;
                    if (Enum.class.isAssignableFrom(enclosingClass)) {
                        if (!enclosingClass.isEnum()) {
                            enclosingClass = enclosingClass.getEnclosingClass();
                        }
                        kotlin.jvm.internal.i.c(enclosingClass);
                        aVar.c(fVarI, kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.a(enclosingClass), kotlin.reflect.jvm.internal.impl.name.f.i(((Enum) objInvoke).name()));
                    } else if (Annotation.class.isAssignableFrom(enclosingClass)) {
                        Class<?>[] interfaces = enclosingClass.getInterfaces();
                        kotlin.jvm.internal.i.e(interfaces, "getInterfaces(...)");
                        Class cls2 = (Class) o.w(interfaces);
                        kotlin.jvm.internal.i.c(cls2);
                        v.a aVarB = aVar.b(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.a(cls2), fVarI);
                        if (aVarB != null) {
                            c(aVarB, (Annotation) objInvoke, cls2);
                        }
                    } else {
                        if (!enclosingClass.isArray()) {
                            throw new UnsupportedOperationException("Unsupported annotation argument value (" + enclosingClass + "): " + objInvoke);
                        }
                        v.b bVarF = aVar.f(fVarI);
                        if (bVarF != null) {
                            Class<?> componentType = enclosingClass.getComponentType();
                            if (componentType.isEnum()) {
                                kotlin.reflect.jvm.internal.impl.name.b bVarA = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.a(componentType);
                                Object[] objArr = (Object[]) objInvoke;
                                int length = objArr.length;
                                while (i < length) {
                                    Object obj = objArr[i];
                                    kotlin.jvm.internal.i.d(obj, "null cannot be cast to non-null type kotlin.Enum<*>");
                                    bVarF.d(bVarA, kotlin.reflect.jvm.internal.impl.name.f.i(((Enum) obj).name()));
                                    i++;
                                }
                            } else if (componentType.equals(Class.class)) {
                                Object[] objArr2 = (Object[]) objInvoke;
                                int length2 = objArr2.length;
                                while (i < length2) {
                                    Object obj2 = objArr2[i];
                                    kotlin.jvm.internal.i.d(obj2, "null cannot be cast to non-null type java.lang.Class<*>");
                                    bVarF.e(a((Class) obj2));
                                    i++;
                                }
                            } else if (Annotation.class.isAssignableFrom(componentType)) {
                                Object[] objArr3 = (Object[]) objInvoke;
                                int length3 = objArr3.length;
                                while (i < length3) {
                                    Object obj3 = objArr3[i];
                                    v.a aVarB2 = bVarF.b(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.a(componentType));
                                    if (aVarB2 != null) {
                                        kotlin.jvm.internal.i.d(obj3, "null cannot be cast to non-null type kotlin.Annotation");
                                        c(aVarB2, (Annotation) obj3, componentType);
                                    }
                                    i++;
                                }
                            } else {
                                Object[] objArr4 = (Object[]) objInvoke;
                                int length4 = objArr4.length;
                                while (i < length4) {
                                    bVarF.c(objArr4[i]);
                                    i++;
                                }
                            }
                            bVarF.a();
                        }
                    }
                }
            } catch (IllegalAccessException unused) {
            }
        }
        aVar.a();
    }
}
