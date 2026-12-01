package com.aliexpress.android.aesearch.srp.util.pool;

import c20.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", InitSecurityBridge.BLANK_STRING, "runnable", "Ljava/lang/Runnable;", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Runnable;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class SearchThreadPool$cancelAll$1 extends Lambda implements l<Runnable, Boolean> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final SearchThreadPool$cancelAll$1 INSTANCE = new SearchThreadPool$cancelAll$1();

    public SearchThreadPool$cancelAll$1() {
        super(1);
    }

    @NotNull
    public final Boolean invoke(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1790453906")) {
            return (Boolean) iSurgeon.surgeon$dispatch("1790453906", new Object[]{this, runnable});
        }
        if (runnable instanceof b.RunnableC0009b) {
            b.RunnableC0009b runnableC0009b = (b.RunnableC0009b) runnable;
            AtomicReference<TaskState> atomicReferenceI = runnableC0009b.a().i();
            TaskState taskState = TaskState.QUEUED;
            TaskState taskState2 = TaskState.CANCELLED;
            while (!atomicReferenceI.compareAndSet(taskState, taskState2) && atomicReferenceI.get() == taskState) {
            }
            b.c.c(runnableC0009b.a().d());
        }
        return Boolean.TRUE;
    }
}
