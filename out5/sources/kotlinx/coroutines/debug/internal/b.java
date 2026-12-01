package kotlinx.coroutines.debug.internal;

import java.lang.ref.WeakReference;
import kotlin.PublishedApi;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@PublishedApi
@SourceDebugExtension({"SMAP\nDebugCoroutineInfoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugCoroutineInfoImpl.kt\nkotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n1#2:181\n*E\n"})
public final class b {

    @JvmField
    @Nullable
    public volatile WeakReference<gv1.b> _lastObservedFrame;

    @JvmField
    @NotNull
    public volatile String _state;

    @JvmField
    @Nullable
    public volatile Thread lastObservedThread;

    @NotNull
    public final String toString() {
        throw null;
    }
}
