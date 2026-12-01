package com.alibaba.aliexpress.android.search.core.monitor.optimize;

import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/ahe/holder/q;", AHEScrollableLayout.MSG_PROPERTY_data, "Lcom/alibaba/fastjson/JSONObject;", AHEScrollableLayout.MSG_PROPERTY_status, "modelObject", "Lkotlin/l;", "invoke", "(Lcom/alibaba/aliexpress/android/search/core/ahe/holder/q;Lcom/alibaba/fastjson/JSONObject;Lcom/alibaba/fastjson/JSONObject;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class SearchAHEPreloadManager$putSearchPreloadView$1$initData$1 extends Lambda implements q<com.alibaba.aliexpress.android.search.core.ahe.holder.q, JSONObject, JSONObject, l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ la.a $srpResult;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAHEPreloadManager$putSearchPreloadView$1$initData$1(la.a aVar) {
        super(3);
        this.$srpResult = aVar;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((com.alibaba.aliexpress.android.search.core.ahe.holder.q) obj, (JSONObject) obj2, (JSONObject) obj3);
        return l.a;
    }

    public final void invoke(@NotNull com.alibaba.aliexpress.android.search.core.ahe.holder.q qVar, @NotNull JSONObject jSONObject, @NotNull JSONObject jSONObject2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-485288616")) {
            iSurgeon.surgeon$dispatch("-485288616", new Object[]{this, qVar, jSONObject, jSONObject2});
            return;
        }
        i.f(qVar, AHEScrollableLayout.MSG_PROPERTY_data);
        i.f(jSONObject, AHEScrollableLayout.MSG_PROPERTY_status);
        i.f(jSONObject2, "modelObject");
        v8.b.f16656a.g(qVar, jSONObject, jSONObject2, this.$srpResult, Boolean.FALSE);
    }
}
