package com.aliexpress.aepageflash.service;

import android.os.Handler;
import androidx.core.app.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class BatchHandlerThread {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Handler a = new Handler(a0.b("page_flash_batch_thread-001").getLooper());

    @NotNull
    public static final a c = new a();

    @NotNull
    public static final Object b = f.a(LazyThreadSafetyMode.SYNCHRONIZED, new kv1.a<BatchHandlerThread>() { // from class: com.aliexpress.aepageflash.service.BatchHandlerThread$Companion$instance$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final BatchHandlerThread m62invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "918257596") ? (BatchHandlerThread) iSurgeon.surgeon$dispatch("918257596", new Object[]{this}) : new BatchHandlerThread();
        }
    });

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1141484132")) {
                return (String) iSurgeon.surgeon$dispatch("-1141484132", new Object[]{this});
            }
            Object obj = BatchHandlerThread.b;
            return "page_flash_batch_thread-001";
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.e] */
        @NotNull
        public final BatchHandlerThread b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-370910990") ? (BatchHandlerThread) iSurgeon.surgeon$dispatch("-370910990", new Object[]{this}) : (BatchHandlerThread) BatchHandlerThread.b.getValue();
        }
    }

    @NotNull
    public final Handler a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-987254880") ? (Handler) iSurgeon.surgeon$dispatch("-987254880", new Object[]{this}) : this.a;
    }
}
