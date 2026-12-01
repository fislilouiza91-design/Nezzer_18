package kotlinx.coroutines.internal;

import kotlin.jvm.JvmField;
import kotlinx.coroutines.b2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class ThreadContextKt {

    @JvmField
    @NotNull
    public static final c0 a = new c0("NO_THREAD_ELEMENTS");

    @NotNull
    public static final kv1.p<Object, kotlin.coroutines.h.a, Object> b = new kv1.p<Object, kotlin.coroutines.h.a, Object>() { // from class: kotlinx.coroutines.internal.ThreadContextKt$countAll$1
        @Override // kv1.p
        @Nullable
        public final Object invoke(@Nullable Object obj, @NotNull kotlin.coroutines.h.a aVar) {
            if (!(aVar instanceof b2)) {
                return obj;
            }
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int iIntValue = num != null ? num.intValue() : 1;
            return iIntValue == 0 ? aVar : Integer.valueOf(iIntValue + 1);
        }
    };

    @NotNull
    public static final kv1.p<b2<?>, kotlin.coroutines.h.a, b2<?>> c = new kv1.p<b2<?>, kotlin.coroutines.h.a, b2<?>>() { // from class: kotlinx.coroutines.internal.ThreadContextKt$findOne$1
        @Override // kv1.p
        @Nullable
        public final b2<?> invoke(@Nullable b2<?> b2Var, @NotNull kotlin.coroutines.h.a aVar) {
            if (b2Var != null) {
                return b2Var;
            }
            if (aVar instanceof b2) {
                return (b2) aVar;
            }
            return null;
        }
    };

    @NotNull
    public static final kv1.p<h0, kotlin.coroutines.h.a, h0> d = new kv1.p<h0, kotlin.coroutines.h.a, h0>() { // from class: kotlinx.coroutines.internal.ThreadContextKt$updateState$1
        @Override // kv1.p
        @NotNull
        public final h0 invoke(@NotNull h0 h0Var, @NotNull kotlin.coroutines.h.a aVar) {
            if (aVar instanceof b2) {
                b2<Object> b2Var = (b2) aVar;
                String strH0 = b2Var.h0(h0Var.a);
                int i = h0Var.d;
                h0Var.b[i] = strH0;
                h0Var.d = i + 1;
                h0Var.c[i] = b2Var;
            }
            return h0Var;
        }
    };

    public static final void a(@NotNull kotlin.coroutines.h hVar, @Nullable Object obj) {
        if (obj == a) {
            return;
        }
        if (!(obj instanceof h0)) {
            Object objFold = hVar.fold(null, c);
            kotlin.jvm.internal.i.d(objFold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            ((b2) objFold).E(obj);
            return;
        }
        h0 h0Var = (h0) obj;
        b2<Object>[] b2VarArr = h0Var.c;
        int length = b2VarArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i = length - 1;
            b2<Object> b2Var = b2VarArr[length];
            kotlin.jvm.internal.i.c(b2Var);
            b2Var.E(h0Var.b[length]);
            if (i < 0) {
                return;
            } else {
                length = i;
            }
        }
    }

    @NotNull
    public static final Object b(@NotNull kotlin.coroutines.h hVar) {
        Object objFold = hVar.fold(0, b);
        kotlin.jvm.internal.i.c(objFold);
        return objFold;
    }

    @Nullable
    public static final Object c(@NotNull kotlin.coroutines.h hVar, @Nullable Object obj) {
        if (obj == null) {
            obj = b(hVar);
        }
        if (obj == 0) {
            return a;
        }
        return obj instanceof Integer ? hVar.fold(new h0(((Number) obj).intValue(), hVar), d) : ((b2) obj).h0(hVar);
    }
}
