package okhttp3.internal.cache;

import gz1.s;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e extends xy1.a {
    public final /* synthetic */ DiskLruCache e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(DiskLruCache diskLruCache, String str) {
        super(str, true);
        this.e = diskLruCache;
    }

    @Override // xy1.a
    public final long a() {
        synchronized (this.e) {
            try {
                DiskLruCache diskLruCache = this.e;
                if (!diskLruCache.k || diskLruCache.l) {
                    return -1L;
                }
                try {
                    diskLruCache.C();
                } catch (IOException unused) {
                    this.e.m = true;
                }
                try {
                    if (this.e.r()) {
                        this.e.A();
                        this.e.h = 0;
                    }
                } catch (IOException unused2) {
                    DiskLruCache diskLruCache2 = this.e;
                    diskLruCache2.n = true;
                    diskLruCache2.f = s.a(new gz1.f());
                }
                return -1L;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
