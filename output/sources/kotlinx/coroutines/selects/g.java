package kotlinx.coroutines.selects;

import kotlinx.coroutines.InternalCoroutinesApi;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@InternalCoroutinesApi
public interface g {
    @NotNull
    q<Object, i<?>, Object, kotlin.l> a();

    @Nullable
    q<i<?>, Object, Object, kv1.l<Throwable, kotlin.l>> b();

    @NotNull
    q<Object, Object, Object, Object> c();

    @NotNull
    Object d();
}
