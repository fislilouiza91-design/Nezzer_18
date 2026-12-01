package com.alibaba.aliexpress.android.search.core.net.bean;

import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import w9.a;
import w9.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\b&\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\u000e\u001a\u00020\r\"\b\b\u0000\u0010\b*\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00028\u0000H&¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0006\"\u0004\b\u0013\u0010\u0014R$\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\u0014R$\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\u0014R$\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\u0014¨\u0006\u001e"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/net/bean/BaseSearchBean;", "Ljava/io/Serializable;", "<init>", "()V", CodeInputView.EMPTY_TEXT, "getTypeName", "()Ljava/lang/String;", "Lw9/b;", "T", "Lcom/alibaba/fastjson/JSONObject;", "originData", AHEScrollableLayout.MSG_PROPERTY_data, "result", "Lw9/a;", "onParse", "(Lcom/alibaba/fastjson/JSONObject;Lcom/alibaba/fastjson/JSONObject;Lw9/b;)Lw9/a;", "type", "Ljava/lang/String;", "getType", "setType", "(Ljava/lang/String;)V", "rn", "getRn", "setRn", "abtest", "getAbtest", "setAbtest", "pageType", "getPageType", "setPageType", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class BaseSearchBean implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String abtest;

    @Nullable
    private String pageType;

    @Nullable
    private String rn;

    @JSONField(name = "tItemType")
    @Nullable
    private String type;

    @Nullable
    public final String getAbtest() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-51933550") ? (String) iSurgeon.surgeon$dispatch("-51933550", new Object[]{this}) : this.abtest;
    }

    @Nullable
    public final String getPageType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1522347832") ? (String) iSurgeon.surgeon$dispatch("-1522347832", new Object[]{this}) : this.pageType;
    }

    @Nullable
    public final String getRn() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-776400869") ? (String) iSurgeon.surgeon$dispatch("-776400869", new Object[]{this}) : this.rn;
    }

    @Nullable
    public final String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-97390311") ? (String) iSurgeon.surgeon$dispatch("-97390311", new Object[]{this}) : this.type;
    }

    @NotNull
    public abstract String getTypeName();

    @NotNull
    public abstract <T extends b> a onParse(@NotNull JSONObject originData, @NotNull JSONObject data, @NotNull T result) throws Exception;

    public final void setAbtest(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1289935244")) {
            iSurgeon.surgeon$dispatch("1289935244", new Object[]{this, str});
        } else {
            this.abtest = str;
        }
    }

    public final void setPageType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "169529622")) {
            iSurgeon.surgeon$dispatch("169529622", new Object[]{this, str});
        } else {
            this.pageType = str;
        }
    }

    public final void setRn(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "542728995")) {
            iSurgeon.surgeon$dispatch("542728995", new Object[]{this, str});
        } else {
            this.rn = str;
        }
    }

    public final void setType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "983110885")) {
            iSurgeon.surgeon$dispatch("983110885", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }
}
