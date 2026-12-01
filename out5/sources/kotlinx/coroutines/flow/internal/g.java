package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.JvmField;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class g<S, T> extends d<T> {

    @JvmField
    @NotNull
    public final kotlinx.coroutines.flow.c<S> d;

    /* JADX WARN: Multi-variable type inference failed */
    public g(@NotNull kotlinx.coroutines.flow.c<? extends S> cVar, @NotNull kotlin.coroutines.h hVar, int i, @NotNull BufferOverflow bufferOverflow) {
        super(hVar, i, bufferOverflow);
        this.d = cVar;
    }

    @Override // kotlinx.coroutines.flow.internal.d, kotlinx.coroutines.flow.c
    @Nullable
    public final Object d(@NotNull kotlinx.coroutines.flow.d<? super T> dVar, @NotNull kotlin.coroutines.e<? super kotlin.l> eVar) {
        if (this.b == -3) {
            kotlin.coroutines.h context = eVar.getContext();
            kotlin.coroutines.h hVarB = CoroutineContextKt.b(context, this.a);
            if (kotlin.jvm.internal.i.a(hVarB, context)) {
                Object objI = i(dVar, eVar);
                return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : kotlin.l.a;
            }
            kotlin.coroutines.f.a aVar = kotlin.coroutines.f.a.a;
            if (kotlin.jvm.internal.i.a(hVarB.get(aVar), context.get(aVar))) {
                kotlin.coroutines.h context2 = eVar.getContext();
                if (!(dVar instanceof p ? true : dVar instanceof m)) {
                    dVar = new UndispatchedContextCollector(dVar, context2);
                }
                Object objA = e.a(hVarB, dVar, ThreadContextKt.b(hVarB), new ChannelFlowOperator$collectWithContextUndispatched$2(this, null), eVar);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objA != coroutineSingletons) {
                    objA = kotlin.l.a;
                }
                return objA == coroutineSingletons ? objA : kotlin.l.a;
            }
        }
        Object objD = super.d(dVar, eVar);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : kotlin.l.a;
    }

    @Override // kotlinx.coroutines.flow.internal.d
    @Nullable
    public final Object e(@NotNull kotlinx.coroutines.channels.n<? super T> nVar, @NotNull kotlin.coroutines.e<? super kotlin.l> eVar) {
        Object objI = i(new p(nVar), eVar);
        return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : kotlin.l.a;
    }

    @Nullable
    public abstract Object i(@NotNull kotlinx.coroutines.flow.d<? super T> dVar, @NotNull kotlin.coroutines.e<? super kotlin.l> eVar);

    @Override // kotlinx.coroutines.flow.internal.d
    @NotNull
    public final String toString() {
        return this.d + " -> " + super.toString();
    }
}
