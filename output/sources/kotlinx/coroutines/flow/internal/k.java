package kotlinx.coroutines.flow.internal;

import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@InternalCoroutinesApi
public interface k<T> extends kotlinx.coroutines.flow.c<T> {
    @NotNull
    kotlinx.coroutines.flow.c<T> c(@NotNull kotlin.coroutines.h hVar, int i12, @NotNull BufferOverflow bufferOverflow);
}
