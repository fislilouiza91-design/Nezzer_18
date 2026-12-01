package gz1;

import java.io.IOException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements d0 {
    public final /* synthetic */ c0 a;
    public final /* synthetic */ r b;

    public e(c0 c0Var, r rVar) {
        this.a = c0Var;
        this.b = rVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        c0 c0Var = this.a;
        c0Var.h();
        try {
            try {
                this.b.close();
                kotlin.l lVar = kotlin.l.a;
                if (c0Var.i()) {
                    throw c0Var.k(null);
                }
            } catch (IOException e) {
                if (!c0Var.i()) {
                    throw e;
                }
                throw c0Var.k(e);
            }
        } catch (Throwable th) {
            c0Var.i();
            throw th;
        }
    }

    @Override // gz1.d0
    public final e0 d() {
        return this.a;
    }

    @NotNull
    public final String toString() {
        return "AsyncTimeout.source(" + this.b + ')';
    }

    @Override // gz1.d0
    public final long v(@NotNull g sink, long j) throws IOException {
        kotlin.jvm.internal.i.f(sink, "sink");
        c0 c0Var = this.a;
        c0Var.h();
        try {
            try {
                long jV = this.b.v(sink, j);
                if (c0Var.i()) {
                    throw c0Var.k(null);
                }
                return jV;
            } catch (IOException e) {
                if (c0Var.i()) {
                    throw c0Var.k(e);
                }
                throw e;
            }
        } catch (Throwable th) {
            c0Var.i();
            throw th;
        }
    }
}
