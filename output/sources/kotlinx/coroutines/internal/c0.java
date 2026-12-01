package kotlinx.coroutines.internal;

import aa0.z0;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @JvmField
    @NotNull
    public final String f60048a;

    public c0(@NotNull String str) {
        this.f60048a = str;
    }

    @NotNull
    public final String toString() {
        return z0.b(new StringBuilder("<"), this.f60048a, '>');
    }
}
