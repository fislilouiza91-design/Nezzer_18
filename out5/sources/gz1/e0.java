package gz1;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class e0 {

    @JvmField
    @NotNull
    public static final a d = new a();
    public boolean a;
    public long b;
    public long c;

    @NotNull
    public e0 a() {
        this.a = false;
        return this;
    }

    @NotNull
    public e0 b() {
        this.c = 0L;
        return this;
    }

    public long c() {
        if (this.a) {
            return this.b;
        }
        throw new IllegalStateException("No deadline");
    }

    @NotNull
    public e0 d(long j) {
        this.a = true;
        this.b = j;
        return this;
    }

    public boolean e() {
        return this.a;
    }

    public void f() throws IOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
        if (this.a && this.b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    @NotNull
    public e0 g(long j) {
        TimeUnit unit = TimeUnit.MILLISECONDS;
        kotlin.jvm.internal.i.f(unit, "unit");
        if (j < 0) {
            throw new IllegalArgumentException(androidx.credentials.e.b(j, "timeout < 0: ").toString());
        }
        this.c = unit.toNanos(j);
        return this;
    }

    public static final class a extends e0 {
        @Override // gz1.e0
        @NotNull
        public final e0 g(long j) {
            TimeUnit unit = TimeUnit.MILLISECONDS;
            kotlin.jvm.internal.i.f(unit, "unit");
            return this;
        }

        @Override // gz1.e0
        public final void f() {
        }

        @Override // gz1.e0
        @NotNull
        public final e0 d(long j) {
            return this;
        }
    }
}
