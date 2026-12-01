package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface i1 extends kotlin.coroutines.h.a {

    public static final class a {
    }

    public static final class b implements kotlin.coroutines.h.b<i1> {
        public static final /* synthetic */ b a = new b();
    }

    void f(@Nullable CancellationException cancellationException);

    boolean f0();

    @Nullable
    i1 getParent();

    boolean isActive();

    @InternalCoroutinesApi
    @NotNull
    s0 k(boolean z, boolean z2, @NotNull kv1.l<? super Throwable, kotlin.l> lVar);

    @Nullable
    Object n(@NotNull ContinuationImpl continuationImpl);

    @InternalCoroutinesApi
    @NotNull
    CancellationException r();

    @InternalCoroutinesApi
    @NotNull
    o s(@NotNull n1 n1Var);

    boolean start();

    @NotNull
    s0 y(@NotNull kv1.l<? super Throwable, kotlin.l> lVar);
}
