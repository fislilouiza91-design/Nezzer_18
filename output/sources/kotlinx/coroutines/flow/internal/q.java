package kotlinx.coroutines.flow.internal;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class q<T> implements kotlin.coroutines.e<T>, gv1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final kotlin.coroutines.e<T> f59992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final kotlin.coroutines.h f59993b;

    /* JADX WARN: Multi-variable type inference failed */
    public q(@NotNull kotlin.coroutines.e<? super T> eVar, @NotNull kotlin.coroutines.h hVar) {
        this.f59992a = eVar;
        this.f59993b = hVar;
    }

    @Override // gv1.b
    @Nullable
    public final gv1.b getCallerFrame() {
        kotlin.coroutines.e<T> eVar = this.f59992a;
        if (eVar instanceof gv1.b) {
            return (gv1.b) eVar;
        }
        return null;
    }

    @Override // kotlin.coroutines.e
    @NotNull
    public final kotlin.coroutines.h getContext() {
        return this.f59993b;
    }

    @Override // gv1.b
    @Nullable
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.e
    public final void resumeWith(@NotNull Object obj) {
        this.f59992a.resumeWith(obj);
    }
}
