package com.aliexpress.adc.bridge.thread;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.coroutines.e;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.aliexpress.adc.bridge.thread.CoroutineTaskExecutor", f = "CoroutineIOExecutor.kt", i = {0}, l = {30}, m = "executeTask", n = {"startTime"}, s = {"J$0"})
public final class CoroutineTaskExecutor$executeTask$1 extends ContinuationImpl {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    long J$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineTaskExecutor$executeTask$1(b bVar, e<? super CoroutineTaskExecutor$executeTask$1> eVar) {
        super(eVar);
        this.this$0 = bVar;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1635120861")) {
            return iSurgeon.surgeon$dispatch("1635120861", new Object[]{this, obj});
        }
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.b(null, this);
    }
}
