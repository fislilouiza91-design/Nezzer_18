package kotlinx.coroutines.channels;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k<E> extends a<E> {
    public static final /* synthetic */ int e = 0;

    @Override // kotlinx.coroutines.n1
    public final void Z() {
        zw1.a.a(null, this);
    }

    @Override // kotlinx.coroutines.channels.d, kotlinx.coroutines.channels.q
    @NotNull
    public final Object d(E e2) {
        start();
        return super.d(e2);
    }

    @Override // kotlinx.coroutines.channels.d, kotlinx.coroutines.channels.q
    public final boolean o(@Nullable Throwable th) {
        boolean zO = super.o(th);
        start();
        return zO;
    }

    @Override // kotlinx.coroutines.channels.d, kotlinx.coroutines.channels.q
    @Nullable
    public final Object p(E e2, @NotNull kotlin.coroutines.e<? super kotlin.l> eVar) {
        start();
        Object objP = super.p(e2, eVar);
        return objP == CoroutineSingletons.COROUTINE_SUSPENDED ? objP : kotlin.l.a;
    }
}
