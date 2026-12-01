package kotlinx.coroutines.channels;

import kotlin.jvm.JvmField;
import kotlinx.coroutines.internal.c0;
import kotlinx.coroutines.internal.d0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {

    @NotNull
    public static final h<Object> a = new h<>(-1, null, null, 0);

    @JvmField
    public static final int b = d0.b(32, 12, "kotlinx.coroutines.bufferedChannel.segmentSize");
    public static final int c = d0.b(10000, 12, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations");

    @JvmField
    @NotNull
    public static final c0 d = new c0("BUFFERED");

    @NotNull
    public static final c0 e = new c0("SHOULD_BUFFER");

    @NotNull
    public static final c0 f = new c0("S_RESUMING_BY_RCV");

    @NotNull
    public static final c0 g = new c0("RESUMING_BY_EB");

    @NotNull
    public static final c0 h = new c0("POISONED");

    @NotNull
    public static final c0 i = new c0("DONE_RCV");

    @NotNull
    public static final c0 j = new c0("INTERRUPTED_SEND");

    @NotNull
    public static final c0 k = new c0("INTERRUPTED_RCV");

    @NotNull
    public static final c0 l = new c0("CHANNEL_CLOSED");

    @NotNull
    public static final c0 m = new c0("SUSPEND");

    @NotNull
    public static final c0 n = new c0("SUSPEND_NO_WAITER");

    @NotNull
    public static final c0 o = new c0("FAILED");

    @NotNull
    public static final c0 p = new c0("NO_RECEIVE_RESULT");

    @NotNull
    public static final c0 q = new c0("CLOSE_HANDLER_CLOSED");

    @NotNull
    public static final c0 r = new c0("CLOSE_HANDLER_INVOKED");

    @NotNull
    public static final c0 s = new c0("NO_CLOSE_CAUSE");

    public static final <T> boolean a(kotlinx.coroutines.i<? super T> iVar, T t, kv1.l<? super Throwable, kotlin.l> lVar) {
        c0 c0VarE = iVar.e(t, lVar);
        if (c0VarE == null) {
            return false;
        }
        iVar.q(c0VarE);
        return true;
    }
}
