package com.aliexpress.app.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nMemoryUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemoryUtils.kt\ncom/aliexpress/app/util/MemoryUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,25:1\n1#2:26\n*E\n"})
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final e a = new e();

    /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
        java.util.NoSuchElementException
        	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
        	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
        	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
        	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
        	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
        */
    public final long a() {
        /*
            r9 = this;
            r0 = 2
            r1 = 3
            r2 = 0
            r3 = 1
            com.alibaba.surgeon.bridge.ISurgeon r4 = com.aliexpress.app.util.e.$surgeonFlag
            java.lang.String r5 = "-970312611"
            boolean r6 = com.alibaba.surgeon.instrument.InstrumentAPI.support(r4, r5)
            if (r6 == 0) goto L1d
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r0[r2] = r9
            java.lang.Object r0 = r4.surgeon$dispatch(r5, r0)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            return r0
        L1d:
            java.lang.String r4 = "android.os.Process"
            java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch: java.lang.Throwable -> L57
            java.lang.String r5 = "readProcLines"
            java.lang.Class[] r6 = new java.lang.Class[r1]     // Catch: java.lang.Throwable -> L57
            java.lang.Class<java.lang.String> r7 = java.lang.String.class
            r6[r2] = r7     // Catch: java.lang.Throwable -> L57
            java.lang.Class<java.lang.String[]> r7 = java.lang.String[].class
            r6[r3] = r7     // Catch: java.lang.Throwable -> L57
            java.lang.Class<long[]> r7 = long[].class
            r6[r0] = r7     // Catch: java.lang.Throwable -> L57
            java.lang.reflect.Method r4 = r4.getMethod(r5, r6)     // Catch: java.lang.Throwable -> L57
            java.lang.String r5 = "MemTotal:"
            java.lang.String[] r5 = new java.lang.String[]{r5}     // Catch: java.lang.Throwable -> L57
            long[] r6 = new long[r3]     // Catch: java.lang.Throwable -> L57
            java.lang.Object[] r7 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L57
            java.lang.String r8 = "/proc/meminfo"
            r7[r2] = r8     // Catch: java.lang.Throwable -> L57
            r7[r3] = r5     // Catch: java.lang.Throwable -> L57
            r7[r0] = r6     // Catch: java.lang.Throwable -> L57
            if (r4 == 0) goto L59
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r7, r1)     // Catch: java.lang.Throwable -> L57
            r1 = 0
            r4.invoke(r1, r0)     // Catch: java.lang.Throwable -> L57
            goto L59
        L57:
            r0 = move-exception
            goto L64
        L59:
            r0 = r6[r2]     // Catch: java.lang.Throwable -> L57
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L57
            java.lang.Object r0 = kotlin.Result.constructor-impl(r0)     // Catch: java.lang.Throwable -> L57
            goto L6c
        L64:
            kotlin.Result$Failure r0 = kotlin.g.a(r0)
            java.lang.Object r0 = kotlin.Result.constructor-impl(r0)
        L6c:
            java.lang.Throwable r1 = kotlin.Result.exceptionOrNull-impl(r0)
            if (r1 != 0) goto L73
            goto L79
        L73:
            r0 = -1
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L79:
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.app.util.e.a():long");
    }
}
