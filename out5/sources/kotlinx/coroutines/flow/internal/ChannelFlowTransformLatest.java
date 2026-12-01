package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/internal/ChannelFlowTransformLatest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
public final class ChannelFlowTransformLatest<T, R> extends g<T, R> {

    @NotNull
    public final kv1.q<kotlinx.coroutines.flow.d<? super R>, T, kotlin.coroutines.e<? super kotlin.l>, Object> e;

    /* JADX WARN: Multi-variable type inference failed */
    public ChannelFlowTransformLatest(@NotNull kv1.q<? super kotlinx.coroutines.flow.d<? super R>, ? super T, ? super kotlin.coroutines.e<? super kotlin.l>, ? extends Object> qVar, @NotNull kotlinx.coroutines.flow.c<? extends T> cVar, @NotNull kotlin.coroutines.h hVar, int i, @NotNull BufferOverflow bufferOverflow) {
        super(cVar, hVar, i, bufferOverflow);
        this.e = qVar;
    }

    @Override // kotlinx.coroutines.flow.internal.d
    @NotNull
    public final d<R> g(@NotNull kotlin.coroutines.h hVar, int i, @NotNull BufferOverflow bufferOverflow) {
        return new ChannelFlowTransformLatest(this.e, this.d, hVar, i, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.g
    @Nullable
    public final Object i(@NotNull kotlinx.coroutines.flow.d<? super R> dVar, @NotNull kotlin.coroutines.e<? super kotlin.l> eVar) {
        Object objC = f0.c(new ChannelFlowTransformLatest$flowCollect$3(this, dVar, null), eVar);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : kotlin.l.a;
    }
}
