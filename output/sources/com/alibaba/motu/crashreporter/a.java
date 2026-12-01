package com.alibaba.motu.crashreporter;

import com.alibaba.wireless.security.SecExceptionCode;
import com.taobao.android.tcrash.config.Configuration;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends e<e.a> {

    /* JADX INFO: renamed from: com.alibaba.motu.crashreporter.a$a, reason: collision with other inner class name */
    public static class C0142a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f14786a;

        static {
            a aVar = new a();
            aVar.f14789a = new HashMap();
            Boolean bool = Boolean.TRUE;
            aVar.a(new e.a(Configuration.enableUncaughtExceptionCatch, bool));
            aVar.a(new e.a(Configuration.enableUncaughtExceptionIgnore, bool));
            aVar.a(new e.a(Configuration.enableNativeExceptionCatch, bool));
            aVar.a(new e.a(Configuration.enableUCNativeExceptionCatch, bool));
            aVar.a(new e.a(Configuration.enableANRCatch, bool));
            aVar.a(new e.a(Configuration.enableMainLoopBlockCatch, bool));
            aVar.a(new e.a(Configuration.enableAllThreadCollection, bool));
            aVar.a(new e.a(Configuration.enableLogcatCollection, bool));
            aVar.a(new e.a(Configuration.enableEventsLogCollection, bool));
            Boolean bool2 = Boolean.FALSE;
            aVar.a(new e.a(Configuration.enableDumpHprof, bool2));
            aVar.a(new e.a(Configuration.enableExternalLinster, bool));
            aVar.a(new e.a(Configuration.enableSafeGuard, bool));
            aVar.a(new e.a(Configuration.enableUIProcessSafeGuard, bool2));
            aVar.a(new e.a(Configuration.enableFinalizeFake, bool));
            aVar.a(new e.a(Configuration.disableJitCompilation, bool));
            aVar.a(new e.a(Configuration.fileDescriptorLimit, Integer.valueOf(SecExceptionCode.SEC_ERROR_UMID_VALID)));
            aVar.a(new e.a(Configuration.mainLogLineLimit, 2000));
            aVar.a(new e.a(Configuration.eventsLogLineLimit, 200));
            aVar.a(new e.a(Configuration.enableReportContentCompress, bool));
            aVar.a(new e.a(Configuration.enableSecuritySDK, bool));
            aVar.a(new e.a(Configuration.adashxServerHost, "h-adashx.ut.taobao.com"));
            f14786a = aVar;
        }
    }
}
