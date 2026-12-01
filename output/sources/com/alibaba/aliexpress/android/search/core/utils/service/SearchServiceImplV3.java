package com.alibaba.aliexpress.android.search.core.utils.service;

import androidx.annotation.Keep;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class SearchServiceImplV3 extends ISearchServiceV3 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private JSONObject rcmdCompliancePrams;

    @Override // com.alibaba.aliexpress.android.search.core.utils.service.ISearchServiceV3
    public JSONObject getBottomComplianceParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1961060493") ? (JSONObject) iSurgeon.surgeon$dispatch("-1961060493", new Object[]{this}) : this.rcmdCompliancePrams;
    }

    @Override // com.alibaba.aliexpress.android.search.core.utils.service.ISearchServiceV3
    public void updateBottomComplianceParams(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "66581104")) {
            iSurgeon.surgeon$dispatch("66581104", new Object[]{this, jSONObject});
        } else {
            this.rcmdCompliancePrams = jSONObject;
        }
    }
}
