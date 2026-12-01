package kotlinx.coroutines.flow;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.SafeCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nShare.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Share.kt\nkotlinx/coroutines/flow/SubscribedFlowCollector\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,426:1\n329#2:427\n*S KotlinDebug\n*F\n+ 1 Share.kt\nkotlinx/coroutines/flow/SubscribedFlowCollector\n*L\n417#1:427\n*E\n"})
public final class z1<T> implements d<T> {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r1v1, types: [int, kotlinx.coroutines.flow.internal.SafeCollector] */
    @Nullable
    public final kotlin.l c(@NotNull ContinuationImpl continuationImpl) throws Throwable {
        SubscribedFlowCollector$onSubscription$1 subscribedFlowCollector$onSubscription$1;
        if (continuationImpl instanceof SubscribedFlowCollector$onSubscription$1) {
            subscribedFlowCollector$onSubscription$1 = (SubscribedFlowCollector$onSubscription$1) continuationImpl;
            int i = subscribedFlowCollector$onSubscription$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                subscribedFlowCollector$onSubscription$1.label = i - Integer.MIN_VALUE;
            } else {
                subscribedFlowCollector$onSubscription$1 = new SubscribedFlowCollector$onSubscription$1(this, continuationImpl);
            }
        } else {
            subscribedFlowCollector$onSubscription$1 = new SubscribedFlowCollector$onSubscription$1(this, continuationImpl);
        }
        Object obj = subscribedFlowCollector$onSubscription$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r1 = subscribedFlowCollector$onSubscription$1.label;
        try {
            if (r1 == 0) {
                kotlin.g.b(obj);
                SafeCollector safeCollector = new SafeCollector(null, subscribedFlowCollector$onSubscription$1.getContext());
                subscribedFlowCollector$onSubscription$1.L$0 = this;
                subscribedFlowCollector$onSubscription$1.L$1 = safeCollector;
                subscribedFlowCollector$onSubscription$1.label = 1;
                throw null;
            }
            if (r1 != 1) {
                if (r1 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.g.b(obj);
                return kotlin.l.a;
            }
            SafeCollector safeCollector2 = (SafeCollector) subscribedFlowCollector$onSubscription$1.L$1;
            z1 z1Var = (z1) subscribedFlowCollector$onSubscription$1.L$0;
            kotlin.g.b(obj);
            safeCollector2.releaseIntercepted();
            z1Var.getClass();
            return kotlin.l.a;
        } catch (Throwable th) {
            r1.releaseIntercepted();
            throw th;
        }
    }

    @Override // kotlinx.coroutines.flow.d
    @Nullable
    public final Object emit(T t, @NotNull kotlin.coroutines.e<? super kotlin.l> eVar) {
        throw null;
    }
}
