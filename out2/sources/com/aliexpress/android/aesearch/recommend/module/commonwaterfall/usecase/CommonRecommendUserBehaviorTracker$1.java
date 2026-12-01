package com.aliexpress.android.aesearch.recommend.module.commonwaterfall.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kv1.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class CommonRecommendUserBehaviorTracker$1 extends FunctionReferenceImpl implements a<Long> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final CommonRecommendUserBehaviorTracker$1 INSTANCE = new CommonRecommendUserBehaviorTracker$1();

    public CommonRecommendUserBehaviorTracker$1() {
        super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final Long m417invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "315316442") ? (Long) iSurgeon.surgeon$dispatch("315316442", new Object[]{this}) : Long.valueOf(System.currentTimeMillis());
    }
}
