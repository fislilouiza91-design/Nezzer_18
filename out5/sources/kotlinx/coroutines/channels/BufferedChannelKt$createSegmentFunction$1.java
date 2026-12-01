package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class BufferedChannelKt$createSegmentFunction$1 extends FunctionReferenceImpl implements kv1.p<Long, h<Object>, h<Object>> {
    public static final BufferedChannelKt$createSegmentFunction$1 INSTANCE = new BufferedChannelKt$createSegmentFunction$1();

    public BufferedChannelKt$createSegmentFunction$1() {
        super(2, b.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
    }

    @Override // kv1.p
    public /* bridge */ /* synthetic */ h<Object> invoke(Long l, h<Object> hVar) {
        return invoke(l.longValue(), hVar);
    }

    @NotNull
    public final h<Object> invoke(long j, @NotNull h<Object> hVar) {
        h<Object> hVar2 = b.a;
        BufferedChannel<Object> bufferedChannel = hVar.e;
        kotlin.jvm.internal.i.c(bufferedChannel);
        return new h<>(j, hVar, bufferedChannel, 0);
    }
}
