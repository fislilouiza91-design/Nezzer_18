package kotlin.reflect.jvm.internal;

import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KParameter;
import kotlin.reflect.KVisibility;
import kotlin.reflect.full.IllegalCallableAccessException;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nKCallableImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KCallableImpl.kt\nkotlin/reflect/jvm/internal/KCallableImpl\n+ 2 util.kt\nkotlin/reflect/jvm/internal/UtilKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,276:1\n227#2,5:277\n227#2,5:282\n227#2,5:287\n227#2,5:292\n227#2,2:302\n229#2,3:308\n1#3:297\n1563#4:298\n1634#4,3:299\n1011#4,2:311\n1563#4:313\n1634#4,3:314\n1788#4,4:317\n1869#4,2:321\n1761#4,3:323\n37#5:304\n36#5,3:305\n*S KotlinDebug\n*F\n+ 1 KCallableImpl.kt\nkotlin/reflect/jvm/internal/KCallableImpl\n*L\n107#1:277,5\n158#1:282,5\n206#1:287,5\n214#1:292,5\n248#1:302,2\n248#1:308,3\n234#1:298\n234#1:299,3\n65#1:311,2\n85#1:313\n85#1:314,3\n124#1:317,4\n132#1:321,2\n220#1:323,3\n249#1:304\n249#1:305,3\n*E\n"})
public abstract class y<R> implements kotlin.reflect.c<R>, r2 {

    @NotNull
    public final t2.a<List<Annotation>> a = t2.a(null, new o(this));

    @NotNull
    public final t2.a<ArrayList<KParameter>> b = t2.a(null, new p(this));

    @NotNull
    public final t2.a<o2> c = t2.a(null, new q(this, 0));

    @NotNull
    public final t2.a<List<q2>> d = t2.a(null, new r(this));

    @NotNull
    public final t2.a<Object[]> e = t2.a(null, new s(this, 0));

