package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.o;
import kotlin.collections.q;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nCallerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,281:1\n1#2:282\n*E\n"})
public abstract class g<M extends Member> implements kotlin.reflect.jvm.internal.calls.f<M> {

    @NotNull
    public final M a;

    @NotNull
    public final Type b;

    @Nullable
    public final Class<?> c;

    @NotNull
    public final List<Type> d;

    @SourceDebugExtension({"SMAP\nCallerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$AccessorForHiddenBoundConstructor\n+ 2 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Companion\n*L\n1#1,281:1\n278#2:282\n*S KotlinDebug\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$AccessorForHiddenBoundConstructor\n*L\n76#1:282\n*E\n"})
    public static final class a extends g<Constructor<?>> implements kotlin.reflect.jvm.internal.calls.e {

        @Nullable
        public final Object e;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(@NotNull Constructor<?> constructor, @Nullable Object obj) {
            kotlin.jvm.internal.i.f(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            kotlin.jvm.internal.i.e(declaringClass, "getDeclaringClass(...)");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            kotlin.jvm.internal.i.e(genericParameterTypes, "getGenericParameterTypes(...)");
            super(constructor, declaringClass, null, (Type[]) (genericParameterTypes.length <= 2 ? new Type[0] : kotlin.collections.l.e(1, genericParameterTypes.length - 1, genericParameterTypes)));
            this.e = obj;
        }

        @Override // kotlin.reflect.jvm.internal.calls.f
        @Nullable
        public final Object call(@NotNull Object[] args) {
            kotlin.jvm.internal.i.f(args, "args");
            kotlin.reflect.jvm.internal.calls.f.a.a(this, args);
            Constructor constructor = (Constructor) this.a;
            n nVar = new n(3);
            nVar.a(this.e);
            nVar.b(args);
            nVar.a(null);
            ArrayList<Object> arrayList = nVar.a;
            return constructor.newInstance(arrayList.toArray(new Object[arrayList.size()]));
        }
    }

    @SourceDebugExtension({"SMAP\nCallerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$AccessorForHiddenConstructor\n+ 2 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Companion\n*L\n1#1,281:1\n274#2:282\n*S KotlinDebug\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$AccessorForHiddenConstructor\n*L\n62#1:282\n*E\n"})
    public static final class b extends g<Constructor<?>> {
        @Override // kotlin.reflect.jvm.internal.calls.f
        @Nullable
        public final Object call(@NotNull Object[] args) {
            kotlin.jvm.internal.i.f(args, "args");
            kotlin.reflect.jvm.internal.calls.f.a.a(this, args);
            Constructor constructor = (Constructor) this.a;
            n nVar = new n(2);
            nVar.b(args);
            nVar.a(null);
            ArrayList<Object> arrayList = nVar.a;
            return constructor.newInstance(arrayList.toArray(new Object[arrayList.size()]));
        }
    }

    public static final class c extends g<Constructor<?>> implements kotlin.reflect.jvm.internal.calls.e {

        @Nullable
        public final Object e;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(@NotNull Constructor<?> constructor, @Nullable Object obj) {
            kotlin.jvm.internal.i.f(constructor, "constructor");
            Class<?> declaringClass = constructor.getDeclaringClass();
            kotlin.jvm.internal.i.e(declaringClass, "getDeclaringClass(...)");
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            kotlin.jvm.internal.i.e(genericParameterTypes, "getGenericParameterTypes(...)");
            super(constructor, declaringClass, null, genericParameterTypes);
            this.e = obj;
        }

        @Override // kotlin.reflect.jvm.internal.calls.f
        @Nullable
        public final Object call(@NotNull Object[] args) {
            kotlin.jvm.internal.i.f(args, "args");
            kotlin.reflect.jvm.internal.calls.f.a.a(this, args);
            Constructor constructor = (Constructor) this.a;
            n nVar = new n(2);
            nVar.a(this.e);
            nVar.b(args);
            ArrayList<Object> arrayList = nVar.a;
            return constructor.newInstance(arrayList.toArray(new Object[arrayList.size()]));
        }
    }

    public static final class d extends g<Constructor<?>> {
        @Override // kotlin.reflect.jvm.internal.calls.f
        @Nullable
        public final Object call(@NotNull Object[] args) {
            kotlin.jvm.internal.i.f(args, "args");
            kotlin.reflect.jvm.internal.calls.f.a.a(this, args);
            return ((Constructor) this.a).newInstance(Arrays.copyOf(args, args.length));
        }
    }

    public static abstract class e extends g<Field> {

        public static final class a extends e implements kotlin.reflect.jvm.internal.calls.e {

            @Nullable
            public final Object e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull Field field, @Nullable Object obj) {
                super(field, false);
                kotlin.jvm.internal.i.f(field, "field");
                this.e = obj;
            }

