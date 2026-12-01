package gz1;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class e0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @JvmField
    @NotNull
    public static final a f54215d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f54216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f54217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f54218c;

    @NotNull
    public e0 a() {
        this.f54216a = false;
        return this;
    }

    @NotNull
    public e0 b() {
        this.f54218c = 0L;
        return this;
    }

    public long c() {
        if (this.f54216a) {
            return this.f54217b;
        }
        throw new IllegalStateException("No deadline");
    }

    @NotNull
    public e0 d(long j12) {
        this.f54216a = true;
        this.f54217b = j12;
        return this;
    }

    public boolean e() {
        return this.f54216a;
    }

    public void f() throws IOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
        if (this.f54216a && this.f54217b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    @NotNull
    public e0 g(long j12) {
        TimeUnit unit = TimeUnit.MILLISECONDS;
        kotlin.jvm.internal.i.f(unit, "unit");
        if (j12 < 0) {
            throw new IllegalArgumentException(androidx.credentials.e.b(j12, "timeout < 0: ").toString());
        }
        this.f54218c = unit.toNanos(j12);
        return this;
    }

    public static final class a extends e0 {
        @Override // gz1.e0
        @NotNull
        public final e0 g(long j12) {
            TimeUnit unit = TimeUnit.MILLISECONDS;
            kotlin.jvm.internal.i.f(unit, "unit");
            return this;
        }

        @Override // gz1.e0
        public final void f() {
        }

        @Override // gz1.e0
        @NotNull
        public final e0 d(long j12) {
            return this;
        }
    }
}
