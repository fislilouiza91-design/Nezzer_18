package gf1;

import android.util.Log;
import com.aliexpress.service.utils.l;
import java.io.File;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class e implements a {
    public final File b;
    public final long c;
    public cf1.b e;
    public final c d = new c();
    public final AtomicInteger f = new AtomicInteger();
    public final k a = new k();

    @Deprecated
    public e(File file, long j) {
        this.b = file;
        this.c = j;
    }

    private synchronized void resetDiskCache() {
        this.e = null;
    }

    @Override // gf1.a
    public File a(ef1.c cVar) {
        String strB = this.a.b(cVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Objects.toString(cVar);
        }
        try {
            cf1.b.e eVarR = getDiskCache().r(strB);
            if (eVarR != null) {
                return eVarR.a[0];
            }
            return null;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // gf1.a
    public final void b(ef1.c cVar, com.bumptech.glide.load.engine.e eVar) {
        c.a aVarA;
        if (this.f.get() >= 4) {
            l.c("aeGlide", "Skip put operation, reached maximum global failures.", new Object[0]);
            return;
        }
        String strB = this.a.b(cVar);
        c cVar2 = this.d;
        synchronized (cVar2) {
            try {
                aVarA = (c.a) cVar2.a.get(strB);
                if (aVarA == null) {
                    aVarA = cVar2.b.a();
                    cVar2.a.put(strB, aVarA);
                }
                aVarA.b++;
            } catch (Throwable th) {
                throw th;
            }
        }
        aVarA.a.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Objects.toString(cVar);
            }
            try {
                cf1.b diskCache = getDiskCache();
                if (diskCache.r(strB) != null) {
                    this.d.a(strB);
                    return;
                }
                cf1.b.c cVarK = diskCache.k(strB);
                if (cVarK == null) {
                    this.f.incrementAndGet();
                    IllegalStateException illegalStateException = new IllegalStateException("Had two simultaneous puts for: ".concat(strB));
                    l.d("aeGlide", illegalStateException, new Object[0]);
                    throw illegalStateException;
                }
                try {
                    if (eVar.a.encode(eVar.b, cVarK.c(), eVar.c)) {
                        cf1.b.f(cf1.b.this, cVarK, true);
                        cVarK.c = true;
                    }
                    cVarK.b();
                    this.d.a(strB);
                } catch (Throwable th2) {
                    cVarK.b();
                    throw th2;
                }
            } catch (IOException e) {
                l.c("aeGlide", "put error" + e, new Object[0]);
            }
        } catch (Throwable th3) {
            this.d.a(strB);
            throw th3;
        }
    }

    @Override // gf1.a
    public final synchronized void clear() {
        try {
            try {
                cf1.b diskCache = getDiskCache();
                diskCache.close();
                cf1.d.a(diskCache.a);
            } catch (IOException unused) {
            } finally {
                resetDiskCache();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized cf1.b getDiskCache() throws IOException {
        try {
            if (this.e == null) {
                this.e = cf1.b.y(this.b, this.c);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.e;
    }
}
