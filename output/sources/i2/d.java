package i2;

import androidx.p004lifecycle.v0;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d<T extends v0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Class<T> f55560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final l<a, T> f55561b;

    /* JADX WARN: Multi-variable type inference failed */
    public d(@NotNull Class<T> cls, @NotNull l<? super a, ? extends T> initializer) {
        i.f(initializer, "initializer");
        this.f55560a = cls;
        this.f55561b = initializer;
    }
}
