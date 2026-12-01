package com.alibaba.aliexpress.android.search.core.header.suggest;

import androidx.annotation.NonNull;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import w9.a;
import w9.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SrpSuggestBarBean extends BaseSearchBean {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TYPE_NAME = "nt_suggest_bar";
    public SuggestQueryComp suggestQueryComp;

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NonNull
    public String getTypeName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1121368181") ? (String) iSurgeon.surgeon$dispatch("-1121368181", new Object[]{this}) : TYPE_NAME;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NonNull
    public <T extends b> a onParse(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull T t7) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-555154391")) {
            return (a) iSurgeon.surgeon$dispatch("-555154391", new Object[]{this, jSONObject, jSONObject2, t7});
        }
        this.suggestQueryComp = (SuggestQueryComp) jSONObject2.toJavaObject(SuggestQueryComp.class);
        j9.a aVar = new j9.a();
        aVar.setOriginData(jSONObject);
        aVar.N0(this);
        return aVar;
    }
}
