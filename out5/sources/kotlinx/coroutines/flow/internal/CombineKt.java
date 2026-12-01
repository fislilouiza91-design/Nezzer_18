package kotlinx.coroutines.flow.internal;

import kotlin.PublishedApi;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nCombine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Combine.kt\nkotlinx/coroutines/flow/internal/CombineKt\n+ 2 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,143:1\n107#2:144\n*S KotlinDebug\n*F\n+ 1 Combine.kt\nkotlinx/coroutines/flow/internal/CombineKt\n*L\n86#1:144\n*E\n"})
public final class CombineKt {
    @PublishedApi
    @Nullable
    public static final Object a(@NotNull kotlinx.coroutines.flow.c[] cVarArr, @NotNull kv1.a aVar, @NotNull kv1.q qVar, @NotNull kotlinx.coroutines.flow.d dVar, @NotNull kotlin.coroutines.e eVar) {
        CombineKt$combineInternal$2 combineKt$combineInternal$2 = new CombineKt$combineInternal$2(cVarArr, aVar, qVar, dVar, null);
        j jVar = new j(eVar, eVar.getContext());
        Object objA = zw1.b.a(jVar, jVar, combineKt$combineInternal$2);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : kotlin.l.a;
    }
}
