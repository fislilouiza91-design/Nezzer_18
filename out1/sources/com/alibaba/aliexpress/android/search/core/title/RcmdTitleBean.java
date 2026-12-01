package com.alibaba.aliexpress.android.search.core.title;

import androidx.annotation.NonNull;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import w9.a;
import w9.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class RcmdTitleBean extends BaseSearchBean {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TYPE_NAME = "nt_rcmd_title";
    public String subTitle;
    public String subTitleAction;
    public String textColor;
    public String title;
    public RcmdTitleImage titleImage;

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NonNull
    public String getTypeName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "104748912") ? (String) iSurgeon.surgeon$dispatch("104748912", new Object[]{this}) : TYPE_NAME;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NonNull
    public <T extends b> a onParse(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull T t7) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1581549220")) {
            return (a) iSurgeon.surgeon$dispatch("1581549220", new Object[]{this, jSONObject, jSONObject2, t7});
        }
        va.b bVar = new va.b();
        this.title = jSONObject2.getString("title");
        this.subTitle = jSONObject2.getString("subTitle");
        this.textColor = jSONObject2.getString("textColor");
        this.subTitleAction = jSONObject2.getString("subTitleAction");
        try {
            this.titleImage = (RcmdTitleImage) jSONObject2.getJSONObject("titleImage").toJavaObject(RcmdTitleImage.class);
        } catch (Exception unused) {
        }
        bVar.setOriginData(jSONObject);
        bVar.setSearchResult(t7);
        bVar.O0(this);
        return bVar;
    }
}
