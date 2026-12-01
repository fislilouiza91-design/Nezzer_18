package kotlinx.coroutines.flow;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n*L\n1#1,113:1\n136#2,2:114\n*E\n"})
public final class p implements c<Object> {
    public final /* synthetic */ SharingCommand a;

    public p(SharingCommand sharingCommand) {
        this.a = sharingCommand;
    }

    @Override // kotlinx.coroutines.flow.c
    @Nullable
    public final Object d(@NotNull d<? super Object> dVar, @NotNull kotlin.coroutines.e<? super kotlin.l> eVar) {
        Object objEmit = dVar.emit(this.a, eVar);
        return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : kotlin.l.a;
    }
}
