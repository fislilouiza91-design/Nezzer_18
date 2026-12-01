package com.alibaba.aliexpress.android.search.core.pop.feedback;

import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u0000 '2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\u000e\u001a\u00020\r\"\b\b\u0000\u0010\b*\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\u001bR$\u0010\u001c\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\"\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0018\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010\u001bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001d\u001a\u0004\b%\u0010\u001f\"\u0004\b&\u0010!¨\u0006)"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/pop/feedback/UserFeedBackBean;", "Lcom/alibaba/aliexpress/android/search/core/net/bean/BaseSearchBean;", "<init>", "()V", CodeInputView.EMPTY_TEXT, "getTypeName", "()Ljava/lang/String;", "Lw9/b;", "T", "Lcom/alibaba/fastjson/JSONObject;", "originData", AHEScrollableLayout.MSG_PROPERTY_data, "result", "Lw9/a;", "onParse", "(Lcom/alibaba/fastjson/JSONObject;Lcom/alibaba/fastjson/JSONObject;Lw9/b;)Lw9/a;", "Lcom/alibaba/aliexpress/android/search/core/pop/feedback/v;", "toastConfig", "Lcom/alibaba/aliexpress/android/search/core/pop/feedback/v;", "getToastConfig", "()Lcom/alibaba/aliexpress/android/search/core/pop/feedback/v;", "setToastConfig", "(Lcom/alibaba/aliexpress/android/search/core/pop/feedback/v;)V", "link", "Ljava/lang/String;", "getLink", "setLink", "(Ljava/lang/String;)V", "trace", "Lcom/alibaba/fastjson/JSONObject;", "getTrace", "()Lcom/alibaba/fastjson/JSONObject;", "setTrace", "(Lcom/alibaba/fastjson/JSONObject;)V", "title", "getTitle", "setTitle", "getOriginData", "setOriginData", "Companion", "a", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class UserFeedBackBean extends BaseSearchBean {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TYPE_NAME = "userFeedBack";

    @Nullable
    private String link;

    @Nullable
    private JSONObject originData;

    @Nullable
    private String title;

    @Nullable
    private v toastConfig;

    @Nullable
    private JSONObject trace;

    @Nullable
    public final String getLink() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "18691811") ? (String) iSurgeon.surgeon$dispatch("18691811", new Object[]{this}) : this.link;
    }

    @Nullable
    public final JSONObject getOriginData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-501938873") ? (JSONObject) iSurgeon.surgeon$dispatch("-501938873", new Object[]{this}) : this.originData;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-305125947") ? (String) iSurgeon.surgeon$dispatch("-305125947", new Object[]{this}) : this.title;
    }

    @Nullable
    public final v getToastConfig() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1339348823") ? (v) iSurgeon.surgeon$dispatch("-1339348823", new Object[]{this}) : this.toastConfig;
    }

    @Nullable
    public final JSONObject getTrace() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2122969778") ? (JSONObject) iSurgeon.surgeon$dispatch("-2122969778", new Object[]{this}) : this.trace;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NotNull
    public String getTypeName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-544410290") ? (String) iSurgeon.surgeon$dispatch("-544410290", new Object[]{this}) : TYPE_NAME;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NotNull
    public <T extends w9.b> w9.a onParse(@NotNull JSONObject originData, @NotNull JSONObject data, @NotNull T result) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2009266426")) {
            return (w9.a) iSurgeon.surgeon$dispatch("-2009266426", new Object[]{this, originData, data, result});
        }
        kotlin.jvm.internal.i.f(originData, "originData");
        kotlin.jvm.internal.i.f(data, AHEScrollableLayout.MSG_PROPERTY_data);
        kotlin.jvm.internal.i.f(result, "result");
        this.originData = data;
        JSONObject jSONObject = data.getJSONObject("content");
        JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject("toast") : null;
        this.title = jSONObject2 != null ? jSONObject2.getString("title") : null;
        this.link = jSONObject2 != null ? jSONObject2.getString("link") : null;
        this.trace = jSONObject2 != null ? jSONObject2.getJSONObject("trace") : null;
        this.toastConfig = v.f7154e.a(jSONObject2 != null ? jSONObject2.getJSONObject("config") : null);
        w wVar = new w();
        wVar.N0(this);
        return wVar;
    }

    public final void setLink(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "286689371")) {
            iSurgeon.surgeon$dispatch("286689371", new Object[]{this, str});
        } else {
            this.link = str;
        }
    }

    public final void setOriginData(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1172939339")) {
            iSurgeon.surgeon$dispatch("-1172939339", new Object[]{this, jSONObject});
        } else {
            this.originData = jSONObject;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1622397777")) {
            iSurgeon.surgeon$dispatch("1622397777", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }

    public final void setToastConfig(@Nullable v vVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "225346841")) {
            iSurgeon.surgeon$dispatch("225346841", new Object[]{this, vVar});
        } else {
            this.toastConfig = vVar;
        }
    }

    public final void setTrace(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "796397302")) {
            iSurgeon.surgeon$dispatch("796397302", new Object[]{this, jSONObject});
        } else {
            this.trace = jSONObject;
        }
    }
}
