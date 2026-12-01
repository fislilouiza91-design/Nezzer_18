package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nAnnotationConstructorCaller.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotationConstructorCaller.kt\nkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,181:1\n1563#2:182\n1634#2,3:183\n1563#2:186\n1634#2,2:187\n1636#2:190\n1563#2:191\n1634#2,3:192\n1563#2:195\n1634#2,3:196\n1#3:189\n11318#4:199\n11429#4,4:200\n*S KotlinDebug\n*F\n+ 1 AnnotationConstructorCaller.kt\nkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller\n*L\n28#1:182\n28#1:183,3\n35#1:186\n35#1:187,2\n35#1:190\n37#1:191\n37#1:192,3\n20#1:195\n20#1:196,3\n53#1:199\n53#1:200,4\n*E\n"})
public final class AnnotationConstructorCaller implements f {

    @NotNull
    public final Class<?> a;

    @NotNull
    public final ArrayList b;

    @NotNull
    public final CallMode c;

    @NotNull
    public final List<Method> d;

    @NotNull
    public final ArrayList e;

    @NotNull
    public final ArrayList f;

    @NotNull
    public final ArrayList g;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;", "", "<init>", "(Ljava/lang/String;I)V", "CALL_BY_NAME", "POSITIONAL_CALL", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum CallMode {
        CALL_BY_NAME,
        POSITIONAL_CALL;

        private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;", "", "<init>", "(Ljava/lang/String;I)V", "JAVA", "KOTLIN", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Origin {
        JAVA,
        KOTLIN;

