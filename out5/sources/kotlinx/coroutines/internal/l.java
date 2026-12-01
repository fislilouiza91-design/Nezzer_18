package kotlinx.coroutines.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nExceptionsConstructor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExceptionsConstructor.kt\nkotlinx/coroutines/internal/ExceptionsConstructorKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,116:1\n1#2:117\n11335#3:118\n11670#3,3:119\n12904#3,3:136\n1963#4,14:122\n*S KotlinDebug\n*F\n+ 1 ExceptionsConstructor.kt\nkotlinx/coroutines/internal/ExceptionsConstructorKt\n*L\n45#1:118\n45#1:119,3\n82#1:136,3\n63#1:122,14\n*E\n"})
public final class l {
    public static final int a = b(-1, Throwable.class);

    @NotNull
    public static final i0 b;

    static {
        i0 i0Var;
        try {
            int i = m.a;
            i0Var = i0.a;
        } catch (Throwable unused) {
            i0Var = i0.a;
        }
        b = i0Var;
    }

    public static final kv1.l a(Class cls) {
        Object next;
        kv1.l lVar;
        Pair pair;
        ExceptionsConstructorKt$createConstructor$nullResult$1 exceptionsConstructorKt$createConstructor$nullResult$1 = new kv1.l() { // from class: kotlinx.coroutines.internal.ExceptionsConstructorKt$createConstructor$nullResult$1
            @Override // kv1.l
            @Nullable
            public final Void invoke(@NotNull Throwable th) {
                return null;
            }
        };
        if (a == b(0, cls)) {
            Constructor<?>[] constructors = cls.getConstructors();
            ArrayList arrayList = new ArrayList(constructors.length);
            int length = constructors.length;
            int i = 0;
            while (true) {
                next = null;
                if (i >= length) {
                    break;
                }
                final Constructor<?> constructor = constructors[i];
                Class<?>[] parameterTypes = constructor.getParameterTypes();
                int length2 = parameterTypes.length;
                if (length2 == 0) {
                    final kv1.l<Throwable, Throwable> lVar2 = new kv1.l<Throwable, Throwable>() { // from class: kotlinx.coroutines.internal.ExceptionsConstructorKt$createConstructor$1$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kv1.l
                        @NotNull
                        public final Throwable invoke(@NotNull Throwable th) throws IllegalAccessException, InstantiationException, InvocationTargetException {
                            Object objNewInstance = constructor.newInstance(new Object[0]);
                            kotlin.jvm.internal.i.d(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
                            Throwable th2 = (Throwable) objNewInstance;
                            th2.initCause(th);
                            return th2;
                        }
                    };
                    pair = new Pair(new kv1.l<Throwable, Throwable>() { // from class: kotlinx.coroutines.internal.ExceptionsConstructorKt$safeCtor$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kv1.l
                        @Nullable
                        public final Throwable invoke(@NotNull Throwable th) {
                            Object objM42constructorimpl;
                            try {
                                Throwable thInvoke = lVar2.invoke(th);
                                if (!kotlin.jvm.internal.i.a(th.getMessage(), thInvoke.getMessage()) && !kotlin.jvm.internal.i.a(thInvoke.getMessage(), th.toString())) {
                                    thInvoke = null;
                                }
                                objM42constructorimpl = Result.m42constructorimpl(thInvoke);
                            } catch (Throwable th2) {
                                objM42constructorimpl = Result.m42constructorimpl(kotlin.g.a(th2));
                            }
                            return (Throwable) (Result.m48isFailureimpl(objM42constructorimpl) ? null : objM42constructorimpl);
                        }
                    }, 0);
                } else if (length2 == 1) {
                    Class<?> cls2 = parameterTypes[0];
                    if (kotlin.jvm.internal.i.a(cls2, String.class)) {
                        final kv1.l<Throwable, Throwable> lVar3 = new kv1.l<Throwable, Throwable>() { // from class: kotlinx.coroutines.internal.ExceptionsConstructorKt$createConstructor$1$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kv1.l
                            @NotNull
                            public final Throwable invoke(@NotNull Throwable th) throws IllegalAccessException, InstantiationException, InvocationTargetException {
                                Object objNewInstance = constructor.newInstance(th.getMessage());
                                kotlin.jvm.internal.i.d(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
                                Throwable th2 = (Throwable) objNewInstance;
                                th2.initCause(th);
                                return th2;
                            }
                        };
                        pair = new Pair(new kv1.l<Throwable, Throwable>() { // from class: kotlinx.coroutines.internal.ExceptionsConstructorKt$safeCtor$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kv1.l
                            @Nullable
                            public final Throwable invoke(@NotNull Throwable th) {
                                Object objM42constructorimpl;
                                try {
                                    Throwable thInvoke = lVar3.invoke(th);
                                    if (!kotlin.jvm.internal.i.a(th.getMessage(), thInvoke.getMessage()) && !kotlin.jvm.internal.i.a(thInvoke.getMessage(), th.toString())) {
                                        thInvoke = null;
                                    }
                                    objM42constructorimpl = Result.m42constructorimpl(thInvoke);
                                } catch (Throwable th2) {
                                    objM42constructorimpl = Result.m42constructorimpl(kotlin.g.a(th2));
                                }
                                return (Throwable) (Result.m48isFailureimpl(objM42constructorimpl) ? null : objM42constructorimpl);
                            }
                        }, 2);
                    } else if (kotlin.jvm.internal.i.a(cls2, Throwable.class)) {
                        final kv1.l<Throwable, Throwable> lVar4 = new kv1.l<Throwable, Throwable>() { // from class: kotlinx.coroutines.internal.ExceptionsConstructorKt$createConstructor$1$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kv1.l
                            @NotNull
                            public final Throwable invoke(@NotNull Throwable th) throws IllegalAccessException, InstantiationException, InvocationTargetException {
                                Object objNewInstance = constructor.newInstance(th);
                                kotlin.jvm.internal.i.d(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
                                return (Throwable) objNewInstance;
                            }
                        };
                        pair = new Pair(new kv1.l<Throwable, Throwable>() { // from class: kotlinx.coroutines.internal.ExceptionsConstructorKt$safeCtor$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kv1.l
                            @Nullable
                            public final Throwable invoke(@NotNull Throwable th) {
                                Object objM42constructorimpl;
                                try {
                                    Throwable thInvoke = lVar4.invoke(th);
                                    if (!kotlin.jvm.internal.i.a(th.getMessage(), thInvoke.getMessage()) && !kotlin.jvm.internal.i.a(thInvoke.getMessage(), th.toString())) {
                                        thInvoke = null;
                                    }
                                    objM42constructorimpl = Result.m42constructorimpl(thInvoke);
                                } catch (Throwable th2) {
                                    objM42constructorimpl = Result.m42constructorimpl(kotlin.g.a(th2));
                                }
                                return (Throwable) (Result.m48isFailureimpl(objM42constructorimpl) ? null : objM42constructorimpl);
                            }
                        }, 1);
                    } else {
                        pair = new Pair(null, -1);
                    }
                } else if (length2 != 2) {
                    pair = new Pair(null, -1);
                } else if (kotlin.jvm.internal.i.a(parameterTypes[0], String.class) && kotlin.jvm.internal.i.a(parameterTypes[1], Throwable.class)) {
                    final kv1.l<Throwable, Throwable> lVar5 = new kv1.l<Throwable, Throwable>() { // from class: kotlinx.coroutines.internal.ExceptionsConstructorKt$createConstructor$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kv1.l
                        @NotNull
                        public final Throwable invoke(@NotNull Throwable th) throws IllegalAccessException, InstantiationException, InvocationTargetException {
                            Object objNewInstance = constructor.newInstance(th.getMessage(), th);
                            kotlin.jvm.internal.i.d(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
                            return (Throwable) objNewInstance;
                        }
                    };
                    pair = new Pair(new kv1.l<Throwable, Throwable>() { // from class: kotlinx.coroutines.internal.ExceptionsConstructorKt$safeCtor$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kv1.l
                        @Nullable
                        public final Throwable invoke(@NotNull Throwable th) {
                            Object objM42constructorimpl;
                            try {
                                Throwable thInvoke = lVar5.invoke(th);
                                if (!kotlin.jvm.internal.i.a(th.getMessage(), thInvoke.getMessage()) && !kotlin.jvm.internal.i.a(thInvoke.getMessage(), th.toString())) {
                                    thInvoke = null;
                                }
                                objM42constructorimpl = Result.m42constructorimpl(thInvoke);
                            } catch (Throwable th2) {
                                objM42constructorimpl = Result.m42constructorimpl(kotlin.g.a(th2));
                            }
                            return (Throwable) (Result.m48isFailureimpl(objM42constructorimpl) ? null : objM42constructorimpl);
                        }
                    }, 3);
                } else {
                    pair = new Pair(null, -1);
                }
                arrayList.add(pair);
                i++;
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iIntValue = ((Number) ((Pair) next).getSecond()).intValue();
                    do {
                        Object next2 = it.next();
                        int iIntValue2 = ((Number) ((Pair) next2).getSecond()).intValue();
                        if (iIntValue < iIntValue2) {
                            next = next2;
                            iIntValue = iIntValue2;
                        }
                    } while (it.hasNext());
                }
            }
            Pair pair2 = (Pair) next;
            if (pair2 != null && (lVar = (kv1.l) pair2.getFirst()) != null) {
                return lVar;
            }
        }
        return exceptionsConstructorKt$createConstructor$nullResult$1;
    }

    public static final int b(int i, Class cls) {
        Object objM42constructorimpl;
        jv1.a.e(cls);
        int i2 = 0;
        do {
            try {
                int i3 = 0;
                for (Field field : cls.getDeclaredFields()) {
                    if (!Modifier.isStatic(field.getModifiers())) {
                        i3++;
                    }
                }
                i2 += i3;
                cls = cls.getSuperclass();
            } catch (Throwable th) {
                objM42constructorimpl = Result.m42constructorimpl(kotlin.g.a(th));
            }
        } while (cls != null);
        objM42constructorimpl = Result.m42constructorimpl(Integer.valueOf(i2));
        Integer numValueOf = Integer.valueOf(i);
        if (Result.m48isFailureimpl(objM42constructorimpl)) {
            objM42constructorimpl = numValueOf;
        }
        return ((Number) objM42constructorimpl).intValue();
    }
}
