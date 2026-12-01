package n4;

import com.ahe.android.hybridengine.AHEngine;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Unreachable blocks removed: 9, instructions: 10 */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:33:0x0058
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public static java.lang.String a(java.lang.Throwable r4) {
        /*
            com.alibaba.surgeon.bridge.ISurgeon r0 = n4.a.$surgeonFlag
            java.lang.String r1 = "-320183420"
            boolean r2 = com.alibaba.surgeon.instrument.InstrumentAPI.support(r0, r1)
            if (r2 == 0) goto L17
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 0
            r2[r3] = r4
            java.lang.Object r4 = r0.surgeon$dispatch(r1, r2)
            java.lang.String r4 = (java.lang.String) r4
            return r4
        L17:
            if (r4 != 0) goto L1c
            java.lang.String r4 = ""
            return r4
        L1c:
            r0 = 0
            java.io.StringWriter r1 = new java.io.StringWriter     // Catch: java.lang.Throwable -> L3c
            r1.<init>()     // Catch: java.lang.Throwable -> L3c
            java.io.PrintWriter r2 = new java.io.PrintWriter     // Catch: java.lang.Throwable -> L3d
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L3d
            r4.printStackTrace(r2)     // Catch: java.lang.Throwable -> L3a
            java.lang.String r4 = r1.toString()     // Catch: java.lang.Throwable -> L3a
            r2.close()     // Catch: java.io.IOException -> L35
            r1.close()     // Catch: java.io.IOException -> L35
            return r4
        L35:
            r0 = move-exception
            b(r0)
            return r4
        L3a:
            r0 = r2
            goto L3d
        L3c:
            r1 = r0
        L3d:
            java.lang.String r4 = "AHEExceptionUtil getStackTrace Exception"
            if (r0 == 0) goto L47
            r0.close()     // Catch: java.io.IOException -> L45
            goto L47
        L45:
            r0 = move-exception
            goto L4d
        L47:
            if (r1 == 0) goto L50
            r1.close()     // Catch: java.io.IOException -> L45
            goto L50
        L4d:
            b(r0)
        L50:
            return r4
        L51:
            r4 = move-exception
            if (r0 == 0) goto L5a
            r0.close()     // Catch: java.io.IOException -> L58
            goto L5a
        L58:
            r0 = move-exception
            goto L60
        L5a:
            if (r1 == 0) goto L63
            r1.close()     // Catch: java.io.IOException -> L58
            goto L63
        L60:
            b(r0)
        L63:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: n4.a.a(java.lang.Throwable):java.lang.String");
    }

    public static void b(Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1178734770")) {
            iSurgeon.surgeon$dispatch("1178734770", new Object[]{th2});
        } else {
            if (!AHEngine.y() || th2 == null) {
                return;
            }
            th2.printStackTrace();
        }
    }
}
