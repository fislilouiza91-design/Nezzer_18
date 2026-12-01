package com.ahe.jscore.sdk.tracker;

import com.alibaba.surgeon.bridge.ISurgeon;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class JSCoreExceptionUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int AHE_CALL_JS_GLOBAL_FUNCTION_CRASH = 234002;
    public static final String AHE_COLLECT_JS_MODULE = "AHE_COLLECT_JS_MODULE";
    public static final int AHE_COLLECT_JS_MODULE_CRASH = 234003;
    public static final int AHE_CONSUME_EXPRESSION_JS_EXECUTE_CRASH = 234011;
    public static final int AHE_EVALUATE_JS_EXECUTE_CRASH = 234010;
    public static final int AHE_EVALUATE_JS_ON_CREATE_CRASH = 234005;
    public static final int AHE_EVALUATE_JS_ON_DESTROY_CRASH = 234009;
    public static final int AHE_EVALUATE_JS_ON_PAUSE_CRASH = 234007;
    public static final int AHE_EVALUATE_JS_ON_RESUME_CRASH = 234008;
    public static final int AHE_EVALUATE_JS_ON_STOP_CRASH = 234006;
    public static final int AHE_EVALUATE_JS_SCRIPT_CRASH = 234004;
    public static final String EVALUATE_JS_SCRIPT = "EVALUATE_JS_SCRIPT";
    public static final String JS_CORE_CallJSGlobalFunction = "callJSGlobalFunction";
    public static final String JS_EXECUTE_ERROR = "JS_EXECUTE_ERROR";
    public static final String JS_FEATURE_TYPE = "JS_CORE";
    public static final String JS_LIFECYCLE = "JS_LifeCycle";

    /* JADX WARN: Code duplicated, block: B:21:0x0041 A[Catch: IOException -> 0x0044, TRY_LEAVE, TryCatch #1 {IOException -> 0x0044, blocks: (B:19:0x003c, B:21:0x0041), top: B:35:0x003c }] */
    /* JADX WARN: Unreachable blocks removed: 6, instructions: 6 */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:32:0x0050
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public static java.lang.String getStackTrace(java.lang.Throwable r4) {
        /*
            com.alibaba.surgeon.bridge.ISurgeon r0 = com.ahe.jscore.sdk.tracker.JSCoreExceptionUtils.$surgeonFlag
            java.lang.String r1 = "1771671611"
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
            java.io.StringWriter r1 = new java.io.StringWriter     // Catch: java.lang.Throwable -> L37
            r1.<init>()     // Catch: java.lang.Throwable -> L37
            java.io.PrintWriter r2 = new java.io.PrintWriter     // Catch: java.lang.Throwable -> L38
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L38
            r4.printStackTrace(r2)     // Catch: java.lang.Throwable -> L35
            java.lang.String r4 = r1.toString()     // Catch: java.lang.Throwable -> L35
            r2.close()     // Catch: java.io.IOException -> L34
            r1.close()     // Catch: java.io.IOException -> L34
        L34:
            return r4
        L35:
            r0 = r2
            goto L38
        L37:
            r1 = r0
        L38:
            java.lang.String r4 = "AHEExceptionUtil getStackTrace Exception"
            if (r0 == 0) goto L3f
            r0.close()     // Catch: java.io.IOException -> L44
        L3f:
            if (r1 == 0) goto L44
            r1.close()     // Catch: java.io.IOException -> L44
        L44:
            return r4
        L45:
            r4 = move-exception
            if (r0 == 0) goto L4b
            r0.close()     // Catch: java.io.IOException -> L50
        L4b:
            if (r1 == 0) goto L50
            r1.close()     // Catch: java.io.IOException -> L50
        L50:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ahe.jscore.sdk.tracker.JSCoreExceptionUtils.getStackTrace(java.lang.Throwable):java.lang.String");
    }
}
