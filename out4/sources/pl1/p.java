package pl1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p implements Runnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Object b;

    public p(l0 l0Var) {
        y yVar = y.e;
        this.b = l0Var;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0057 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r8 = this;
            int r0 = r8.a
            switch(r0) {
                case 0: goto L81;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r8.b
            xy1.e r0 = (xy1.e) r0
            monitor-enter(r0)
            java.lang.Object r1 = r8.b     // Catch: java.lang.Throwable -> L7e
            xy1.e r1 = (xy1.e) r1     // Catch: java.lang.Throwable -> L7e
            xy1.a r1 = r1.c()     // Catch: java.lang.Throwable -> L7e
            monitor-exit(r0)
            if (r1 == 0) goto L7d
            xy1.d r0 = r1.a
            kotlin.jvm.internal.i.c(r0)
            java.util.logging.Logger r2 = xy1.e.i
            java.util.logging.Level r3 = java.util.logging.Level.FINE
            boolean r2 = r2.isLoggable(r3)
            if (r2 == 0) goto L33
            xy1.e r3 = r0.e
            xy1.e$b r3 = r3.g
            long r3 = java.lang.System.nanoTime()
            java.lang.String r5 = "starting"
            xy1.b.a(r1, r0, r5)
            goto L35
        L33:
            r3 = -1
        L35:
            java.lang.Object r5 = r8.b     // Catch: java.lang.Throwable -> L59
            xy1.e r5 = (xy1.e) r5     // Catch: java.lang.Throwable -> L59
            xy1.e.a(r5, r1)     // Catch: java.lang.Throwable -> L59
            kotlin.l r5 = kotlin.l.a     // Catch: java.lang.Throwable -> L57
            if (r2 == 0) goto L5
            xy1.e r2 = r0.e
            xy1.e$b r2 = r2.g
            long r5 = java.lang.System.nanoTime()
            long r5 = r5 - r3
            java.lang.String r2 = xy1.b.b(r5)
            java.lang.String r3 = "finished run in "
            java.lang.String r2 = r3.concat(r2)
            xy1.b.a(r1, r0, r2)
            goto L5
        L57:
            r5 = move-exception
            goto L64
        L59:
            r5 = move-exception
            java.lang.Object r6 = r8.b     // Catch: java.lang.Throwable -> L57
            xy1.e r6 = (xy1.e) r6     // Catch: java.lang.Throwable -> L57
            xy1.e$b r6 = r6.g     // Catch: java.lang.Throwable -> L57
            r6.a(r8)     // Catch: java.lang.Throwable -> L57
            throw r5     // Catch: java.lang.Throwable -> L57
        L64:
            if (r2 == 0) goto L7c
            xy1.e r2 = r0.e
            xy1.e$b r2 = r2.g
            long r6 = java.lang.System.nanoTime()
            long r6 = r6 - r3
            java.lang.String r2 = xy1.b.b(r6)
            java.lang.String r3 = "failed a run in "
            java.lang.String r2 = r3.concat(r2)
            xy1.b.a(r1, r0, r2)
        L7c:
            throw r5
        L7d:
            return
        L7e:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        L81:
            pl1.y r0 = pl1.y.e
            boolean r1 = r0.b
            if (r1 != 0) goto Lbe
            r1 = 1
            r0.b = r1
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            java.lang.Object r3 = r8.b
            pl1.l0 r3 = (pl1.l0) r3
            android.content.Context r3 = r3.a
            r2.<init>(r3)
            r0.a = r2
            java.lang.Object r2 = r8.b
            pl1.l0 r2 = (pl1.l0) r2
            boolean r2 = r2.b
            r0.c = r2
            pl1.g0 r2 = new pl1.g0
            java.lang.Object r3 = r8.b
            pl1.l0 r3 = (pl1.l0) r3
            android.content.Context r3 = r3.a
            r2.<init>(r3)
            r0.d = r2
            boolean r2 = r0.c
            if (r2 == 0) goto Lbe
            pl1.s r2 = new pl1.s
            r3 = 0
            r2.<init>(r3, r1)
            pl1.x r1 = new pl1.x
            r1.<init>(r0, r2, r3)
            pl1.i.b(r1)
        Lbe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: pl1.p.run():void");
    }

    public p(xy1.e eVar) {
        this.b = eVar;
    }
}
