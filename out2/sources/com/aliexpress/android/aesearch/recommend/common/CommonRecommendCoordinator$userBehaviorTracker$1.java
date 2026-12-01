package com.aliexpress.android.aesearch.recommend.common;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class CommonRecommendCoordinator$userBehaviorTracker$1 extends FunctionReferenceImpl implements kv1.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public CommonRecommendCoordinator$userBehaviorTracker$1(Object obj) {
        super(0, obj, CommonRecommendCoordinator.class, "resolveSpmUrl", "resolveSpmUrl()Ljava/lang/String;", 0);
    }

    @NotNull
    public final String invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2056762548") ? (String) iSurgeon.surgeon$dispatch("2056762548", new Object[]{this}) : CommonRecommendCoordinator.k((CommonRecommendCoordinator) ((CallableReference) this).receiver);
    }
}
