package zk;

import kotlin.jvm.internal.i;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    @Nullable
    public static final Object a(@NotNull p pVar, @Nullable Object obj, @Nullable Object obj2) {
        i.g(pVar, "block");
        if (obj == null || obj2 == null) {
            return null;
        }
        return pVar.invoke(obj, obj2);
    }
}
