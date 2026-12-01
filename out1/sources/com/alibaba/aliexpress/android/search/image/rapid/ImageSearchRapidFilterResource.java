package com.alibaba.aliexpress.android.search.image.rapid;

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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/alibaba/aliexpress/android/search/image/rapid/ImageSearchRapidFilterResource;", "Ljava/io/Serializable;", "()V", "content", CodeInputView.EMPTY_TEXT, "Lcom/alibaba/aliexpress/android/search/image/rapid/ImageSearchRapidFilterDTO;", "getContent", "()Ljava/util/List;", "setContent", "(Ljava/util/List;)V", "contentJSON", "Lcom/alibaba/fastjson/JSONArray;", "getContentJSON", "()Lcom/alibaba/fastjson/JSONArray;", "setContentJSON", "(Lcom/alibaba/fastjson/JSONArray;)V", "pageInfo", "Lcom/alibaba/fastjson/JSONObject;", "getPageInfo", "()Lcom/alibaba/fastjson/JSONObject;", "setPageInfo", "(Lcom/alibaba/fastjson/JSONObject;)V", "style", "getStyle", "setStyle", "trace", "getTrace", "setTrace", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ImageSearchRapidFilterResource implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private List<ImageSearchRapidFilterDTO> content;

    @Nullable
    private JSONArray contentJSON;

    @Nullable
    private JSONObject pageInfo;

    @Nullable
    private JSONObject style;

    @Nullable
    private JSONObject trace;

    @Nullable
    public final List<ImageSearchRapidFilterDTO> getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "906396500") ? (List) iSurgeon.surgeon$dispatch("906396500", new Object[]{this}) : this.content;
    }

    @Nullable
    public final JSONArray getContentJSON() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1057774387") ? (JSONArray) iSurgeon.surgeon$dispatch("1057774387", new Object[]{this}) : this.contentJSON;
    }

    @Nullable
    public final JSONObject getPageInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1710126657") ? (JSONObject) iSurgeon.surgeon$dispatch("1710126657", new Object[]{this}) : this.pageInfo;
    }

    @Nullable
    public final JSONObject getStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1359184699") ? (JSONObject) iSurgeon.surgeon$dispatch("1359184699", new Object[]{this}) : this.style;
    }

    @Nullable
    public final JSONObject getTrace() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1165649703") ? (JSONObject) iSurgeon.surgeon$dispatch("1165649703", new Object[]{this}) : this.trace;
    }

    public final void setContent(@Nullable List<ImageSearchRapidFilterDTO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1430434704")) {
            iSurgeon.surgeon$dispatch("1430434704", new Object[]{this, list});
        } else {
            this.content = list;
        }
    }

    public final void setContentJSON(@Nullable JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1563693345")) {
            iSurgeon.surgeon$dispatch("-1563693345", new Object[]{this, jSONArray});
        } else {
            this.contentJSON = jSONArray;
        }
    }

    public final void setPageInfo(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "951164667")) {
            iSurgeon.surgeon$dispatch("951164667", new Object[]{this, jSONObject});
        } else {
            this.pageInfo = jSONObject;
        }
    }

    public final void setStyle(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1369003689")) {
            iSurgeon.surgeon$dispatch("1369003689", new Object[]{this, jSONObject});
        } else {
            this.style = jSONObject;
        }
    }

    public final void setTrace(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-335613891")) {
            iSurgeon.surgeon$dispatch("-335613891", new Object[]{this, jSONObject});
        } else {
            this.trace = jSONObject;
        }
    }
}
