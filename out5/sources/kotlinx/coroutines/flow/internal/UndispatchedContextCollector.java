package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class UndispatchedContextCollector<T> implements kotlinx.coroutines.flow.d<T> {

    @NotNull
    public final kotlin.coroutines.h a;

    @NotNull
    public final Object b;

    @NotNull
    public final kv1.p<T, kotlin.coroutines.e<? super kotlin.l>, Object> c;

    public UndispatchedContextCollector(@NotNull kotlinx.coroutines.flow.d<? super T> dVar, @NotNull kotlin.coroutines.h hVar) {
        this.a = hVar;
        this.b = ThreadContextKt.b(hVar);
        this.c = new UndispatchedContextCollector$emitRef$1(dVar, null);
    }

    @Override // kotlinx.coroutines.flow.d
    @Nullable
    public final Object emit(T t, @NotNull kotlin.coroutines.e<? super kotlin.l> eVar) {
        Object objA = e.a(this.a, t, this.b, this.c, eVar);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : kotlin.l.a;
    }
}
