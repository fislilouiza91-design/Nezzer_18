package okhttp3.internal.cache;

import gz1.d0;
import gz1.m;
import java.io.IOException;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d extends m {
    public boolean b;
    public final /* synthetic */ DiskLruCache.a c;
    public final /* synthetic */ d0 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(DiskLruCache.a aVar, d0 d0Var, d0 d0Var2) {
        super(d0Var2);
        this.c = aVar;
        this.d = d0Var;
    }

    @Override // gz1.m, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        if (this.b) {
            return;
        }
        this.b = true;
        synchronized (this.c.j) {
            try {
                DiskLruCache.a aVar = this.c;
                int i = aVar.g - 1;
                aVar.g = i;
                if (i == 0 && aVar.e) {
                    aVar.j.B(aVar);
                }
                l lVar = l.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
