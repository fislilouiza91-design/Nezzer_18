package com.aliexpress.android.moduleaidetail.usecase.async;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.AbilitySpanImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kv1.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/aliexpress/service/task/task/async/a;", AbilitySpanImpl.INVOKE, "()Lcom/aliexpress/service/task/task/async/a;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class AIDetailAsyncDispatcher$4 extends Lambda implements a<com.aliexpress.service.task.task.async.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final AIDetailAsyncDispatcher$4 INSTANCE = new AIDetailAsyncDispatcher$4();

    public AIDetailAsyncDispatcher$4() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kv1.a
    @NotNull
    public final com.aliexpress.service.task.task.async.a invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1241820863") ? (com.aliexpress.service.task.task.async.a) iSurgeon.surgeon$dispatch("1241820863", new Object[]{this}) : new com.aliexpress.service.task.task.async.a();
    }
}
