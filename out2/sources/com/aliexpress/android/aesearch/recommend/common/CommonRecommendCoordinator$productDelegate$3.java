package com.aliexpress.android.aesearch.recommend.common;

import com.alibaba.fastjson.JSONObject;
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
public final /* synthetic */ class CommonRecommendCoordinator$productDelegate$3 extends FunctionReferenceImpl implements p<String, JSONObject, l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public CommonRecommendCoordinator$productDelegate$3(Object obj) {
        super(2, obj, CommonRecommendCoordinator.class, "handleGotoSimilar", "handleGotoSimilar(Ljava/lang/String;Lcom/alibaba/fastjson/JSONObject;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((String) obj, (JSONObject) obj2);
        return l.a;
    }

    public final void invoke(@NotNull String str, @NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "321069141")) {
            iSurgeon.surgeon$dispatch("321069141", new Object[]{this, str, jSONObject});
            return;
        }
        i.f(str, "p0");
        i.f(jSONObject, "p1");
        CommonRecommendCoordinator.f((CommonRecommendCoordinator) ((CallableReference) this).receiver, str, jSONObject);
    }
}
