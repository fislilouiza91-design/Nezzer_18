package com.alibaba.aliexpress.android.service;

import androidx.annotation.Keep;
import com.alibaba.aliexpress.search.service.ISearchServiceV2;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import uq.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class SearchServiceImplV2 extends ISearchServiceV2 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private JSONObject rcmdCompliancePrams;

    @Override // com.alibaba.aliexpress.search.service.ISearchServiceV2
    public a getAdcSearchBox() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1160327711") ? (a) iSurgeon.surgeon$dispatch("-1160327711", new Object[]{this}) : new jb.a();
    }

    @Override // com.alibaba.aliexpress.search.service.ISearchServiceV2
    public JSONObject getBottomComplianceParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-98315016") ? (JSONObject) iSurgeon.surgeon$dispatch("-98315016", new Object[]{this}) : this.rcmdCompliancePrams;
    }

    @Override // com.alibaba.aliexpress.search.service.ISearchServiceV2
    public void initWeexComponent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "112880782")) {
            iSurgeon.surgeon$dispatch("112880782", new Object[]{this});
        }
    }

    @Override // com.alibaba.aliexpress.search.service.ISearchServiceV2
    public boolean isNewSearchBox() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-652700793")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-652700793", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.alibaba.aliexpress.search.service.ISearchServiceV2
    public void updateBottomComplianceParams(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-93657739")) {
            iSurgeon.surgeon$dispatch("-93657739", new Object[]{this, jSONObject});
        } else {
            this.rcmdCompliancePrams = jSONObject;
        }
    }
}
