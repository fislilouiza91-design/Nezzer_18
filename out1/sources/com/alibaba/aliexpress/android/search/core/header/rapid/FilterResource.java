package com.alibaba.aliexpress.android.search.core.header.rapid;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\u001c\u0010 \u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001c¨\u0006#"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/header/rapid/FilterResource;", "Ljava/io/Serializable;", "()V", "content", CodeInputView.EMPTY_TEXT, "Lcom/alibaba/aliexpress/android/search/core/header/rapid/FilterDTO;", "getContent", "()Ljava/util/List;", "setContent", "(Ljava/util/List;)V", "contentJSON", "Lcom/alibaba/fastjson/JSONArray;", "getContentJSON", "()Lcom/alibaba/fastjson/JSONArray;", "setContentJSON", "(Lcom/alibaba/fastjson/JSONArray;)V", "isRefresh", CodeInputView.EMPTY_TEXT, "()Z", "setRefresh", "(Z)V", "isShow", "setShow", "pageInfo", "Lcom/alibaba/fastjson/JSONObject;", "getPageInfo", "()Lcom/alibaba/fastjson/JSONObject;", "setPageInfo", "(Lcom/alibaba/fastjson/JSONObject;)V", "style", "getStyle", "setStyle", "trace", "getTrace", "setTrace", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FilterResource implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private List<FilterDTO> content;

    @Nullable
    private JSONArray contentJSON;
    private boolean isRefresh;
    private boolean isShow = true;

    @Nullable
    private JSONObject pageInfo;

    @Nullable
    private JSONObject style;

    @Nullable
    private JSONObject trace;

    @Nullable
    public final List<FilterDTO> getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-479136934") ? (List) iSurgeon.surgeon$dispatch("-479136934", new Object[]{this}) : this.content;
    }

    @Nullable
    public final JSONArray getContentJSON() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1249152057") ? (JSONArray) iSurgeon.surgeon$dispatch("1249152057", new Object[]{this}) : this.contentJSON;
    }

    @Nullable
    public final JSONObject getPageInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1449447225") ? (JSONObject) iSurgeon.surgeon$dispatch("-1449447225", new Object[]{this}) : this.pageInfo;
    }

    @Nullable
    public final JSONObject getStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-53066123") ? (JSONObject) iSurgeon.surgeon$dispatch("-53066123", new Object[]{this}) : this.style;
    }

    @Nullable
    public final JSONObject getTrace() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-246601119") ? (JSONObject) iSurgeon.surgeon$dispatch("-246601119", new Object[]{this}) : this.trace;
    }

    public final boolean isRefresh() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "689696045") ? ((Boolean) iSurgeon.surgeon$dispatch("689696045", new Object[]{this})).booleanValue() : this.isRefresh;
    }

    public final boolean isShow() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1581128525") ? ((Boolean) iSurgeon.surgeon$dispatch("1581128525", new Object[]{this})).booleanValue() : this.isShow;
    }

    public final void setContent(@Nullable List<FilterDTO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1428571210")) {
            iSurgeon.surgeon$dispatch("1428571210", new Object[]{this, list});
        } else {
            this.content = list;
        }
    }

    public final void setContentJSON(@Nullable JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "74047129")) {
            iSurgeon.surgeon$dispatch("74047129", new Object[]{this, jSONArray});
        } else {
            this.contentJSON = jSONArray;
        }
    }

    public final void setPageInfo(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1788622133")) {
            iSurgeon.surgeon$dispatch("1788622133", new Object[]{this, jSONObject});
        } else {
            this.pageInfo = jSONObject;
        }
    }

    public final void setRefresh(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1567116803")) {
            iSurgeon.surgeon$dispatch("-1567116803", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isRefresh = z10;
        }
    }

    public final void setShow(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1473205945")) {
            iSurgeon.surgeon$dispatch("1473205945", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isShow = z10;
        }
    }

    public final void setStyle(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "538901167")) {
            iSurgeon.surgeon$dispatch("538901167", new Object[]{this, jSONObject});
        } else {
            this.style = jSONObject;
        }
    }

    public final void setTrace(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1165716413")) {
            iSurgeon.surgeon$dispatch("-1165716413", new Object[]{this, jSONObject});
        } else {
            this.trace = jSONObject;
        }
    }
}