    @NotNull
    public final Object f = kotlin.f.a(LazyThreadSafetyMode.PUBLICATION, new t(this, 0));

    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 KCallableImpl.kt\nkotlin/reflect/jvm/internal/KCallableImpl\n*L\n1#1,102:1\n65#2:103\n*E\n"})
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return fv1.a.a(((KParameter) t).getName(), ((KParameter) t2).getName());
        }
    }

    public static Object e(kotlin.reflect.p pVar) {
        Class clsB = jv1.a.b(kotlin.reflect.jvm.b.b(pVar));
        if (clsB.isArray()) {
            Object objNewInstance = Array.newInstance(clsB.getComponentType(), 0);
            kotlin.jvm.internal.i.e(objNewInstance, "run(...)");
            return objNewInstance;
        }
        throw new KotlinReflectionInternalError("Cannot instantiate the default empty array of type " + clsB.getSimpleName() + ", because it is not an array type");
    }

    @Override // kotlin.reflect.c
    public final R call(@NotNull Object... args) throws IllegalCallableAccessException {
        kotlin.jvm.internal.i.f(args, "args");
        try {
            return (R) f().call(args);
        } catch (IllegalAccessException e) {
            throw new IllegalCallableAccessException(e);
        }
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, kotlin.e] */
    @Override // kotlin.reflect.c
    public final R callBy(@NotNull Map<KParameter, ? extends Object> args) throws IllegalCallableAccessException {
        Object objE;
        kotlin.jvm.internal.i.f(args, "args");
        boolean z = false;
        if (k()) {
            List<KParameter> parameters = getParameters();
            ArrayList arrayList = new ArrayList(kotlin.collections.s.m(parameters));
            for (KParameter kParameter : parameters) {
                if (args.containsKey(kParameter)) {
                    objE = args.get(kParameter);
                    if (objE == null) {
                        throw new IllegalArgumentException("Annotation argument value cannot be null (" + kParameter + ')');
                    }
                } else if (kParameter.isOptional()) {
                    objE = null;
                } else {
                    if (!kParameter.isVararg()) {
                        throw new IllegalArgumentException("No argument provided for a required parameter: " + kParameter);
                    }
                    objE = e(kParameter.getType());
                }
                arrayList.add(objE);
            }
            kotlin.reflect.jvm.internal.calls.f<?> fVarH = h();
            if (fVarH != null) {
                try {
                    return (R) fVarH.call(arrayList.toArray(new Object[0]));
                } catch (IllegalAccessException e) {
                    throw new IllegalCallableAccessException(e);
                }
            }
            throw new KotlinReflectionInternalError("This callable does not support a default call: " + i());
        }
        List<KParameter> parameters2 = getParameters();
        if (parameters2.isEmpty()) {
            try {
                return (R) f().call(isSuspend() ? new kotlin.coroutines.e[]{null} : new kotlin.coroutines.e[0]);
            } catch (IllegalAccessException e2) {
                throw new IllegalCallableAccessException(e2);
            }
        }
        int size = (isSuspend() ? 1 : 0) + parameters2.size();
        Object[] objArr = (Object[]) this.e.invoke().clone();
        if (isSuspend()) {
            objArr[parameters2.size()] = null;
        }
        boolean zBooleanValue = ((Boolean) this.f.getValue()).booleanValue();
        int i = 0;
        for (KParameter kParameter2 : parameters2) {
            int iJ = zBooleanValue ? j(kParameter2) : 1;
            if (args.containsKey(kParameter2)) {
                objArr[kParameter2.getIndex()] = args.get(kParameter2);
            } else if (kParameter2.isOptional()) {
                if (zBooleanValue) {
                    int i2 = i + iJ;
                    for (int i3 = i; i3 < i2; i3++) {
                        int i4 = (i3 / 32) + size;
                        Object obj = objArr[i4];
                        kotlin.jvm.internal.i.d(obj, "null cannot be cast to non-null type kotlin.Int");
                        objArr[i4] = Integer.valueOf(((Integer) obj).intValue() | (1 << (i3 % 32)));
                    }
                } else {
                    int i5 = (i / 32) + size;
                    Object obj2 = objArr[i5];
                    kotlin.jvm.internal.i.d(obj2, "null cannot be cast to non-null type kotlin.Int");
                    objArr[i5] = Integer.valueOf(((Integer) obj2).intValue() | (1 << (i % 32)));
                }
                z = true;
            } else if (!kParameter2.isVararg()) {
                throw new IllegalArgumentException("No argument provided for a required parameter: " + kParameter2);
            }
            if (kParameter2.getKind() == KParameter.Kind.VALUE) {
                i += iJ;
            }
        }
        if (!z) {
            try {
                kotlin.reflect.jvm.internal.calls.f<?> fVarF = f();
                Object[] objArrCopyOf = Arrays.copyOf(objArr, size);
                kotlin.jvm.internal.i.e(objArrCopyOf, "copyOf(...)");
                return (R) fVarF.call(objArrCopyOf);
            } catch (IllegalAccessException e3) {
                throw new IllegalCallableAccessException(e3);
            }
        }
        kotlin.reflect.jvm.internal.calls.f<?> fVarH2 = h();
        if (fVarH2 != null) {
            try {
                return (R) fVarH2.call(objArr);
            } catch (IllegalAccessException e4) {
                throw new IllegalCallableAccessException(e4);
            }
        }
        throw new KotlinReflectionInternalError("This callable does not support a default call: " + i());
    }

    @NotNull
    public abstract kotlin.reflect.jvm.internal.calls.f<?> f();

    @NotNull
    public abstract KDeclarationContainerImpl g();

    @Override // kotlin.reflect.b
    @NotNull
    public final List<Annotation> getAnnotations() {
        List<Annotation> listInvoke = this.a.invoke();
        kotlin.jvm.internal.i.e(listInvoke, "invoke(...)");
        return listInvoke;
    }

    @Override // kotlin.reflect.c
    @NotNull
    public final List<KParameter> getParameters() {
        ArrayList<KParameter> arrayListInvoke = this.b.invoke();
        kotlin.jvm.internal.i.e(arrayListInvoke, "invoke(...)");
        return arrayListInvoke;
    }

    @Override // kotlin.reflect.c
    @NotNull
    public final kotlin.reflect.p getReturnType() {
        o2 o2VarInvoke = this.c.invoke();
        kotlin.jvm.internal.i.e(o2VarInvoke, "invoke(...)");
        return o2VarInvoke;
    }

    @Override // kotlin.reflect.c
    @NotNull
    public final List<kotlin.reflect.q> getTypeParameters() {
        List<q2> listInvoke = this.d.invoke();
        kotlin.jvm.internal.i.e(listInvoke, "invoke(...)");
        return listInvoke;
    }

    @Override // kotlin.reflect.c
    @Nullable
    public final KVisibility getVisibility() {
        kotlin.reflect.jvm.internal.impl.descriptors.q visibility = i().getVisibility();
        kotlin.jvm.internal.i.e(visibility, "getVisibility(...)");
        return z2.l(visibility);
    }

    @Nullable
    public abstract kotlin.reflect.jvm.internal.calls.f<?> h();

    @NotNull
    public abstract CallableMemberDescriptor i();

    @Override // kotlin.reflect.c
    public final boolean isAbstract() {
        return i().p() == Modality.ABSTRACT;
    }

    @Override // kotlin.reflect.c
    public final boolean isFinal() {
        return i().p() == Modality.FINAL;
    }

    @Override // kotlin.reflect.c
    public final boolean isOpen() {
        return i().p() == Modality.OPEN;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    public final int j(KParameter kParameter) {
        if (!((Boolean) this.f.getValue()).booleanValue()) {
            throw new IllegalArgumentException("Check if parametersNeedMFVCFlattening is true before");
        }
        if (!z2.h(kParameter.getType())) {
            return 1;
        }
        kotlin.reflect.p type = kParameter.getType();
        kotlin.jvm.internal.i.d(type, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
        ArrayList arrayListE = kotlin.reflect.jvm.internal.calls.l.e(kotlin.reflect.jvm.internal.impl.types.n1.a(((o2) type).a));
        kotlin.jvm.internal.i.c(arrayListE);
        return arrayListE.size();
    }

    public final boolean k() {
        return kotlin.jvm.internal.i.a(getName(), "<init>") && g().getJClass().isAnnotation();
    }

    public abstract boolean l();
}
