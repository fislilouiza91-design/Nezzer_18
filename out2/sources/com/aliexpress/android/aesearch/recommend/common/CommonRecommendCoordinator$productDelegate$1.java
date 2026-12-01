package com.aliexpress.android.aesearch.recommend.common;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class CommonRecommendCoordinator$productDelegate$1 extends FunctionReferenceImpl implements p<String, Integer, l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public CommonRecommendCoordinator$productDelegate$1(Object obj) {
        super(2, obj, CommonRecommendCoordinator.class, "reportProductExposure", "reportProductExposure(Ljava/lang/String;I)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((String) obj, ((Number) obj2).intValue());
        return l.a;
    }

    public final void invoke(@NotNull String str, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1716872218")) {
            iSurgeon.surgeon$dispatch("-1716872218", new Object[]{this, str, Integer.valueOf(i)});
        } else {
            i.f(str, "p0");
            CommonRecommendCoordinator.j((CommonRecommendCoordinator) ((CallableReference) this).receiver, str, i);
        }
    }
}
