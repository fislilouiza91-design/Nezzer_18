package kotlinx.coroutines;

import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@InternalCoroutinesApi
public abstract class a<T> extends n1 implements kotlin.coroutines.e<T>, e0 {

    @NotNull
    public final kotlin.coroutines.h c;

    public a(@NotNull kotlin.coroutines.h hVar, boolean z) {
        super(z);
        S((i1) hVar.get(i1.b.a));
        this.c = hVar.plus(this);
    }

    @Override // kotlinx.coroutines.n1
    @NotNull
    public final String D() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // kotlinx.coroutines.n1
    public final void R(@NotNull CompletionHandlerException completionHandlerException) {
        b0.a(completionHandlerException, this.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.n1
    public final void Y(@Nullable Object obj) {
        if (!(obj instanceof t)) {
            g0(obj);
            return;
        }
        t tVar = (t) obj;
        e0(t.b.get(tVar) != 0, tVar.a);
    }

    public void g0(T t) {
    }

    @Override // kotlin.coroutines.e
    @NotNull
    public final kotlin.coroutines.h getContext() {
        return this.c;
    }

    @Override // kotlin.coroutines.e
    public final void resumeWith(@NotNull Object obj) {
        Throwable thM45exceptionOrNullimpl = Result.m45exceptionOrNullimpl(obj);
        if (thM45exceptionOrNullimpl != null) {
            obj = new t(false, thM45exceptionOrNullimpl);
        }
        Object objU = U(obj);
        if (objU == p1.b) {
            return;
        }
        v(objU);
    }

    @Override // kotlinx.coroutines.e0
    @NotNull
    public final kotlin.coroutines.h z() {
        return this.c;
    }

    public void e0(boolean z, @NotNull Throwable th) {
    }
}
