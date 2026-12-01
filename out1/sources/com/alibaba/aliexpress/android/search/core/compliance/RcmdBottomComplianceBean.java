package com.alibaba.aliexpress.android.search.core.compliance;

import androidx.annotation.NonNull;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class RcmdBottomComplianceBean extends BaseSearchBean {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TYPE_NAME = "nt_rcmd_bottom_compliance_cell";
    public JSONObject data;

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NonNull
    public String getTypeName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "898275561") ? (String) iSurgeon.surgeon$dispatch("898275561", new Object[]{this}) : TYPE_NAME;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NonNull
    public <T extends w9.b> w9.a onParse(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull T t7) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-496836341")) {
            return (w9.a) iSurgeon.surgeon$dispatch("-496836341", new Object[]{this, jSONObject, jSONObject2, t7});
        }
        d dVar = new d();
        this.data = jSONObject2;
        dVar.setOriginData(jSONObject);
        dVar.setSearchResult(t7);
        dVar.O0(this);
        return dVar;
    }
}
