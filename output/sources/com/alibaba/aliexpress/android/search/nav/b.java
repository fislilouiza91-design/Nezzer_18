package com.alibaba.aliexpress.android.search.nav;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.search.service.callback.ISearchHintGetCallback;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements ISearchHintGetCallback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.module.search.service.callback.ISearchHintGetCallback
    public final void onHintGet(String str, Map<String, String> map, Map<String, String> map2, String str2, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-365109779")) {
            iSurgeon.surgeon$dispatch("-365109779", new Object[]{this, str, map, map2, str2, jSONObject});
        }
    }

    @Override // com.aliexpress.module.search.service.callback.ISearchHintGetCallback
    public final void onHintGetError() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1721559021")) {
            iSurgeon.surgeon$dispatch("-1721559021", new Object[]{this});
        }
    }
}
