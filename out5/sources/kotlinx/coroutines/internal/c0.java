package kotlinx.coroutines.internal;

import aa0.z0;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c0 {

    @JvmField
    @NotNull
    public final String a;

    public c0(@NotNull String str) {
        this.a = str;
    }

    @NotNull
    public final String toString() {
        return z0.b(new StringBuilder("<"), this.a, '>');
    }
}
