package com.aliexpress.android.aehome.modules.recommend;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import kotlin.Metadata;
import kotlin.coroutines.e;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.aliexpress.android.aehome.modules.recommend.RecommendCacheLoadGate", f = "RecommendCacheLoadGate.kt", i = {0, 0, 0}, l = {56}, m = "loadAndApply", n = {"this", INoCaptchaComponent.token, "publisher"}, s = {"L$0", "L$1", "L$2"})
public final class RecommendCacheLoadGate$loadAndApply$1<T> extends ContinuationImpl {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendCacheLoadGate$loadAndApply$1(a aVar, e<? super RecommendCacheLoadGate$loadAndApply$1> eVar) {
        super(eVar);
        this.this$0 = aVar;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1816124557")) {
            return iSurgeon.surgeon$dispatch("-1816124557", new Object[]{this, obj});
        }
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.c(null, null, null, null, this);
    }
}