            @Override // kotlin.reflect.jvm.internal.calls.g.e, kotlin.reflect.jvm.internal.calls.f
            @Nullable
            public final Object call(@NotNull Object[] args) {
                kotlin.jvm.internal.i.f(args, "args");
                kotlin.reflect.jvm.internal.calls.f.a.a(this, args);
                return ((Field) this.a).get(this.e);
            }
        }

        public static final class b extends e implements kotlin.reflect.jvm.internal.calls.e {
        }

        public static final class c extends e {
        }

        public static final class d extends e {
            @Override // kotlin.reflect.jvm.internal.calls.g
            public final void d(@NotNull Object[] args) {
                kotlin.jvm.internal.i.f(args, "args");
                kotlin.reflect.jvm.internal.calls.f.a.a(this, args);
                e(o.n(args));
            }
        }

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.calls.g$e$e, reason: collision with other inner class name */
        public static final class C0090e extends e {
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public e(Field field, boolean z) {
            Type genericType = field.getGenericType();
            kotlin.jvm.internal.i.e(genericType, "getGenericType(...)");
            super(field, genericType, z ? field.getDeclaringClass() : null, new Type[0]);
        }

        @Override // kotlin.reflect.jvm.internal.calls.f
        @Nullable
        public Object call(@NotNull Object[] args) {
            kotlin.jvm.internal.i.f(args, "args");
            d(args);
            return ((Field) this.a).get(this.c != null ? o.m(args) : null);
        }
    }

    public static abstract class f extends g<Field> {
        public final boolean e;

        public static final class a extends f implements kotlin.reflect.jvm.internal.calls.e {

            @Nullable
            public final Object f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull Field field, boolean z, @Nullable Object obj) {
                super(field, z, false);
                kotlin.jvm.internal.i.f(field, "field");
                this.f = obj;
            }

            @Override // kotlin.reflect.jvm.internal.calls.g.f, kotlin.reflect.jvm.internal.calls.f
            @NotNull
            public final Object call(@NotNull Object[] args) throws IllegalAccessException {
                kotlin.jvm.internal.i.f(args, "args");
                d(args);
                ((Field) this.a).set(this.f, o.m(args));
                return kotlin.l.a;
            }
        }

        public static final class b extends f implements kotlin.reflect.jvm.internal.calls.e {
            @Override // kotlin.reflect.jvm.internal.calls.g.f, kotlin.reflect.jvm.internal.calls.f
            @NotNull
            public final Object call(@NotNull Object[] args) throws IllegalAccessException {
                kotlin.jvm.internal.i.f(args, "args");
                d(args);
                ((Field) this.a).set(null, o.u(args));
                return kotlin.l.a;
            }
        }

        public static final class c extends f {
        }

        public static final class d extends f {
            @Override // kotlin.reflect.jvm.internal.calls.g.f, kotlin.reflect.jvm.internal.calls.g
            public final void d(@NotNull Object[] args) {
                kotlin.jvm.internal.i.f(args, "args");
                super.d(args);
                e(o.n(args));
            }
        }

        public static final class e extends f {
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public f(Field field, boolean z, boolean z2) {
            Class TYPE = Void.TYPE;
            kotlin.jvm.internal.i.e(TYPE, "TYPE");
            super(field, TYPE, z2 ? field.getDeclaringClass() : null, new Type[]{field.getGenericType()});
            this.e = z;
        }

        @Override // kotlin.reflect.jvm.internal.calls.f
        @Nullable
        public Object call(@NotNull Object[] args) throws IllegalAccessException {
            kotlin.jvm.internal.i.f(args, "args");
            d(args);
            ((Field) this.a).set(this.c != null ? o.m(args) : null, o.u(args));
            return kotlin.l.a;
        }

