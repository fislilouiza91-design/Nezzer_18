package kotlinx.coroutines;

import kotlin.coroutines.EmptyCoroutineContext;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@DelicateCoroutinesApi
public final class b1 implements e0 {

    @NotNull
    public static final b1 a = new b1();

    @Override // kotlinx.coroutines.e0
    @NotNull
    public final kotlin.coroutines.h z() {
        return EmptyCoroutineContext.INSTANCE;
    }
}
