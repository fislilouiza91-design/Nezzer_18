package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.InternalCoroutinesApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@InternalCoroutinesApi
public final class p<T> implements kotlinx.coroutines.flow.d<T> {

    @NotNull
    public final kotlinx.coroutines.channels.n a;

    public p(@NotNull kotlinx.coroutines.channels.n nVar) {
        this.a = nVar;
    }

    @Override // kotlinx.coroutines.flow.d
    @Nullable
    public final Object emit(T t, @NotNull kotlin.coroutines.e<? super kotlin.l> eVar) {
        Object objP = this.a.p(t, eVar);
        return objP == CoroutineSingletons.COROUTINE_SUSPENDED ? objP : kotlin.l.a;
    }
}
