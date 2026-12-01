package kotlinx.coroutines.internal;

import kotlin.jvm.JvmInline;
import kotlinx.coroutines.internal.a0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@JvmInline
public final class b0<S extends a0<S>> {
    @NotNull
    public static final S a(Object obj) {
        if (obj != d.a) {
            return (S) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    public static final boolean b(Object obj) {
        return obj == d.a;
    }
}
