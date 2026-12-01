package com.alibaba.aliexpress.android.search.core.ahe.holder;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final /* synthetic */ class BaseAHEViewHolder$onCreateInitData$extraStatus$1 extends FunctionReferenceImpl implements kv1.q<q, JSONObject, JSONObject, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public BaseAHEViewHolder$onCreateInitData$extraStatus$1(Object obj) {
        super(3, obj, BaseAHEViewHolder.class, "customAHEDataParams", "customAHEDataParams(Lcom/alibaba/aliexpress/android/search/core/ahe/holder/NativeToJSDataHolder;Lcom/alibaba/fastjson/JSONObject;Lcom/alibaba/fastjson/JSONObject;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((q) obj, (JSONObject) obj2, (JSONObject) obj3);
        return kotlin.l.a;
    }

    public final void invoke(@NotNull q qVar, @NotNull JSONObject jSONObject, @NotNull JSONObject jSONObject2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1902458378")) {
            iSurgeon.surgeon$dispatch("1902458378", new Object[]{this, qVar, jSONObject, jSONObject2});
            return;
        }
        kotlin.jvm.internal.i.f(qVar, "p0");
        kotlin.jvm.internal.i.f(jSONObject, "p1");
        kotlin.jvm.internal.i.f(jSONObject2, "p2");
        ((BaseAHEViewHolder) ((CallableReference) this).receiver).W(qVar, jSONObject, jSONObject2);
    }
}
