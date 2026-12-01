package kotlinx.coroutines;

import com.aliexpress.adc.cache.ResourceParallelLoader;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class q1<T> extends k0<T> {

    @NotNull
    public final kotlin.coroutines.e<kotlin.l> d;

    public q1(@NotNull kotlin.coroutines.h hVar, @NotNull ResourceParallelLoader.loadResources.2.loadJobs.1.1 r3) {
        super(hVar, false);
        this.d = IntrinsicsKt__IntrinsicsJvmKt.b(r3, this, this);
    }

    @Override // kotlinx.coroutines.n1
    public final void Z() {
        zw1.a.a(this.d, this);
    }
}
