package i2;

import androidx.p002lifecycle.v0;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d<T extends v0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Class<T> f13864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final l<a, T> f13865b;

    /* JADX WARN: Multi-variable type inference failed */
    public d(@NotNull Class<T> cls, @NotNull l<? super a, ? extends T> lVar) {
        i.f(lVar, "initializer");
        this.f13864a = cls;
        this.f13865b = lVar;
    }
}