        private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());
    }

    public AnnotationConstructorCaller(@NotNull Class jClass, @NotNull ArrayList arrayList, @NotNull CallMode callMode, @NotNull Origin origin, @NotNull List methods) {
        kotlin.jvm.internal.i.f(jClass, "jClass");
        kotlin.jvm.internal.i.f(callMode, "callMode");
        kotlin.jvm.internal.i.f(origin, "origin");
        kotlin.jvm.internal.i.f(methods, "methods");
        this.a = jClass;
        this.b = arrayList;
        this.c = callMode;
        this.d = methods;
        List list = methods;
        ArrayList arrayList2 = new ArrayList(s.m(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Method) it.next()).getGenericReturnType());
        }
        this.e = arrayList2;
        List<Method> list2 = this.d;
        ArrayList arrayList3 = new ArrayList(s.m(list2));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            Class<?> returnType = ((Method) it2.next()).getReturnType();
            kotlin.jvm.internal.i.c(returnType);
            List<kotlin.reflect.d<? extends Object>> list3 = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.a;
            Class<? extends Object> cls = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.c.get(returnType);
            if (cls != null) {
                returnType = cls;
            }
            arrayList3.add(returnType);
        }
        this.f = arrayList3;
        List<Method> list4 = this.d;
        ArrayList arrayList4 = new ArrayList(s.m(list4));
        Iterator<T> it3 = list4.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((Method) it3.next()).getDefaultValue());
        }
        this.g = arrayList4;
        if (this.c == CallMode.POSITIONAL_CALL && origin == Origin.JAVA) {
            ArrayList arrayList5 = this.b;
            kotlin.jvm.internal.i.f(arrayList5, "<this>");
            ArrayList arrayList6 = new ArrayList(s.m(arrayList5));
            boolean z = false;
            for (Object obj : arrayList5) {
                boolean z2 = true;
                if (!z && kotlin.jvm.internal.i.a(obj, "value")) {
                    z = true;
                    z2 = false;
                }
                if (z2) {
                    arrayList6.add(obj);
                }
            }
            if (!arrayList6.isEmpty()) {
                throw new UnsupportedOperationException("Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead.");
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.calls.f
    @NotNull
    public final List<Type> a() {
        return this.e;
    }

    @Override // kotlin.reflect.jvm.internal.calls.f
    public final /* bridge */ /* synthetic */ Member b() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.calls.f
    public final boolean c() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0039  */
    @Override // kotlin.reflect.jvm.internal.calls.f
    @Nullable
    public final Object call(@NotNull Object[] args) {
        String qualifiedName;
        kotlin.jvm.internal.i.f(args, "args");
        f.a.a(this, args);
        ArrayList arrayList = new ArrayList(args.length);
        int length = args.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.b;
            if (i >= length) {
                return d.a(this.a, i0.p(y.o0(arrayList2, arrayList)), this.d);
            }
            Object array = args[i];
            int i3 = i2 + 1;
            ArrayList arrayList3 = this.f;
            if (array == null && this.c == CallMode.CALL_BY_NAME) {
                array = this.g.get(i2);
            } else {
                Class cls = (Class) arrayList3.get(i2);
                if (array instanceof Class) {
                    array = null;
                } else {
                    if (array instanceof kotlin.reflect.d) {
                        array = jv1.a.b((kotlin.reflect.d) array);
                    } else if (array instanceof Object[]) {
                        Object[] objArr = (Object[]) array;
                        if (objArr instanceof Class[]) {
                            array = null;
                        } else if (objArr instanceof kotlin.reflect.d[]) {
                            kotlin.jvm.internal.i.d(array, "null cannot be cast to non-null type kotlin.Array<kotlin.reflect.KClass<*>>");
                            kotlin.reflect.d[] dVarArr = (kotlin.reflect.d[]) array;
                            ArrayList arrayList4 = new ArrayList(dVarArr.length);
                            for (kotlin.reflect.d dVar : dVarArr) {
                                arrayList4.add(jv1.a.b(dVar));
                            }
                            array = arrayList4.toArray(new Class[0]);
                        } else {
                            array = objArr;
                        }
                    }
                    if (!cls.isInstance(array)) {
                        array = null;
                    }
                }
            }
            if (array == null) {
                String str = (String) arrayList2.get(i2);
                Class cls2 = (Class) arrayList3.get(i2);
                kotlin.reflect.d orCreateKotlinClass = kotlin.jvm.internal.i.a(cls2, Class.class) ? kotlin.jvm.internal.l.a.getOrCreateKotlinClass(kotlin.reflect.d.class) : (cls2.isArray() && kotlin.jvm.internal.i.a(cls2.getComponentType(), Class.class)) ? kotlin.jvm.internal.l.a.getOrCreateKotlinClass(kotlin.reflect.d[].class) : jv1.a.e(cls2);
                if (kotlin.jvm.internal.i.a(orCreateKotlinClass.getQualifiedName(), kotlin.jvm.internal.l.a.getOrCreateKotlinClass(Object[].class).getQualifiedName())) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(orCreateKotlinClass.getQualifiedName());
                    sb.append('<');
                    Class<?> componentType = jv1.a.b(orCreateKotlinClass).getComponentType();
                    kotlin.jvm.internal.i.e(componentType, "getComponentType(...)");
                    sb.append(jv1.a.e(componentType).getQualifiedName());
                    sb.append('>');
                    qualifiedName = sb.toString();
                } else {
                    qualifiedName = orCreateKotlinClass.getQualifiedName();
                }
                throw new IllegalArgumentException("Argument #" + i2 + ' ' + str + " is not of the required type " + qualifiedName);
            }
            arrayList.add(array);
            i++;
            i2 = i3;
        }
    }

    @Override // kotlin.reflect.jvm.internal.calls.f
    @NotNull
    public final Type getReturnType() {
        return this.a;
    }

    public /* synthetic */ AnnotationConstructorCaller(Class cls, ArrayList arrayList, CallMode callMode, Origin origin) {
        ArrayList arrayList2 = new ArrayList(s.m(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(cls.getDeclaredMethod((String) it.next(), new Class[0]));
        }
        this(cls, arrayList, callMode, origin, arrayList2);
    }
}
