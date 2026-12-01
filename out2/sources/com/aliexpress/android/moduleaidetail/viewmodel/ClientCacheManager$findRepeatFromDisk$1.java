package com.aliexpress.android.moduleaidetail.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.aliexpress.android.moduleaidetail.viewmodel.ClientCacheManager", f = "ClientCacheManager.kt", i = {0}, l = {41}, m = "findRepeatFromDisk$suspendImpl", n = {"$this"}, s = {"L$0"})
public final class ClientCacheManager$findRepeatFromDisk$1 extends ContinuationImpl {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClientCacheManager$findRepeatFromDisk$1(d dVar, kotlin.coroutines.e<? super ClientCacheManager$findRepeatFromDisk$1> eVar) {
        super(eVar);
        this.this$0 = dVar;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-354454109")) {
            return iSurgeon.surgeon$dispatch("-354454109", new Object[]{this, obj});
        }
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return d.f(this.this$0, null, this);
    }
}
