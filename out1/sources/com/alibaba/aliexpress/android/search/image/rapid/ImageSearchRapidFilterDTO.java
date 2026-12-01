package com.alibaba.aliexpress.android.search.image.rapid;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010B\u001a\u00020\u001aR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\bR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR\u001c\u0010!\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR\u001c\u0010$\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR\u001c\u0010'\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010\bR\u001a\u0010*\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0016\"\u0004\b,\u0010\u0018R\u001c\u0010-\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0006\"\u0004\b/\u0010\bR\u001c\u00100\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0006\"\u0004\b2\u0010\bR\u001c\u00103\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0006\"\u0004\b5\u0010\bR\u001c\u00106\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u0006\"\u0004\b8\u0010\bR\u001c\u00109\u001a\u0004\u0018\u00010:X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001c\u0010?\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u0006\"\u0004\bA\u0010\b¨\u0006C"}, d2 = {"Lcom/alibaba/aliexpress/android/search/image/rapid/ImageSearchRapidFilterDTO;", "Ljava/io/Serializable;", "()V", "attributeId", CodeInputView.EMPTY_TEXT, "getAttributeId", "()Ljava/lang/String;", "setAttributeId", "(Ljava/lang/String;)V", "content", CodeInputView.EMPTY_TEXT, "Lcom/alibaba/aliexpress/android/search/image/rapid/ImageSearchRapidFilterItemDTO;", "getContent", "()Ljava/util/List;", "setContent", "(Ljava/util/List;)V", "existSelectedValue", "getExistSelectedValue", "setExistSelectedValue", "index", CodeInputView.EMPTY_TEXT, "getIndex", "()I", "setIndex", "(I)V", "isExposure", CodeInputView.EMPTY_TEXT, "()Z", "setExposure", "(Z)V", "multi", "getMulti", "setMulti", "multiValSep", "getMultiValSep", "setMultiValSep", "paramName", "getParamName", "setParamName", "paramType", "getParamType", "setParamType", "position", "getPosition", "setPosition", "rapidTiling", "getRapidTiling", "setRapidTiling", "refineTiling", "getRefineTiling", "setRefineTiling", "tItemType", "getTItemType", "setTItemType", "title", "getTitle", "setTitle", "trace", "Lcom/alibaba/fastjson/JSONObject;", "getTrace", "()Lcom/alibaba/fastjson/JSONObject;", "setTrace", "(Lcom/alibaba/fastjson/JSONObject;)V", "type", "getType", "setType", "hasSelectedItem", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageSearchRapidFilterBean.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageSearchRapidFilterBean.kt\ncom/alibaba/aliexpress/android/search/image/rapid/ImageSearchRapidFilterDTO\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,179:1\n1747#2,3:180\n*S KotlinDebug\n*F\n+ 1 ImageSearchRapidFilterBean.kt\ncom/alibaba/aliexpress/android/search/image/rapid/ImageSearchRapidFilterDTO\n*L\n156#1:180,3\n*E\n"})
public final class ImageSearchRapidFilterDTO implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String attributeId;

    @Nullable
    private List<ImageSearchRapidFilterItemDTO> content;

    @Nullable
    private String existSelectedValue;
    private boolean isExposure;

    @Nullable
    private String multi;

    @Nullable
    private String multiValSep;

    @Nullable
    private String paramName;

    @Nullable
    private String paramType;

    @Nullable
    private String rapidTiling;

    @Nullable
    private String refineTiling;

    @Nullable
    private String tItemType;

    @Nullable
    private String title;

    @Nullable
    private JSONObject trace;

    @Nullable
    private String type;
    private int index = -1;
    private int position = -1;

    @Nullable
    public final String getAttributeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-538113828") ? (String) iSurgeon.surgeon$dispatch("-538113828", new Object[]{this}) : this.attributeId;
    }

    @Nullable
    public final List<ImageSearchRapidFilterItemDTO> getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1690253915") ? (List) iSurgeon.surgeon$dispatch("-1690253915", new Object[]{this}) : this.content;
    }

    @Nullable
    public final String getExistSelectedValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1376649520") ? (String) iSurgeon.surgeon$dispatch("1376649520", new Object[]{this}) : this.existSelectedValue;
    }

    public final int getIndex() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2147105060") ? ((Integer) iSurgeon.surgeon$dispatch("-2147105060", new Object[]{this})).intValue() : this.index;
    }

    @Nullable
    public final String getMulti() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1555574718") ? (String) iSurgeon.surgeon$dispatch("1555574718", new Object[]{this}) : this.multi;
    }

    @Nullable
    public final String getMultiValSep() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1056097947") ? (String) iSurgeon.surgeon$dispatch("1056097947", new Object[]{this}) : this.multiValSep;
    }

    @Nullable
    public final String getParamName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2079420605") ? (String) iSurgeon.surgeon$dispatch("2079420605", new Object[]{this}) : this.paramName;
    }

    @Nullable
    public final String getParamType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-332245012") ? (String) iSurgeon.surgeon$dispatch("-332245012", new Object[]{this}) : this.paramType;
    }

    public final int getPosition() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "361755225") ? ((Integer) iSurgeon.surgeon$dispatch("361755225", new Object[]{this})).intValue() : this.position;
    }

    @Nullable
    public final String getRapidTiling() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1894379508") ? (String) iSurgeon.surgeon$dispatch("-1894379508", new Object[]{this}) : this.rapidTiling;
    }

    @Nullable
    public final String getRefineTiling() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-776763895") ? (String) iSurgeon.surgeon$dispatch("-776763895", new Object[]{this}) : this.refineTiling;
    }

    @Nullable
    public final String getTItemType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2011211526") ? (String) iSurgeon.surgeon$dispatch("2011211526", new Object[]{this}) : this.tItemType;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "351450973") ? (String) iSurgeon.surgeon$dispatch("351450973", new Object[]{this}) : this.title;
    }

    @Nullable
    public final JSONObject getTrace() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2136676534") ? (JSONObject) iSurgeon.surgeon$dispatch("2136676534", new Object[]{this}) : this.trace;
    }

    @Nullable
    public final String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "498192779") ? (String) iSurgeon.surgeon$dispatch("498192779", new Object[]{this}) : this.type;
    }

    public final boolean hasSelectedItem() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1509425249")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1509425249", new Object[]{this})).booleanValue();
        }
        if (!i.a(this.existSelectedValue, "true")) {
            List<ImageSearchRapidFilterItemDTO> list = this.content;
            if (list != null) {
                List<ImageSearchRapidFilterItemDTO> list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        if (((ImageSearchRapidFilterItemDTO) it.next()).isSelect()) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean isExposure() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-456677992") ? ((Boolean) iSurgeon.surgeon$dispatch("-456677992", new Object[]{this})).booleanValue() : this.isExposure;
    }

    public final void setAttributeId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1801610726")) {
            iSurgeon.surgeon$dispatch("-1801610726", new Object[]{this, str});
        } else {
            this.attributeId = str;
        }
    }

    public final void setContent(@Nullable List<ImageSearchRapidFilterItemDTO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1756316833")) {
            iSurgeon.surgeon$dispatch("-1756316833", new Object[]{this, list});
        } else {
            this.content = list;
        }
    }

    public final void setExistSelectedValue(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-315544402")) {
            iSurgeon.surgeon$dispatch("-315544402", new Object[]{this, str});
        } else {
            this.existSelectedValue = str;
        }
    }

    public final void setExposure(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1852296472")) {
            iSurgeon.surgeon$dispatch("1852296472", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isExposure = z10;
        }
    }

    public final void setIndex(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-586724946")) {
            iSurgeon.surgeon$dispatch("-586724946", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.index = i10;
        }
    }

    public final void setMulti(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-825423752")) {
            iSurgeon.surgeon$dispatch("-825423752", new Object[]{this, str});
        } else {
            this.multi = str;
        }
    }

    public final void setMultiValSep(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "374314043")) {
            iSurgeon.surgeon$dispatch("374314043", new Object[]{this, str});
        } else {
            this.multiValSep = str;
        }
    }

    public final void setParamName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1927675559")) {
            iSurgeon.surgeon$dispatch("-1927675559", new Object[]{this, str});
        } else {
            this.paramName = str;
        }
    }

    public final void setParamType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "620101642")) {
            iSurgeon.surgeon$dispatch("620101642", new Object[]{this, str});
        } else {
            this.paramType = str;
        }
    }

    public final void setPosition(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-759707543")) {
            iSurgeon.surgeon$dispatch("-759707543", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.position = i10;
        }
    }

    public final void setRapidTiling(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-896173846")) {
            iSurgeon.surgeon$dispatch("-896173846", new Object[]{this, str});
        } else {
            this.rapidTiling = str;
        }
    }

    public final void setRefineTiling(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2088004085")) {
            iSurgeon.surgeon$dispatch("2088004085", new Object[]{this, str});
        } else {
            this.refineTiling = str;
        }
    }

    public final void setTItemType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "252810288")) {
            iSurgeon.surgeon$dispatch("252810288", new Object[]{this, str});
        } else {
            this.tItemType = str;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "501445817")) {
            iSurgeon.surgeon$dispatch("501445817", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }

    public final void setTrace(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-298553202")) {
            iSurgeon.surgeon$dispatch("-298553202", new Object[]{this, jSONObject});
        } else {
            this.trace = jSONObject;
        }
    }

    public final void setType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2028649805")) {
            iSurgeon.surgeon$dispatch("-2028649805", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }
}
