package kotlinx.coroutines.flow.internal;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class q<T> implements kotlin.coroutines.e<T>, gv1.b {

    @NotNull
    public final kotlin.coroutines.e<T> a;

    @NotNull
    public final kotlin.coroutines.h b;

    /* JADX WARN: Multi-variable type inference failed */
    public q(@NotNull kotlin.coroutines.e<? super T> eVar, @NotNull kotlin.coroutines.h hVar) {
        this.a = eVar;
        this.b = hVar;
    }

    @Override // gv1.b
    @Nullable
    public final gv1.b getCallerFrame() {
        kotlin.coroutines.e<T> eVar = this.a;
        if (eVar instanceof gv1.b) {
            return (gv1.b) eVar;
        }
        return null;
    }

    @Override // kotlin.coroutines.e
    @NotNull
    public final kotlin.coroutines.h getContext() {
        return this.b;
    }

    @Override // gv1.b
    @Nullable
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.e
    public final void resumeWith(@NotNull Object obj) {
        this.a.resumeWith(obj);
    }
}
