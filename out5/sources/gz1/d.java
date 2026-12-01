package gz1;

import com.taobao.zcache.global.ZCacheGlobal;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements b0 {
    public final /* synthetic */ c0 a;
    public final /* synthetic */ v b;

    public d(c0 c0Var, v vVar) {
        this.a = c0Var;
        this.b = vVar;
    }

    @Override // gz1.b0
    public final void a0(@NotNull g source, long j) throws IOException {
        kotlin.jvm.internal.i.f(source, "source");
        b.b(source.b, 0L, j);
        while (true) {
            long j2 = 0;
            if (j <= 0) {
                return;
            }
            z zVar = source.a;
            kotlin.jvm.internal.i.c(zVar);
            while (j2 < ZCacheGlobal.ZCacheFeatureDisableIncrement) {
                j2 += (long) (zVar.c - zVar.b);
                if (j2 >= j) {
                    j2 = j;
                    break;
                } else {
                    zVar = zVar.f;
                    kotlin.jvm.internal.i.c(zVar);
                }
            }
            c0 c0Var = this.a;
            c0Var.h();
            try {
                try {
                    this.b.a0(source, j2);
                    kotlin.l lVar = kotlin.l.a;
                    if (c0Var.i()) {
                        throw c0Var.k(null);
                    }
                    j -= j2;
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
    }

    @Override // gz1.b0, java.io.Closeable, java.lang.AutoCloseable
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

    @Override // gz1.b0
    public final e0 d() {
        return this.a;
    }

    @Override // gz1.b0, java.io.Flushable
    public final void flush() throws IOException {
        c0 c0Var = this.a;
        c0Var.h();
        try {
            try {
                this.b.flush();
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

    @NotNull
    public final String toString() {
        return "AsyncTimeout.sink(" + this.b + ')';
    }
}
