package com.aliexpress.android.aesearch.recommend.common;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.floor.product.d;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class CommonRecommendCoordinator$productDelegate$2 extends FunctionReferenceImpl implements p<JSONObject, d, l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public CommonRecommendCoordinator$productDelegate$2(Object obj) {
        super(2, obj, CommonRecommendCoordinator.class, "handleProductClick", "handleProductClick(Lcom/alibaba/fastjson/JSONObject;Lcom/aliexpress/android/aesearch/common/floor/product/ItemAHEViewModel;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((JSONObject) obj, (d) obj2);
        return l.a;
    }

    public final void invoke(@NotNull JSONObject jSONObject, @NotNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1977339337")) {
            iSurgeon.surgeon$dispatch("-1977339337", new Object[]{this, jSONObject, dVar});
            return;
        }
        i.f(jSONObject, "p0");
        i.f(dVar, "p1");
        CommonRecommendCoordinator.g((CommonRecommendCoordinator) ((CallableReference) this).receiver, jSONObject, dVar);
    }
}
