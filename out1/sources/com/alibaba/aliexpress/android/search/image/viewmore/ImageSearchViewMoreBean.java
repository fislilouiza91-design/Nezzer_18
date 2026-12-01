package com.alibaba.aliexpress.android.search.image.viewmore;

import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpress.android.search.core.ahe.BaseSearchListBean;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/alibaba/aliexpress/android/search/image/viewmore/ImageSearchViewMoreBean;", "Lcom/alibaba/aliexpress/android/search/core/ahe/BaseSearchListBean;", "()V", AHEScrollableLayout.MSG_PROPERTY_data, "Lcom/alibaba/fastjson/JSONObject;", "getData", "()Lcom/alibaba/fastjson/JSONObject;", "setData", "(Lcom/alibaba/fastjson/JSONObject;)V", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ImageSearchViewMoreBean extends BaseSearchListBean {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private JSONObject data = new JSONObject();

    @NotNull
    public final JSONObject getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1624292996") ? (JSONObject) iSurgeon.surgeon$dispatch("-1624292996", new Object[]{this}) : this.data;
    }

    public final void setData(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1692508448")) {
            iSurgeon.surgeon$dispatch("1692508448", new Object[]{this, jSONObject});
        } else {
            i.f(jSONObject, "<set-?>");
            this.data = jSONObject;
        }
    }
}
