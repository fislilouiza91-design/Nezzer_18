package gz1;

import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.jvm.JvmField;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class x implements i {

    @JvmField
    @NotNull
    public final g a;

    @JvmField
    public boolean b;

    @JvmField
    @NotNull
    public final b0 c;

    public x(@NotNull b0 sink) {
        kotlin.jvm.internal.i.f(sink, "sink");
        this.c = sink;
        this.a = new g();
    }

    @Override // gz1.i
    @NotNull
    public final i D(@NotNull byte[] source) throws IOException {
        kotlin.jvm.internal.i.f(source, "source");
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        g gVar = this.a;
        gVar.getClass();
        gVar.p0(source, 0, source.length);
        f();
        return this;
    }

    @Override // gz1.i
    @NotNull
    public final i J(long j) throws IOException {
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        this.a.r0(j);
        f();
        return this;
    }

    @Override // gz1.i
    public final long K(@NotNull d0 d0Var) throws IOException {
        long j = 0;
        while (true) {
            long jV = ((r) d0Var).v(this.a, 8192);
            if (jV == -1) {
                return j;
            }
            j += jV;
            f();
        }
    }

    @Override // gz1.i
    @NotNull
    public final i Q(int i) throws IOException {
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        this.a.q0(i);
        f();
        return this;
    }

    @Override // gz1.i
    @NotNull
    public final i X(int i, @NotNull byte[] source) throws IOException {
        kotlin.jvm.internal.i.f(source, "source");
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        this.a.p0(source, 0, i);
        f();
        return this;
    }

    @Override // gz1.b0
    public final void a0(@NotNull g source, long j) throws IOException {
        kotlin.jvm.internal.i.f(source, "source");
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        this.a.a0(source, j);
        f();
    }

    @Override // gz1.i
    @NotNull
    public final g c() {
        return this.a;
    }

    @Override // gz1.b0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        b0 b0Var = this.c;
        if (this.b) {
            return;
        }
        g gVar = this.a;
        long j = gVar.b;
        if (j > 0) {
            b0Var.a0(gVar, j);
        }
        th = null;
        try {
            b0Var.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.b = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // gz1.b0
    @NotNull
    public final e0 d() {
        return this.c.d();
    }

    @Override // gz1.i
    @NotNull
    public final i d0(@NotNull ByteString byteString) throws IOException {
        kotlin.jvm.internal.i.f(byteString, "byteString");
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        this.a.o0(byteString);
        f();
        return this;
    }

    @NotNull
    public final i f() throws IOException {
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        g gVar = this.a;
        long jK = gVar.k();
        if (jK > 0) {
            this.c.a0(gVar, jK);
        }
        return this;
    }

    @Override // gz1.b0, java.io.Flushable
    public final void flush() throws IOException {
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        g gVar = this.a;
        long j = gVar.b;
        b0 b0Var = this.c;
        if (j > 0) {
            b0Var.a0(gVar, j);
        }
        b0Var.flush();
    }

    @NotNull
    public final i h(int i) throws IOException {
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        this.a.t0(i);
        f();
        return this;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.b;
    }

    @NotNull
    public final String toString() {
        return "buffer(" + this.c + ')';
    }

    @Override // gz1.i
    @NotNull
    public final i u(@NotNull String string) throws IOException {
        kotlin.jvm.internal.i.f(string, "string");
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        this.a.w0(string);
        f();
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(@NotNull ByteBuffer source) throws IOException {
        kotlin.jvm.internal.i.f(source, "source");
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.a.write(source);
        f();
        return iWrite;
    }
}
