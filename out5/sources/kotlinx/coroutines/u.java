package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class u {
    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        ((u) obj).getClass();
        return kotlin.jvm.internal.i.a(null, null);
    }

    public final int hashCode() {
        Object obj = null;
        obj.getClass();
        throw null;
    }

    @NotNull
    public final String toString() {
        return androidx.core.util.c.a(new StringBuilder("CompletedWithCancellation(result="), ", onCancellation=null)", (Object) null);
    }
}
