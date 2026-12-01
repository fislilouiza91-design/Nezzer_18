package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public /* synthetic */ class BufferedChannel$onReceiveCatching$1 extends FunctionReferenceImpl implements kv1.q<BufferedChannel<?>, kotlinx.coroutines.selects.i<?>, Object, kotlin.l> {
    public static final BufferedChannel$onReceiveCatching$1 INSTANCE = new BufferedChannel$onReceiveCatching$1();

    public BufferedChannel$onReceiveCatching$1() {
        super(3, BufferedChannel.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    @Override // kv1.q
    public /* bridge */ /* synthetic */ kotlin.l invoke(BufferedChannel<?> bufferedChannel, kotlinx.coroutines.selects.i<?> iVar, Object obj) {
        invoke2(bufferedChannel, iVar, obj);
        return kotlin.l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull BufferedChannel<?> bufferedChannel, @NotNull kotlinx.coroutines.selects.i<?> iVar, @Nullable Object obj) {
        BufferedChannel.h(bufferedChannel, iVar);
    }
}
