package vv1;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.load.java.a0;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.a.b;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.a.c;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.a.d;
import kotlin.reflect.jvm.internal.impl.load.kotlin.v;
import kotlin.reflect.jvm.internal.impl.load.kotlin.y;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f implements v {

    @NotNull
    public final Class<?> a;

    @NotNull
    public final KotlinClassHeader b;

    public static final class a {
        /* JADX WARN: Code duplicated, block: B:47:0x00d6  */
        @Nullable
        public static f a(@NotNull Class klass) {
            KotlinClassHeader kotlinClassHeader;
            v.a dVar;
            KotlinClassHeader.Kind kind;
            kotlin.jvm.internal.i.f(klass, "klass");
            kotlin.reflect.jvm.internal.impl.load.kotlin.header.a aVar = new kotlin.reflect.jvm.internal.impl.load.kotlin.header.a();
            aVar.a = null;
            aVar.b = null;
            aVar.c = 0;
            aVar.d = null;
            aVar.e = null;
            aVar.f = null;
            aVar.g = null;
            aVar.h = null;
            kotlin.jvm.internal.a aVarA = kotlin.jvm.internal.b.a(klass.getDeclaredAnnotations());
            while (aVarA.hasNext()) {
                Annotation annotation = (Annotation) aVarA.next();
                kotlin.jvm.internal.i.c(annotation);
                Class clsB = jv1.a.b(jv1.a.a(annotation));
                kotlin.reflect.jvm.internal.impl.name.b bVarA = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.a(clsB);
                kotlin.reflect.jvm.internal.impl.name.c cVarA = bVarA.a();
                if (cVarA.equals(a0.a)) {
                    dVar = aVar.new b();
                } else if (cVarA.equals(a0.o)) {
                    dVar = aVar.new c();
                } else if (kotlin.reflect.jvm.internal.impl.load.kotlin.header.a.i || aVar.g != null || (kind = (KotlinClassHeader.Kind) kotlin.reflect.jvm.internal.impl.load.kotlin.header.a.j.get(bVarA)) == null) {
                    dVar = null;
                } else {
                    aVar.g = kind;
                    dVar = aVar.new d();
                }
                if (dVar != null) {
                    c.c(dVar, annotation, clsB);
                }
            }
            gw1.c cVar = gw1.c.g;
            if (aVar.g == null || aVar.a == null) {
                kotlinClassHeader = null;
            } else {
                gw1.c cVar2 = new gw1.c(aVar.a, (aVar.c & 8) != 0);
                if (cVar2.b(cVar)) {
                    KotlinClassHeader.Kind kind2 = aVar.g;
                    if ((kind2 == KotlinClassHeader.Kind.CLASS || kind2 == KotlinClassHeader.Kind.FILE_FACADE || kind2 == KotlinClassHeader.Kind.MULTIFILE_CLASS_PART) && aVar.d == null) {
                        kotlinClassHeader = null;
                    }
                } else {
                    aVar.f = aVar.d;
                    aVar.d = null;
                }
                String[] strArr = aVar.h;
                if (strArr != null) {
                    hw1.a.a(strArr);
                }
                kotlinClassHeader = new KotlinClassHeader(aVar.g, cVar2, aVar.d, aVar.f, aVar.e, aVar.b, aVar.c);
            }
            if (kotlinClassHeader == null) {
                return null;
            }
            return new f(klass, kotlinClassHeader);
        }
    }

    public f() {
        throw null;
    }

    public f(Class cls, KotlinClassHeader kotlinClassHeader) {
        this.a = cls;
        this.b = kotlinClassHeader;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v
    public final void a(@NotNull kotlin.reflect.jvm.internal.impl.load.kotlin.d dVar) throws InvocationTargetException {
        Class<?> klass = this.a;
        kotlin.jvm.internal.i.f(klass, "klass");
        kotlin.jvm.internal.a aVarA = kotlin.jvm.internal.b.a(klass.getDeclaredMethods());
        while (aVarA.hasNext()) {
            Method method = (Method) aVarA.next();
            kotlin.reflect.jvm.internal.impl.name.f fVarI = kotlin.reflect.jvm.internal.impl.name.f.i(method.getName());
            StringBuilder sb = new StringBuilder("(");
            kotlin.jvm.internal.a aVarA2 = kotlin.jvm.internal.b.a(method.getParameterTypes());
            while (aVarA2.hasNext()) {
                Class cls = (Class) aVarA2.next();
                kotlin.jvm.internal.i.c(cls);
                sb.append(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.b(cls));
            }
            sb.append(")");
            Class<?> returnType = method.getReturnType();
            kotlin.jvm.internal.i.e(returnType, "getReturnType(...)");
            sb.append(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.b(returnType));
            String string = sb.toString();
            kotlin.jvm.internal.i.e(string, "toString(...)");
            kotlin.reflect.jvm.internal.impl.load.kotlin.d.a aVarA3 = dVar.a(fVarI, string);
            kotlin.jvm.internal.a aVarA4 = kotlin.jvm.internal.b.a(method.getDeclaredAnnotations());
            while (aVarA4.hasNext()) {
                Annotation annotation = (Annotation) aVarA4.next();
                kotlin.jvm.internal.i.c(annotation);
                c.b(aVarA3, annotation);
            }
            Annotation[][] parameterAnnotations = method.getParameterAnnotations();
            kotlin.jvm.internal.i.e(parameterAnnotations, "getParameterAnnotations(...)");
            Annotation[][] annotationArr = parameterAnnotations;
            int length = annotationArr.length;
            for (int i = 0; i < length; i++) {
                kotlin.jvm.internal.a aVarA5 = kotlin.jvm.internal.b.a(annotationArr[i]);
                while (aVarA5.hasNext()) {
                    Annotation annotation2 = (Annotation) aVarA5.next();
                    Class clsB = jv1.a.b(jv1.a.a(annotation2));
                    kotlin.reflect.jvm.internal.impl.load.kotlin.j jVarC = aVarA3.c(i, kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.a(clsB), new b(annotation2));
                    if (jVarC != null) {
                        c.c(jVarC, annotation2, clsB);
                    }
                }
            }
            aVarA3.a();
        }
        kotlin.jvm.internal.a aVarA6 = kotlin.jvm.internal.b.a(klass.getDeclaredConstructors());
        while (aVarA6.hasNext()) {
            Constructor constructor = (Constructor) aVarA6.next();
            kotlin.reflect.jvm.internal.impl.name.f fVar = kotlin.reflect.jvm.internal.impl.name.h.e;
            kotlin.jvm.internal.i.c(constructor);
            StringBuilder sb2 = new StringBuilder("(");
            kotlin.jvm.internal.a aVarA7 = kotlin.jvm.internal.b.a(constructor.getParameterTypes());
            while (aVarA7.hasNext()) {
                Class cls2 = (Class) aVarA7.next();
                kotlin.jvm.internal.i.c(cls2);
                sb2.append(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.b(cls2));
            }
            sb2.append(")V");
            String string2 = sb2.toString();
            kotlin.jvm.internal.i.e(string2, "toString(...)");
            kotlin.reflect.jvm.internal.impl.load.kotlin.d.a aVarA8 = dVar.a(fVar, string2);
            kotlin.jvm.internal.a aVarA9 = kotlin.jvm.internal.b.a(constructor.getDeclaredAnnotations());
            while (aVarA9.hasNext()) {
                Annotation annotation3 = (Annotation) aVarA9.next();
                kotlin.jvm.internal.i.c(annotation3);
                c.b(aVarA8, annotation3);
            }
            Annotation[][] parameterAnnotations2 = constructor.getParameterAnnotations();
            kotlin.jvm.internal.i.c(parameterAnnotations2);
            if (parameterAnnotations2.length != 0) {
                int length2 = constructor.getParameterTypes().length - parameterAnnotations2.length;
                int length3 = parameterAnnotations2.length;
                for (int i2 = 0; i2 < length3; i2++) {
                    kotlin.jvm.internal.a aVarA10 = kotlin.jvm.internal.b.a(parameterAnnotations2[i2]);
                    while (aVarA10.hasNext()) {
                        Annotation annotation4 = (Annotation) aVarA10.next();
                        Class clsB2 = jv1.a.b(jv1.a.a(annotation4));
                        kotlin.reflect.jvm.internal.impl.load.kotlin.j jVarC2 = aVarA8.c(i2 + length2, kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.a(clsB2), new b(annotation4));
                        if (jVarC2 != null) {
                            c.c(jVarC2, annotation4, clsB2);
                        }
                    }
                }
            }
            aVarA8.a();
        }
        kotlin.jvm.internal.a aVarA11 = kotlin.jvm.internal.b.a(klass.getDeclaredFields());
        while (aVarA11.hasNext()) {
            Field field = (Field) aVarA11.next();
            kotlin.reflect.jvm.internal.impl.name.f fVarI2 = kotlin.reflect.jvm.internal.impl.name.f.i(field.getName());
            Class<?> type = field.getType();
            kotlin.jvm.internal.i.e(type, "getType(...)");
            String desc = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.b(type);
            kotlin.jvm.internal.i.f(desc, "desc");
            String strB = fVarI2.b();
            kotlin.jvm.internal.i.e(strB, "asString(...)");
            y yVar = new y(ah1.e.a('#', strB, desc));
            ArrayList arrayList = new ArrayList();
            kotlin.jvm.internal.a aVarA12 = kotlin.jvm.internal.b.a(field.getDeclaredAnnotations());
            while (aVarA12.hasNext()) {
                Annotation annotation5 = (Annotation) aVarA12.next();
                kotlin.jvm.internal.i.c(annotation5);
                Class clsB3 = jv1.a.b(jv1.a.a(annotation5));
                kotlin.reflect.jvm.internal.impl.load.kotlin.j jVarQ = dVar.a.q(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.a(clsB3), new b(annotation5), arrayList);
                if (jVarQ != null) {
                    c.c(jVarQ, annotation5, clsB3);
                }
            }
            if (!arrayList.isEmpty()) {
                dVar.b.put(yVar, arrayList);
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v
    public final void b(@NotNull v.c cVar) {
        Class<?> klass = this.a;
        kotlin.jvm.internal.i.f(klass, "klass");
        kotlin.jvm.internal.a aVarA = kotlin.jvm.internal.b.a(klass.getDeclaredAnnotations());
        while (aVarA.hasNext()) {
            Annotation annotation = (Annotation) aVarA.next();
            kotlin.jvm.internal.i.c(annotation);
            c.b(cVar, annotation);
        }
        cVar.a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v
    @NotNull
    public final KotlinClassHeader c() {
        return this.b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.b d() {
        return kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.a(this.a);
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof f) {
            return kotlin.jvm.internal.i.a(this.a, ((f) obj).a);
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.v
    @NotNull
    public final String getLocation() {
        return t.q(this.a.getName(), '.', '/').concat(".class");
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public final String toString() {
        return f.class.getName() + ": " + this.a;
    }
}
