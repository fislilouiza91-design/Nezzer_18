package gz1;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class w implements d0 {
    public final g a;
    public z b;
    public int c;
    public boolean d;
    public long e;
    public final j f;

    public w(@NotNull j jVar) {
        this.f = jVar;
        g gVarC = jVar.c();
        this.a = gVarC;
        z zVar = gVarC.a;
        this.b = zVar;
        this.c = zVar != null ? zVar.b : -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.d = true;
    }

    @Override // gz1.d0
    @NotNull
    public final e0 d() {
        return this.f.d();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r3 == r5.b) goto L15;
     */
    @Override // gz1.d0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long v(@org.jetbrains.annotations.NotNull gz1.g r9, long r10) {
        /*
            r8 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.i.f(r9, r0)
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L6b
            boolean r3 = r8.d
            if (r3 != 0) goto L63
            gz1.z r3 = r8.b
            gz1.g r4 = r8.a
            if (r3 == 0) goto L2b
            gz1.z r5 = r4.a
            if (r3 != r5) goto L23
            int r3 = r8.c
            kotlin.jvm.internal.i.c(r5)
            int r5 = r5.b
            if (r3 != r5) goto L23
            goto L2b
        L23:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Peek source is invalid because upstream source was used"
            r9.<init>(r10)
            throw r9
        L2b:
            if (r2 != 0) goto L2e
            return r0
        L2e:
            long r0 = r8.e
            r2 = 1
            long r0 = r0 + r2
            gz1.j r2 = r8.f
            boolean r0 = r2.request(r0)
            if (r0 != 0) goto L3e
            r9 = -1
            return r9
        L3e:
            gz1.z r0 = r8.b
            if (r0 != 0) goto L4c
            gz1.z r0 = r4.a
            if (r0 == 0) goto L4c
            r8.b = r0
            int r0 = r0.b
            r8.c = r0
        L4c:
            long r0 = r4.b
            long r2 = r8.e
            long r0 = r0 - r2
            long r6 = java.lang.Math.min(r10, r0)
            gz1.g r2 = r8.a
            long r4 = r8.e
            r3 = r9
            r2.n(r3, r4, r6)
            long r9 = r8.e
            long r9 = r9 + r6
            r8.e = r9
            return r6
        L63:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "closed"
            r9.<init>(r10)
            throw r9
        L6b:
            java.lang.String r9 = "byteCount < 0: "
            java.lang.String r9 = androidx.credentials.e.b(r10, r9)
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: gz1.w.v(gz1.g, long):long");
    }
}
