package gz1;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n extends e0 {

    @NotNull
    public e0 e;

    public n(@NotNull e0 delegate) {
        kotlin.jvm.internal.i.f(delegate, "delegate");
        this.e = delegate;
    }

    @Override // gz1.e0
    @NotNull
    public final e0 a() {
        return this.e.a();
    }

    @Override // gz1.e0
    @NotNull
    public final e0 b() {
        return this.e.b();
    }

    @Override // gz1.e0
    public final long c() {
        return this.e.c();
    }

    @Override // gz1.e0
    @NotNull
    public final e0 d(long j) {
        return this.e.d(j);
    }

    @Override // gz1.e0
    public final boolean e() {
        return this.e.e();
    }

    @Override // gz1.e0
    public final void f() throws IOException {
        this.e.f();
    }

    @Override // gz1.e0
    @NotNull
    public final e0 g(long j) {
        TimeUnit unit = TimeUnit.MILLISECONDS;
        kotlin.jvm.internal.i.f(unit, "unit");
        return this.e.g(j);
    }
}
