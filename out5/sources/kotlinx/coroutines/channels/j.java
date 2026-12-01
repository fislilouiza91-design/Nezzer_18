package kotlinx.coroutines.channels;

import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.h2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nConflatedBufferedChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConflatedBufferedChannel.kt\nkotlinx/coroutines/channels/ConflatedBufferedChannel\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n+ 3 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel\n+ 4 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannelKt\n+ 5 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$sendImpl$1\n*L\n1#1,119:1\n548#2,5:120\n514#2,6:125\n514#2,6:212\n548#2,5:218\n244#3:131\n269#3,10:132\n280#3,68:143\n3038#4:142\n269#5:211\n*S KotlinDebug\n*F\n+ 1 ConflatedBufferedChannel.kt\nkotlinx/coroutines/channels/ConflatedBufferedChannel\n*L\n41#1:120,5\n53#1:125,6\n106#1:212,6\n109#1:218,5\n80#1:131\n80#1:132,10\n80#1:143,68\n80#1:142\n80#1:211\n*E\n"})
public class j<E> extends BufferedChannel<E> {

    @NotNull
    public final BufferOverflow l;

    public j(int i, @NotNull BufferOverflow bufferOverflow) {
        super(i);
        this.l = bufferOverflow;
        if (bufferOverflow != BufferOverflow.SUSPEND) {
            if (i < 1) {
                throw new IllegalArgumentException(androidx.core.os.l.c(i, "Buffered channel capacity must be at least 1, but ", " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + kotlin.jvm.internal.l.a.getOrCreateKotlinClass(BufferedChannel.class).getSimpleName() + " instead").toString());
        }
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    public final boolean D() {
        return this.l == BufferOverflow.DROP_OLDEST;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.channels.BufferedChannel
    public final void J(@NotNull kotlinx.coroutines.selects.i<?> iVar, @Nullable Object obj) {
        Object objR = R(obj, false);
        if (!(objR instanceof g.b)) {
            iVar.b(kotlin.l.a);
        } else {
            if (!(objR instanceof g.a)) {
                throw new IllegalStateException("unreachable");
            }
            g.a(objR);
            iVar.b(b.l);
        }
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    @Nullable
    public final Object L(E e, @NotNull kotlin.coroutines.e<? super Boolean> eVar) {
        Object objR = R(e, true);
        if (objR instanceof g.b) {
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }

    public final Object R(E e, boolean z) {
        h hVar;
        if (this.l == BufferOverflow.DROP_LATEST) {
            Object objD = super.d(e);
            return (!(objD instanceof g.b) || (objD instanceof g.a)) ? objD : kotlin.l.a;
        }
        Object obj = b.d;
        h hVar2 = (h) BufferedChannel.g.get(this);
        while (true) {
            long andIncrement = BufferedChannel.c.getAndIncrement(this);
            long j = andIncrement & 1152921504606846975L;
            boolean zA = A(andIncrement, false);
            long j2 = b.b;
            long j3 = j / j2;
            int i = (int) (j % j2);
            if (hVar2.c != j3) {
                h hVarC = BufferedChannel.c(this, j3, hVar2);
                if (hVarC != null) {
                    hVar = hVarC;
                } else if (zA) {
                    return new g.a(x());
                }
            } else {
                hVar = hVar2;
            }
            int i2 = BufferedChannel.i(this, hVar, i, e, j, obj, zA);
            hVar2 = hVar;
            if (i2 == 0) {
                hVar2.a();
                return kotlin.l.a;
            }
            if (i2 == 1) {
                return kotlin.l.a;
            }
            if (i2 == 2) {
                if (zA) {
                    hVar2.h();
                    return new g.a(x());
                }
                h2 h2Var = obj instanceof h2 ? (h2) obj : null;
                if (h2Var != null) {
                    BufferedChannel.g(this, h2Var, hVar2, i);
                }
                s((hVar2.c * j2) + ((long) i));
                return kotlin.l.a;
            }
            if (i2 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (i2 == 4) {
                if (j < BufferedChannel.d.get(this)) {
                    hVar2.a();
                }
                return new g.a(x());
            }
            if (i2 == 5) {
                hVar2.a();
            }
            e = e;
        }
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.q
    @NotNull
    public final Object d(E e) {
        return R(e, false);
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.q
    @Nullable
    public final Object p(E e, @NotNull kotlin.coroutines.e<? super kotlin.l> eVar) throws Throwable {
        Object objR = R(e, true);
        if (!(objR instanceof g.a)) {
            return kotlin.l.a;
        }
        g.a(objR);
        throw x();
    }
}
