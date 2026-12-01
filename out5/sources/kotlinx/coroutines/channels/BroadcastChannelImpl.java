package kotlinx.coroutines.channels;

import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nBroadcastChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BroadcastChannel.kt\nkotlinx/coroutines/channels/BroadcastChannelImpl\n+ 2 Concurrent.kt\nkotlinx/coroutines/internal/ConcurrentKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,414:1\n15#2:415\n15#2:416\n15#2:420\n15#2:423\n15#2:429\n15#2:430\n15#2:436\n15#2:439\n15#2:440\n15#2:441\n766#3:417\n857#3,2:418\n1855#3,2:421\n1747#3,3:424\n1855#3,2:427\n1855#3,2:431\n766#3:433\n857#3,2:434\n1855#3,2:437\n*S KotlinDebug\n*F\n+ 1 BroadcastChannel.kt\nkotlinx/coroutines/channels/BroadcastChannelImpl\n*L\n166#1:415\n188#1:416\n213#1:420\n237#1:423\n279#1:429\n331#1:430\n343#1:436\n355#1:439\n382#1:440\n394#1:441\n189#1:417\n189#1:418,2\n226#1:421,2\n242#1:424,3\n251#1:427,2\n333#1:431,2\n338#1:433\n338#1:434,2\n346#1:437,2\n*E\n"})
public final class BroadcastChannelImpl<E> extends BufferedChannel<E> implements q {
    public static final /* synthetic */ int l = 0;

    @Override // kotlinx.coroutines.channels.BufferedChannel
    public final void C() {
        throw null;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    public final void J(@NotNull kotlinx.coroutines.selects.i<?> iVar, @Nullable Object obj) {
        throw null;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.q
    @NotNull
    public final Object d(E e) {
        throw null;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    public final void n(@Nullable CancellationException cancellationException) {
        throw null;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.q
    public final boolean o(@Nullable Throwable th) {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.q
    @Nullable
    public final Object p(E e, @NotNull kotlin.coroutines.e<? super kotlin.l> eVar) throws Throwable {
        BroadcastChannelImpl$send$1 broadcastChannelImpl$send$1;
        if (eVar instanceof BroadcastChannelImpl$send$1) {
            broadcastChannelImpl$send$1 = (BroadcastChannelImpl$send$1) eVar;
            int i = broadcastChannelImpl$send$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                broadcastChannelImpl$send$1.label = i - Integer.MIN_VALUE;
            } else {
                broadcastChannelImpl$send$1 = new BroadcastChannelImpl$send$1(this, eVar);
            }
        } else {
            broadcastChannelImpl$send$1 = new BroadcastChannelImpl$send$1(this, eVar);
        }
        Object objL = broadcastChannelImpl$send$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = broadcastChannelImpl$send$1.label;
        if (i2 == 0) {
            kotlin.g.b(objL);
            throw null;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Iterator it = (Iterator) broadcastChannelImpl$send$1.L$2;
        Object obj = broadcastChannelImpl$send$1.L$1;
        BroadcastChannelImpl broadcastChannelImpl = (BroadcastChannelImpl) broadcastChannelImpl$send$1.L$0;
        kotlin.g.b(objL);
        while (((Boolean) objL).booleanValue()) {
            if (!it.hasNext()) {
                return kotlin.l.a;
            }
            BufferedChannel bufferedChannel = (BufferedChannel) it.next();
            broadcastChannelImpl$send$1.L$0 = broadcastChannelImpl;
            broadcastChannelImpl$send$1.L$1 = obj;
            broadcastChannelImpl$send$1.L$2 = it;
            broadcastChannelImpl$send$1.label = 1;
            objL = bufferedChannel.L(obj, broadcastChannelImpl$send$1);
            if (objL == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        broadcastChannelImpl.getClass();
        throw null;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    @NotNull
    public final String toString() {
        throw null;
    }
}
