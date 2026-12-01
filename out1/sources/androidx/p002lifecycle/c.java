package androidx.p002lifecycle;

import java.io.Closeable;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.h;
import kotlin.jvm.internal.i;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements Closeable, e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final h f2890a;

    public c(@NotNull h hVar) {
        i.f(hVar, "context");
        this.f2890a = hVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        l1.b(this.f2890a, (CancellationException) null);
    }

    @NotNull
    public final h z() {
        return this.f2890a;
    }
}
