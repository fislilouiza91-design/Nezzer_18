package com.aliexpress.android.aeflash.utils;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {InitSecurityBridge.BLANK_STRING, "it", "Lkotlin/l;", "<anonymous>", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 5, 1})
public final class ExecutorInObject$runTaskSafe$1 extends Lambda implements l<Throwable, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final ExecutorInObject$runTaskSafe$1 INSTANCE = new ExecutorInObject$runTaskSafe$1();

    public ExecutorInObject$runTaskSafe$1() {
        super(1);
    }

    public final void invoke(@NotNull Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1615603443")) {
            iSurgeon.surgeon$dispatch("1615603443", new Object[]{this, th});
        } else {
            kotlin.jvm.internal.i.f(th, "it");
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return kotlin.l.a;
    }
}
