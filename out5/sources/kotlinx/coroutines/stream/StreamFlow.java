package kotlinx.coroutines.stream;

import androidx.credentials.d1;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.g;
import kotlin.jvm.Volatile;
import kotlin.l;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class StreamFlow<T> implements c<T> {

    @NotNull
    public static final AtomicIntegerFieldUpdater a = AtomicIntegerFieldUpdater.newUpdater(StreamFlow.class, "consumed");

    @Volatile
    private volatile int consumed;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.flow.c
    @Nullable
    public final Object d(@NotNull d<? super T> dVar, @NotNull e<? super l> eVar) throws Throwable {
        StreamFlow$collect$1 streamFlow$collect$1;
        StreamFlow<T> streamFlow;
        if (eVar instanceof StreamFlow$collect$1) {
            streamFlow$collect$1 = (StreamFlow$collect$1) eVar;
            int i = streamFlow$collect$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                streamFlow$collect$1.label = i - Integer.MIN_VALUE;
            } else {
                streamFlow$collect$1 = new StreamFlow$collect$1(this, eVar);
            }
        } else {
            streamFlow$collect$1 = new StreamFlow$collect$1(this, eVar);
        }
        Object obj = streamFlow$collect$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = streamFlow$collect$1.label;
        if (i2 == 0) {
            g.b(obj);
            if (!a.compareAndSet(this, 0, 1)) {
                throw new IllegalStateException("Stream.consumeAsFlow can be collected only once");
            }
            try {
                d1.d();
                throw null;
            } catch (Throwable unused) {
                streamFlow = this;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Iterator it = (Iterator) streamFlow$collect$1.L$2;
            d dVar2 = (d) streamFlow$collect$1.L$1;
            streamFlow = (StreamFlow) streamFlow$collect$1.L$0;
            try {
                g.b(obj);
                while (it.hasNext()) {
                    Object next = it.next();
                    streamFlow$collect$1.L$0 = streamFlow;
                    streamFlow$collect$1.L$1 = dVar2;
                    streamFlow$collect$1.L$2 = it;
                    streamFlow$collect$1.label = 1;
                    if (dVar2.emit(next, streamFlow$collect$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                streamFlow.getClass();
                d1.d();
                throw null;
            } catch (Throwable unused2) {
            }
        }
        streamFlow.getClass();
        d1.d();
        throw null;
    }
}
