package com.alibaba.aliexpress.android.search.activate.bean;

import androidx.annotation.Keep;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.SuggestQueryBean;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\bR \u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\bR \u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR \u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\bR \u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0006\"\u0004\b\u001e\u0010\bR \u0010\u001f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0006\"\u0004\b!\u0010\bR \u0010\"\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010\bR \u0010%\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R \u0010+\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*R \u0010.\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0006\"\u0004\b0\u0010\bR \u00101\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0006\"\u0004\b3\u0010\bR \u00104\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010(\"\u0004\b6\u0010*R\u001c\u00107\u001a\u0004\u0018\u000108X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<¨\u0006="}, d2 = {"Lcom/alibaba/aliexpress/android/search/activate/bean/NativeSuggestCellTypeBean;", "Lcom/alibaba/aliexpress/android/search/core/searchbox/bean/SuggestQueryBean;", "()V", "actionUrl", CodeInputView.EMPTY_TEXT, "getActionUrl", "()Ljava/lang/String;", "setActionUrl", "(Ljava/lang/String;)V", "aiQuery", CodeInputView.EMPTY_TEXT, "getAiQuery", "()Ljava/lang/Boolean;", "setAiQuery", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "displayKeyWord", "getDisplayKeyWord", "setDisplayKeyWord", "iconUrl", "getIconUrl", "setIconUrl", "imageTagActionUrl", "getImageTagActionUrl", "setImageTagActionUrl", "imageTagHeight", "getImageTagHeight", "setImageTagHeight", "imageTagUrl", "getImageTagUrl", "setImageTagUrl", "imageTagWidth", "getImageTagWidth", "setImageTagWidth", "inputQuery", "getInputQuery", "setInputQuery", "keywordReferList", "Lcom/alibaba/fastjson/JSONArray;", "getKeywordReferList", "()Lcom/alibaba/fastjson/JSONArray;", "setKeywordReferList", "(Lcom/alibaba/fastjson/JSONArray;)V", "tagList", "getTagList", "setTagList", "tagPosition", "getTagPosition", "setTagPosition", "tagType", "getTagType", "setTagType", "tags", "getTags", "setTags", "utLogMap", "Lcom/alibaba/fastjson/JSONObject;", "getUtLogMap", "()Lcom/alibaba/fastjson/JSONObject;", "setUtLogMap", "(Lcom/alibaba/fastjson/JSONObject;)V", "module-search-activate_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class NativeSuggestCellTypeBean extends SuggestQueryBean {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JSONField(name = "search_action_url")
    @Nullable
    private String actionUrl;

    @JSONField(name = "ai_query")
    @Nullable
    private Boolean aiQuery;

    @JSONField(name = "display_keyword")
    @Nullable
    private String displayKeyWord;

    @JSONField(name = "icon_url")
    @Nullable
    private String iconUrl;

    @JSONField(name = "tag_search_action_url")
    @Nullable
    private String imageTagActionUrl;

    @JSONField(name = "business_tag_height")
    @Nullable
    private String imageTagHeight;

    @JSONField(name = "business_tag_url")
    @Nullable
    private String imageTagUrl;

    @JSONField(name = "business_tag_width")
    @Nullable
    private String imageTagWidth;

    @JSONField(name = "input_query")
    @Nullable
    private String inputQuery;

    @JSONField(name = "keyword_refer_list")
    @Nullable
    private JSONArray keywordReferList;

    @JSONField(name = "tag_list")
    @Nullable
    private JSONArray tagList;

    @JSONField(name = "business_tag_position")
    @Nullable
    private String tagPosition;

    @JSONField(name = "business_tag_type")
    @Nullable
    private String tagType;

    @JSONField(name = "business_tag_array")
    @Nullable
    private JSONArray tags;

    @Nullable
    private JSONObject utLogMap;

    @Nullable
    public final String getActionUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-806259477") ? (String) iSurgeon.surgeon$dispatch("-806259477", new Object[]{this}) : this.actionUrl;
    }

    @Nullable
    public final Boolean getAiQuery() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "900808971") ? (Boolean) iSurgeon.surgeon$dispatch("900808971", new Object[]{this}) : this.aiQuery;
    }

    @Nullable
    public final String getDisplayKeyWord() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1343787339") ? (String) iSurgeon.surgeon$dispatch("1343787339", new Object[]{this}) : this.displayKeyWord;
    }

    @Nullable
    public final String getIconUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1612234488") ? (String) iSurgeon.surgeon$dispatch("-1612234488", new Object[]{this}) : this.iconUrl;
    }

    @Nullable
    public final String getImageTagActionUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "745147884") ? (String) iSurgeon.surgeon$dispatch("745147884", new Object[]{this}) : this.imageTagActionUrl;
    }

    @Nullable
    public final String getImageTagHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "578914090") ? (String) iSurgeon.surgeon$dispatch("578914090", new Object[]{this}) : this.imageTagHeight;
    }

    @Nullable
    public final String getImageTagUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1964022014") ? (String) iSurgeon.surgeon$dispatch("-1964022014", new Object[]{this}) : this.imageTagUrl;
    }

    @Nullable
    public final String getImageTagWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "833686489") ? (String) iSurgeon.surgeon$dispatch("833686489", new Object[]{this}) : this.imageTagWidth;
    }

    @Nullable
    public final String getInputQuery() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "993480834") ? (String) iSurgeon.surgeon$dispatch("993480834", new Object[]{this}) : this.inputQuery;
    }

    @Nullable
    public final JSONArray getKeywordReferList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1912846423") ? (JSONArray) iSurgeon.surgeon$dispatch("1912846423", new Object[]{this}) : this.keywordReferList;
    }

    @Nullable
    public final JSONArray getTagList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2065580728") ? (JSONArray) iSurgeon.surgeon$dispatch("-2065580728", new Object[]{this}) : this.tagList;
    }

    @Nullable
    public final String getTagPosition() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1937948085") ? (String) iSurgeon.surgeon$dispatch("1937948085", new Object[]{this}) : this.tagPosition;
    }

    @Nullable
    public final String getTagType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1657063878") ? (String) iSurgeon.surgeon$dispatch("1657063878", new Object[]{this}) : this.tagType;
    }

    @Nullable
    public final JSONArray getTags() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "978808731") ? (JSONArray) iSurgeon.surgeon$dispatch("978808731", new Object[]{this}) : this.tags;
    }

    @Nullable
    public final JSONObject getUtLogMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-308977083") ? (JSONObject) iSurgeon.surgeon$dispatch("-308977083", new Object[]{this}) : this.utLogMap;
    }

    public final void setActionUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1189444885")) {
            iSurgeon.surgeon$dispatch("-1189444885", new Object[]{this, str});
        } else {
            this.actionUrl = str;
        }
    }

    public final void setAiQuery(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1991208973")) {
            iSurgeon.surgeon$dispatch("-1991208973", new Object[]{this, bool});
        } else {
            this.aiQuery = bool;
        }
    }

    public final void setDisplayKeyWord(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-409372173")) {
            iSurgeon.surgeon$dispatch("-409372173", new Object[]{this, str});
        } else {
            this.displayKeyWord = str;
        }
    }

    public final void setIconUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-55915154")) {
            iSurgeon.surgeon$dispatch("-55915154", new Object[]{this, str});
        } else {
            this.iconUrl = str;
        }
    }

    public final void setImageTagActionUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1659224566")) {
            iSurgeon.surgeon$dispatch("-1659224566", new Object[]{this, str});
        } else {
            this.imageTagActionUrl = str;
        }
    }

    public final void setImageTagHeight(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1649360884")) {
            iSurgeon.surgeon$dispatch("1649360884", new Object[]{this, str});
        } else {
            this.imageTagHeight = str;
        }
    }

    public final void setImageTagUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1239875764")) {
            iSurgeon.surgeon$dispatch("1239875764", new Object[]{this, str});
        } else {
            this.imageTagUrl = str;
        }
    }

    public final void setImageTagWidth(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1794186307")) {
            iSurgeon.surgeon$dispatch("-1794186307", new Object[]{this, str});
        } else {
            this.imageTagWidth = str;
        }
    }

    public final void setInputQuery(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1376748644")) {
            iSurgeon.surgeon$dispatch("-1376748644", new Object[]{this, str});
        } else {
            this.inputQuery = str;
        }
    }

    public final void setKeywordReferList(@Nullable JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "227995043")) {
            iSurgeon.surgeon$dispatch("227995043", new Object[]{this, jSONArray});
        } else {
            this.keywordReferList = jSONArray;
        }
    }

    public final void setTagList(@Nullable JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1555608938")) {
            iSurgeon.surgeon$dispatch("1555608938", new Object[]{this, jSONArray});
        } else {
            this.tagList = jSONArray;
        }
    }

    public final void setTagPosition(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1941864545")) {
            iSurgeon.surgeon$dispatch("1941864545", new Object[]{this, str});
        } else {
            this.tagPosition = str;
        }
    }

    public final void setTagType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1786880912")) {
            iSurgeon.surgeon$dispatch("-1786880912", new Object[]{this, str});
        } else {
            this.tagType = str;
        }
    }

    public final void setTags(@Nullable JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1865329887")) {
            iSurgeon.surgeon$dispatch("1865329887", new Object[]{this, jSONArray});
        } else {
            this.tags = jSONArray;
        }
    }

    public final void setUtLogMap(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1511509129")) {
            iSurgeon.surgeon$dispatch("-1511509129", new Object[]{this, jSONObject});
        } else {
            this.utLogMap = jSONObject;
        }
    }
}
