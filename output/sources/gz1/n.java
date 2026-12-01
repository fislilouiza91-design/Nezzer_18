package gz1;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n extends e0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public e0 f54228e;

    public n(@NotNull e0 delegate) {
        kotlin.jvm.internal.i.f(delegate, "delegate");
        this.f54228e = delegate;
    }

    @Override // gz1.e0
    @NotNull
    public final e0 a() {
        return this.f54228e.a();
    }

    @Override // gz1.e0
    @NotNull
    public final e0 b() {
        return this.f54228e.b();
    }

    @Override // gz1.e0
    public final long c() {
        return this.f54228e.c();
    }

    @Override // gz1.e0
    @NotNull
    public final e0 d(long j12) {
        return this.f54228e.d(j12);
    }

    @Override // gz1.e0
    public final boolean e() {
        return this.f54228e.e();
    }

    @Override // gz1.e0
    public final void f() throws IOException {
        this.f54228e.f();
    }

    @Override // gz1.e0
    @NotNull
    public final e0 g(long j12) {
        TimeUnit unit = TimeUnit.MILLISECONDS;
        kotlin.jvm.internal.i.f(unit, "unit");
        return this.f54228e.g(j12);
    }
}
