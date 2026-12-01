package com.alibaba.aliexpress.android.search.core.header.forbidden;

import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import w9.a;
import w9.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\u000e\u001a\u00020\r\"\b\b\u0000\u0010\b*\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/header/forbidden/SrpForbiddenBean;", "Lcom/alibaba/aliexpress/android/search/core/net/bean/BaseSearchBean;", "<init>", "()V", CodeInputView.EMPTY_TEXT, "getTypeName", "()Ljava/lang/String;", "Lw9/b;", "T", "Lcom/alibaba/fastjson/JSONObject;", "originData", AHEScrollableLayout.MSG_PROPERTY_data, "result", "Lw9/a;", "onParse", "(Lcom/alibaba/fastjson/JSONObject;Lcom/alibaba/fastjson/JSONObject;Lw9/b;)Lw9/a;", "Lcom/alibaba/aliexpress/android/search/core/header/forbidden/ForbiddenComp;", "forbiddenBean", "Lcom/alibaba/aliexpress/android/search/core/header/forbidden/ForbiddenComp;", "Companion", "a", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SrpForbiddenBean extends BaseSearchBean {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TYPE_NAME = "nt_forbidden";

    @JvmField
    @Nullable
    public ForbiddenComp forbiddenBean;

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NotNull
    public String getTypeName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-841774292") ? (String) iSurgeon.surgeon$dispatch("-841774292", new Object[]{this}) : TYPE_NAME;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NotNull
    public <T extends b> a onParse(@NotNull JSONObject originData, @NotNull JSONObject data, @NotNull T result) {
        ForbiddenComp forbiddenComp;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1691971736")) {
            return (a) iSurgeon.surgeon$dispatch("-1691971736", new Object[]{this, originData, data, result});
        }
        i.f(originData, "originData");
        i.f(data, AHEScrollableLayout.MSG_PROPERTY_data);
        i.f(result, "result");
        d9.b bVar = new d9.b();
        String string = data.toString();
        int i10 = ie.a.f14040a;
        this.forbiddenBean = (ForbiddenComp) JSON.parseObject(string, ForbiddenComp.class);
        String string2 = originData.getString("tpp_trace");
        if (string2 != null && (forbiddenComp = this.forbiddenBean) != null) {
            forbiddenComp.tppTrace = string2;
        }
        bVar.N0(this);
        return bVar;
    }
}
