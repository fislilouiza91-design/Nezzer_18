package kotlinx.coroutines.flow.internal;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class SafeCollectorKt {

    @NotNull
    public static final kv1.q<kotlinx.coroutines.flow.d<Object>, Object, kotlin.coroutines.e<? super kotlin.l>, Object> a;

    static {
        SafeCollectorKt$emitFun$1 safeCollectorKt$emitFun$1 = SafeCollectorKt$emitFun$1.INSTANCE;
        kotlin.jvm.internal.i.d(safeCollectorKt$emitFun$1, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>");
        kotlin.jvm.internal.p.e(3, safeCollectorKt$emitFun$1);
        a = safeCollectorKt$emitFun$1;
    }
}