        @Override // kotlin.reflect.jvm.internal.calls.g
        public void d(@NotNull Object[] args) {
            kotlin.jvm.internal.i.f(args, "args");
            kotlin.reflect.jvm.internal.calls.f.a.a(this, args);
            if (this.e && o.u(args) == null) {
                throw new IllegalArgumentException("null is not allowed as a value for this property.");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0029  */
    /* JADX WARN: Multi-variable type inference failed */
    public g(Member member, Type type, Class cls, Type[] typeArr) {
        List<Type> listZ;
        this.a = member;
        this.b = type;
        this.c = cls;
        if (cls != null) {
            n nVar = new n(2);
            nVar.a(cls);
            nVar.b(typeArr);
            ArrayList<Object> arrayList = nVar.a;
            listZ = r.g(arrayList.toArray(new Type[arrayList.size()]));
            listZ = listZ == null ? o.z(typeArr) : listZ;
        }
        this.d = listZ;
    }

    @Override // kotlin.reflect.jvm.internal.calls.f
    @NotNull
    public final List<Type> a() {
        return this.d;
    }

    @Override // kotlin.reflect.jvm.internal.calls.f
    @NotNull
    public final M b() {
        return this.a;
    }

    @Override // kotlin.reflect.jvm.internal.calls.f
    public final boolean c() {
        return false;
    }

    public void d(@NotNull Object[] objArr) {
        kotlin.reflect.jvm.internal.calls.f.a.a(this, objArr);
    }

    public final void e(@Nullable Object obj) {
        if (obj == null || !this.a.getDeclaringClass().isInstance(obj)) {
            throw new IllegalArgumentException("An object member requires the object instance passed as the first argument.");
        }
    }

    @Override // kotlin.reflect.jvm.internal.calls.f
    @NotNull
    public final Type getReturnType() {
        return this.b;
    }

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.calls.g$g, reason: collision with other inner class name */
    public static abstract class AbstractC0091g extends g<Method> {
        public final boolean e;

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.calls.g$g$a */
        public static final class a extends AbstractC0091g implements kotlin.reflect.jvm.internal.calls.e {

            @Nullable
            public final Object f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull Method method, @Nullable Object obj) {
                super(method, false, 4);
                kotlin.jvm.internal.i.f(method, "method");
                this.f = obj;
            }

            @Override // kotlin.reflect.jvm.internal.calls.f
            @Nullable
            public final Object call(@NotNull Object[] args) {
                kotlin.jvm.internal.i.f(args, "args");
                kotlin.reflect.jvm.internal.calls.f.a.a(this, args);
                return f(this.f, args);
            }
        }

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.calls.g$g$b */
        public static final class b extends AbstractC0091g implements kotlin.reflect.jvm.internal.calls.e {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull Method method) {
                super(method, false, 4);
                kotlin.jvm.internal.i.f(method, "method");
            }

            @Override // kotlin.reflect.jvm.internal.calls.f
            @Nullable
            public final Object call(@NotNull Object[] args) {
                kotlin.jvm.internal.i.f(args, "args");
                kotlin.reflect.jvm.internal.calls.f.a.a(this, args);
                return f(null, args);
            }
        }

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.calls.g$g$c */
        @SourceDebugExtension({"SMAP\nCallerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStatic\n+ 2 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Companion\n*L\n1#1,281:1\n270#2:282\n*S KotlinDebug\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStatic\n*L\n142#1:282\n*E\n"})
        public static final class c extends AbstractC0091g implements kotlin.reflect.jvm.internal.calls.e {
            public final boolean f;

            @Nullable
            public final Object g;

            /* JADX WARN: Illegal instructions before constructor call */
            public c(@NotNull Method method, boolean z, @Nullable Object obj) {
                kotlin.jvm.internal.i.f(method, "method");
                Type[] genericParameterTypes = method.getGenericParameterTypes();
                kotlin.jvm.internal.i.e(genericParameterTypes, "getGenericParameterTypes(...)");
                super(method, false, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : kotlin.collections.l.e(1, genericParameterTypes.length, genericParameterTypes)));
                this.f = z;
                this.g = obj;
            }

            @Override // kotlin.reflect.jvm.internal.calls.f
            @Nullable
            public final Object call(@NotNull Object[] args) {
                kotlin.jvm.internal.i.f(args, "args");
                kotlin.reflect.jvm.internal.calls.f.a.a(this, args);
                n nVar = new n(2);
                nVar.a(this.g);
                nVar.b(args);
                ArrayList<Object> arrayList = nVar.a;
                return f(null, arrayList.toArray(new Object[arrayList.size()]));
            }
        }

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.calls.g$g$d */
        @SourceDebugExtension({"SMAP\nCallerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStaticMultiFieldValueClass\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,281:1\n37#2:282\n36#2,3:283\n*S KotlinDebug\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStaticMultiFieldValueClass\n*L\n155#1:282\n155#1:283,3\n*E\n"})
        public static final class d extends AbstractC0091g implements kotlin.reflect.jvm.internal.calls.e {

            @NotNull
            public final Object[] f;

