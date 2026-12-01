package okhttp3.internal.cache;

import gz1.d0;
import gz1.e0;
import gz1.g;
import gz1.j;
import gz1.x;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements d0 {
    public boolean a;
    public final /* synthetic */ j b;
    public final /* synthetic */ okhttp3.d.C0135d c;
    public final /* synthetic */ x d;

    public b(j jVar, okhttp3.d.C0135d c0135d, x xVar) {
        this.b = jVar;
        this.c = c0135d;
        this.d = xVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (!this.a) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (!wy1.d.g(this)) {
                this.a = true;
                this.c.a();
            }
        }
        this.b.close();
    }

    @Override // gz1.d0
    @NotNull
    public final e0 d() {
        return this.b.d();
    }

    @Override // gz1.d0
    public final long v(@NotNull g sink, long j) throws Throwable {
        i.f(sink, "sink");
        try {
            long jV = this.b.v(sink, j);
            x xVar = this.d;
            if (jV == -1) {
                if (!this.a) {
                    this.a = true;
                    xVar.close();
                }
                return -1L;
            }
            sink.n(xVar.a, sink.b - jV, jV);
            xVar.f();
            return jV;
        } catch (IOException e) {
            if (this.a) {
                throw e;
            }
            this.a = true;
            this.c.a();
            throw e;
        }
    }
}
