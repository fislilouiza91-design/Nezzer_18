package com.taobao.android.abilitykit.utils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AKExceptionUtil {
    /* JADX WARN: Code duplicated, block: B:22:0x0032 A[Catch: IOException -> 0x002e, TRY_LEAVE, TryCatch #4 {IOException -> 0x002e, blocks: (B:18:0x002a, B:22:0x0032), top: B:45:0x002a }] */
    /* JADX WARN: Unreachable blocks removed: 9, instructions: 10 */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:29:0x0041
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public static java.lang.String getStackTrace(java.lang.Throwable r3) {
        /*
            if (r3 != 0) goto L5
            java.lang.String r3 = ""
            return r3
        L5:
            r0 = 0
            java.io.StringWriter r1 = new java.io.StringWriter     // Catch: java.lang.Throwable -> L25
            r1.<init>()     // Catch: java.lang.Throwable -> L25
            java.io.PrintWriter r2 = new java.io.PrintWriter     // Catch: java.lang.Throwable -> L26
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L26
            r3.printStackTrace(r2)     // Catch: java.lang.Throwable -> L23
            java.lang.String r3 = r1.toString()     // Catch: java.lang.Throwable -> L23
            r2.close()     // Catch: java.io.IOException -> L1e
            r1.close()     // Catch: java.io.IOException -> L1e
            return r3
        L1e:
            r0 = move-exception
            printStack(r0)
            return r3
        L23:
            r0 = r2
            goto L26
        L25:
            r1 = r0
        L26:
            java.lang.String r3 = "DXExceptionUtil getStackTrace Exception"
            if (r0 == 0) goto L30
            r0.close()     // Catch: java.io.IOException -> L2e
            goto L30
        L2e:
            r0 = move-exception
            goto L36
        L30:
            if (r1 == 0) goto L39
            r1.close()     // Catch: java.io.IOException -> L2e
            goto L39
        L36:
            printStack(r0)
        L39:
            return r3
        L3a:
            r3 = move-exception
            if (r0 == 0) goto L43
            r0.close()     // Catch: java.io.IOException -> L41
            goto L43
        L41:
            r0 = move-exception
            goto L49
        L43:
            if (r1 == 0) goto L4c
            r1.close()     // Catch: java.io.IOException -> L41
            goto L4c
        L49:
            printStack(r0)
        L4c:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.android.abilitykit.utils.AKExceptionUtil.getStackTrace(java.lang.Throwable):java.lang.String");
    }

    public static void printStack(Throwable th2) {
    }
}
