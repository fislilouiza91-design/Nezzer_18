package com.aliexpress.android.aesearch.recommend.common;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class CommonRecommendCoordinator$productDelegate$4 extends FunctionReferenceImpl implements q<String, JSONObject, wx.a, l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public CommonRecommendCoordinator$productDelegate$4(Object obj) {
        super(3, obj, CommonRecommendCoordinator.class, "handleProductFeedback", "handleProductFeedback(Ljava/lang/String;Lcom/alibaba/fastjson/JSONObject;Lcom/aliexpress/android/aesearch/common/floor/base/BaseFloorViewModel;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((String) obj, (JSONObject) obj2, (wx.a) obj3);
        return l.a;
    }

    public final void invoke(@Nullable String str, @NotNull JSONObject jSONObject, @NotNull wx.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1236943537")) {
            iSurgeon.surgeon$dispatch("1236943537", new Object[]{this, str, jSONObject, aVar});
            return;
        }
        i.f(jSONObject, "p1");
        i.f(aVar, "p2");
        CommonRecommendCoordinator.h((CommonRecommendCoordinator) ((CallableReference) this).receiver, str, jSONObject, aVar);
    }
}
