package androidx.p004lifecycle;

import java.io.Closeable;
import kotlin.coroutines.h;
import kotlin.jvm.internal.i;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements Closeable, e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final h f3418a;

    public c(@NotNull h context) {
        i.f(context, "context");
        this.f3418a = context;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        l1.b(this.f3418a, null);
    }

    @Override // kotlinx.coroutines.e0
    @NotNull
    public final h z() {
        return this.f3418a;
    }
}
