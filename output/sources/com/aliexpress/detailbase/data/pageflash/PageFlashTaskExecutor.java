package com.aliexpress.detailbase.data.pageflash;

import android.os.Handler;
import android.os.HandlerThread;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Stack;
import kotlin.LazyThreadSafetyMode;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class PageFlashTaskExecutor {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Object f27095a = kotlin.f.a(LazyThreadSafetyMode.SYNCHRONIZED, new kv1.a<PageFlashTaskExecutor>() { // from class: com.aliexpress.detailbase.data.pageflash.PageFlashTaskExecutor$Companion$instance$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kv1.a
        @NotNull
        public final PageFlashTaskExecutor invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "873197327") ? (PageFlashTaskExecutor) iSurgeon.surgeon$dispatch("873197327", new Object[]{this}) : new PageFlashTaskExecutor();
        }
    });

    public PageFlashTaskExecutor() {
        new Stack();
        HandlerThread handlerThread = new HandlerThread("pdp_local_template_update", 10);
        handlerThread.start();
        new Handler(handlerThread.getLooper());
    }
}