            /* JADX WARN: Illegal instructions before constructor call */
            public d(@NotNull Method method, @NotNull Object[] boundReceiverComponents) {
                Collection collectionB;
                kotlin.jvm.internal.i.f(method, "method");
                kotlin.jvm.internal.i.f(boundReceiverComponents, "boundReceiverComponents");
                Type[] genericParameterTypes = method.getGenericParameterTypes();
                kotlin.jvm.internal.i.e(genericParameterTypes, "getGenericParameterTypes(...)");
                int length = boundReceiverComponents.length;
                if (length < 0) {
                    throw new IllegalArgumentException(androidx.core.os.l.c(length, "Requested element count ", " is less than zero.").toString());
                }
                int length2 = genericParameterTypes.length - length;
                length2 = length2 < 0 ? 0 : length2;
                if (length2 < 0) {
                    throw new IllegalArgumentException(androidx.core.os.l.c(length2, "Requested element count ", " is less than zero.").toString());
                }
                if (length2 == 0) {
                    collectionB = EmptyList.INSTANCE;
                } else {
                    int length3 = genericParameterTypes.length;
                    if (length2 >= length3) {
                        collectionB = o.z(genericParameterTypes);
                    } else if (length2 == 1) {
                        collectionB = q.b(genericParameterTypes[length3 - 1]);
                    } else {
                        ArrayList arrayList = new ArrayList(length2);
                        for (int i = length3 - length2; i < length3; i++) {
                            arrayList.add(genericParameterTypes[i]);
                        }
                        collectionB = arrayList;
                    }
                }
                super(method, false, (Type[]) collectionB.toArray(new Type[0]));
                this.f = boundReceiverComponents;
            }

            @Override // kotlin.reflect.jvm.internal.calls.f
            @Nullable
            public final Object call(@NotNull Object[] args) {
                kotlin.jvm.internal.i.f(args, "args");
                kotlin.reflect.jvm.internal.calls.f.a.a(this, args);
                n nVar = new n(2);
                nVar.b(this.f);
                nVar.b(args);
                ArrayList<Object> arrayList = nVar.a;
                return f(null, arrayList.toArray(new Object[arrayList.size()]));
            }
        }

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.calls.g$g$e */
        @SourceDebugExtension({"SMAP\nCallerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Method$Instance\n+ 2 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Companion\n*L\n1#1,281:1\n270#2:282\n*S KotlinDebug\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Method$Instance\n*L\n113#1:282\n*E\n"})
        public static final class e extends AbstractC0091g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(@NotNull Method method) {
                super(method, false, 6);
                kotlin.jvm.internal.i.f(method, "method");
            }

            @Override // kotlin.reflect.jvm.internal.calls.f
            @Nullable
            public final Object call(@NotNull Object[] args) {
                kotlin.jvm.internal.i.f(args, "args");
                kotlin.reflect.jvm.internal.calls.f.a.a(this, args);
                return f(args[0], args.length <= 1 ? new Object[0] : kotlin.collections.l.e(1, args.length, args));
            }
        }

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.calls.g$g$f */
        @SourceDebugExtension({"SMAP\nCallerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Method$JvmStaticInObject\n+ 2 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Companion\n*L\n1#1,281:1\n270#2:282\n*S KotlinDebug\n*F\n+ 1 CallerImpl.kt\nkotlin/reflect/jvm/internal/calls/CallerImpl$Method$JvmStaticInObject\n*L\n121#1:282\n*E\n"})
        public static final class f extends AbstractC0091g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(@NotNull Method method) {
                super(method, true, 4);
                kotlin.jvm.internal.i.f(method, "method");
            }

            @Override // kotlin.reflect.jvm.internal.calls.f
            @Nullable
            public final Object call(@NotNull Object[] args) {
                kotlin.jvm.internal.i.f(args, "args");
                kotlin.reflect.jvm.internal.calls.f.a.a(this, args);
                e(o.n(args));
                return f(null, args.length <= 1 ? new Object[0] : kotlin.collections.l.e(1, args.length, args));
            }
        }

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.calls.g$g$g, reason: collision with other inner class name */
        public static final class C0092g extends AbstractC0091g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0092g(@NotNull Method method) {
                super(method, false, 6);
                kotlin.jvm.internal.i.f(method, "method");
            }

            @Override // kotlin.reflect.jvm.internal.calls.f
            @Nullable
            public final Object call(@NotNull Object[] args) {
                kotlin.jvm.internal.i.f(args, "args");
                kotlin.reflect.jvm.internal.calls.f.a.a(this, args);
                return f(null, args);
            }
        }

        public /* synthetic */ AbstractC0091g(Method method, boolean z, int i) {
            this(method, (i & 2) != 0 ? !Modifier.isStatic(method.getModifiers()) : z, method.getGenericParameterTypes());
        }

        @Nullable
        public final Object f(@Nullable Object obj, @NotNull Object[] args) {
            kotlin.jvm.internal.i.f(args, "args");
            return this.e ? kotlin.l.a : ((Method) this.a).invoke(obj, Arrays.copyOf(args, args.length));
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public AbstractC0091g(Method method, boolean z, Type[] typeArr) {
            Type genericReturnType = method.getGenericReturnType();
            kotlin.jvm.internal.i.e(genericReturnType, "getGenericReturnType(...)");
            super(method, genericReturnType, z ? method.getDeclaringClass() : null, typeArr);
            this.e = genericReturnType.equals(Void.TYPE);
        }
    }
}
