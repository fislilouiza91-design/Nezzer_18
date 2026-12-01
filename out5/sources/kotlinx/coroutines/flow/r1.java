package kotlinx.coroutines.flow;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nSharedFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedFlow.kt\nkotlinx/coroutines/flow/SharedFlowKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,731:1\n1#2:732\n*E\n"})
public final class r1 {

    @JvmField
    @NotNull
    public static final kotlinx.coroutines.internal.c0 a = new kotlinx.coroutines.internal.c0("NO_VALUE");

    public static q1 a(int i, int i2) {
        int i3 = (i2 & 1) != 0 ? 0 : 1;
        if ((i2 & 2) != 0) {
            i = 0;
        }
        BufferOverflow bufferOverflow = BufferOverflow.SUSPEND;
        if (i3 < 0) {
            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i3, "replay cannot be negative, but was ").toString());
        }
        if (i < 0) {
            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i, "extraBufferCapacity cannot be negative, but was ").toString());
        }
        int i4 = i + i3;
        if (i4 < 0) {
            i4 = Integer.MAX_VALUE;
        }
        return new q1(i3, i4, bufferOverflow);
    }

    public static final void b(Object[] objArr, long j, Object obj) {
        objArr[(objArr.length - 1) & ((int) j)] = obj;
    }

    @NotNull
    public static final <T> c<T> c(@NotNull p1<? extends T> p1Var, @NotNull kotlin.coroutines.h hVar, int i, @NotNull BufferOverflow bufferOverflow) {
        return ((i == 0 || i == -3) && bufferOverflow == BufferOverflow.SUSPEND) ? p1Var : new kotlinx.coroutines.flow.internal.h(p1Var, hVar, i, bufferOverflow);
    }
}
