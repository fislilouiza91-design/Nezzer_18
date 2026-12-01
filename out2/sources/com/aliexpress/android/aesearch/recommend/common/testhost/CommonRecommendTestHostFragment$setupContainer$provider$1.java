package com.aliexpress.android.aesearch.recommend.common.testhost;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class CommonRecommendTestHostFragment$setupContainer$provider$1 extends AdaptedFunctionReference implements kv1.a<l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public CommonRecommendTestHostFragment$setupContainer$provider$1(Object obj) {
        super(0, obj, c.class, "retry", "retry()Z", 8);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m412invoke();
        return l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m412invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-916499602")) {
            iSurgeon.surgeon$dispatch("-916499602", new Object[]{this});
        } else {
            ((c) ((AdaptedFunctionReference) this).receiver).o();
        }
    }
}
