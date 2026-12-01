package com.aliexpress.android.aeaicart.types.summary;

import androidx.recyclerview.widget.c;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.beans.Content;
import com.aliexpress.android.aeaicart.types.beans.Title;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\"\b\u0086\b\u0018\u0000 G2\u00020\u0001:\u0001HBk\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0012\b\u0003\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\b\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0003\u0010\r\u001a\u00020\f\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\b\u0003\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\fHÆ\u0003¢\u0006\u0004\b \u0010\u001dJt\u0010!\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\b\u0003\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\b2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0003\u0010\r\u001a\u00020\f2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\f2\b\b\u0003\u0010\u000f\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b#\u0010\u0017J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0013\"\u0004\b-\u0010.R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010/\u001a\u0004\b0\u0010\u0015\"\u0004\b1\u00102R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u00103\u001a\u0004\b4\u0010\u0017\"\u0004\b5\u00106R,\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u00107\u001a\u0004\b8\u0010\u0019\"\u0004\b9\u0010:R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010;\u001a\u0004\b<\u0010\u001b\"\u0004\b=\u0010>R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010?\u001a\u0004\b@\u0010\u001d\"\u0004\bA\u0010BR$\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010C\u001a\u0004\b\u000e\u0010\u001f\"\u0004\bD\u0010ER\"\u0010\u000f\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010?\u001a\u0004\b\u000f\u0010\u001d\"\u0004\bF\u0010B¨\u0006I"}, d2 = {"Lcom/aliexpress/android/aeaicart/types/summary/SummaryLineItem;", "Ljava/io/Serializable;", "Lcom/aliexpress/android/aeaicart/types/beans/Title;", "title", "Lcom/aliexpress/android/aeaicart/types/beans/Content;", "content", InitSecurityBridge.BLANK_STRING, "type", InitSecurityBridge.BLANK_STRING, "children", "Lcom/alibaba/fastjson/JSONObject;", "subTitle", InitSecurityBridge.BLANK_STRING, "displayTopDivider", "isRightArrow", "isDetailExpand", "<init>", "(Lcom/aliexpress/android/aeaicart/types/beans/Title;Lcom/aliexpress/android/aeaicart/types/beans/Content;Ljava/lang/String;Ljava/util/List;Lcom/alibaba/fastjson/JSONObject;ZLjava/lang/Boolean;Z)V", "component1", "()Lcom/aliexpress/android/aeaicart/types/beans/Title;", "component2", "()Lcom/aliexpress/android/aeaicart/types/beans/Content;", "component3", "()Ljava/lang/String;", "component4", "()Ljava/util/List;", "component5", "()Lcom/alibaba/fastjson/JSONObject;", "component6", "()Z", "component7", "()Ljava/lang/Boolean;", "component8", "copy", "(Lcom/aliexpress/android/aeaicart/types/beans/Title;Lcom/aliexpress/android/aeaicart/types/beans/Content;Ljava/lang/String;Ljava/util/List;Lcom/alibaba/fastjson/JSONObject;ZLjava/lang/Boolean;Z)Lcom/aliexpress/android/aeaicart/types/summary/SummaryLineItem;", "toString", InitSecurityBridge.BLANK_STRING, "hashCode", "()I", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, "equals", "(Ljava/lang/Object;)Z", "Lcom/aliexpress/android/aeaicart/types/beans/Title;", "getTitle", "setTitle", "(Lcom/aliexpress/android/aeaicart/types/beans/Title;)V", "Lcom/aliexpress/android/aeaicart/types/beans/Content;", "getContent", "setContent", "(Lcom/aliexpress/android/aeaicart/types/beans/Content;)V", "Ljava/lang/String;", "getType", "setType", "(Ljava/lang/String;)V", "Ljava/util/List;", "getChildren", "setChildren", "(Ljava/util/List;)V", "Lcom/alibaba/fastjson/JSONObject;", "getSubTitle", "setSubTitle", "(Lcom/alibaba/fastjson/JSONObject;)V", "Z", "getDisplayTopDivider", "setDisplayTopDivider", "(Z)V", "Ljava/lang/Boolean;", "setRightArrow", "(Ljava/lang/Boolean;)V", "setDetailExpand", "Companion", "a", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SummaryLineItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Nullable
    private List<SummaryLineItem> children;

    @Nullable
    private Content content;
    private boolean displayTopDivider;
    private boolean isDetailExpand;

    @Nullable
    private Boolean isRightArrow;

    @Nullable
    private JSONObject subTitle;

    @Nullable
    private Title title;

    @Nullable
    private String type;

    /* JADX INFO: renamed from: com.aliexpress.android.aeaicart.types.summary.SummaryLineItem$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final SummaryLineItem a(@Nullable JSONObject jSONObject) {
            JSONArray jSONArray;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1270982977")) {
                return (SummaryLineItem) iSurgeon.surgeon$dispatch("1270982977", new Object[]{this, jSONObject});
            }
            if (jSONObject == null) {
                return null;
            }
            SummaryLineItem summaryLineItem = new SummaryLineItem(null, null, null, null, null, false, null, false, CommonSearchBar.STROKE_ALPHA_OPAQUE, null);
            if (jSONObject.containsKey("title")) {
                summaryLineItem.setTitle(Title.INSTANCE.a(jSONObject.getJSONObject("title")));
            }
            if (jSONObject.containsKey("content")) {
                summaryLineItem.setContent(Content.INSTANCE.a(jSONObject.getJSONObject("content")));
            }
            summaryLineItem.setDisplayTopDivider(jSONObject.getBooleanValue("displayTopDivider"));
            if (jSONObject.containsKey("subTitle")) {
                summaryLineItem.setSubTitle(jSONObject.getJSONObject("subTitle"));
            }
            summaryLineItem.setType(jSONObject.getString("type"));
            if (jSONObject.containsKey("childs") && (jSONArray = jSONObject.getJSONArray("childs")) != null && (!jSONArray.isEmpty())) {
                summaryLineItem.setChildren(new ArrayList());
                for (Object obj : jSONArray) {
                    SummaryLineItem summaryLineItemA = SummaryLineItem.INSTANCE.a(obj instanceof JSONObject ? (JSONObject) obj : null);
                    List<SummaryLineItem> children = summaryLineItem.getChildren();
                    if (children != null) {
                        children.add(summaryLineItemA);
                    }
                }
            }
            summaryLineItem.setRightArrow(Boolean.valueOf(jSONObject.getBooleanValue("isRightArrow")));
            summaryLineItem.setDetailExpand(jSONObject.getBooleanValue("detailExpand"));
            return summaryLineItem;
        }
    }

    public SummaryLineItem() {
        this(null, null, null, null, null, false, null, false, CommonSearchBar.STROKE_ALPHA_OPAQUE, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SummaryLineItem copy$default(SummaryLineItem summaryLineItem, Title title, Content content, String str, List list, JSONObject jSONObject, boolean z, Boolean bool, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            title = summaryLineItem.title;
        }
        if ((i & 2) != 0) {
            content = summaryLineItem.content;
        }
        if ((i & 4) != 0) {
            str = summaryLineItem.type;
        }
        if ((i & 8) != 0) {
            list = summaryLineItem.children;
        }
        if ((i & 16) != 0) {
            jSONObject = summaryLineItem.subTitle;
        }
        if ((i & 32) != 0) {
            z = summaryLineItem.displayTopDivider;
        }
        if ((i & 64) != 0) {
            bool = summaryLineItem.isRightArrow;
        }
        if ((i & 128) != 0) {
            z2 = summaryLineItem.isDetailExpand;
        }
        Boolean bool2 = bool;
        boolean z3 = z2;
        JSONObject jSONObject2 = jSONObject;
        boolean z4 = z;
        return summaryLineItem.copy(title, content, str, list, jSONObject2, z4, bool2, z3);
    }

    @Nullable
    public final Title component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2127465923") ? (Title) iSurgeon.surgeon$dispatch("2127465923", new Object[]{this}) : this.title;
    }

    @Nullable
    public final Content component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1413372577") ? (Content) iSurgeon.surgeon$dispatch("1413372577", new Object[]{this}) : this.content;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1830601938") ? (String) iSurgeon.surgeon$dispatch("-1830601938", new Object[]{this}) : this.type;
    }

    @Nullable
    public final List<SummaryLineItem> component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1928709654") ? (List) iSurgeon.surgeon$dispatch("1928709654", new Object[]{this}) : this.children;
    }

    @Nullable
    public final JSONObject component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-242735216") ? (JSONObject) iSurgeon.surgeon$dispatch("-242735216", new Object[]{this}) : this.subTitle;
    }

    public final boolean component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1993846995") ? ((Boolean) iSurgeon.surgeon$dispatch("1993846995", new Object[]{this})).booleanValue() : this.displayTopDivider;
    }

    @Nullable
    public final Boolean component7() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-265320661") ? (Boolean) iSurgeon.surgeon$dispatch("-265320661", new Object[]{this}) : this.isRightArrow;
    }

    public final boolean component8() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1993906577") ? ((Boolean) iSurgeon.surgeon$dispatch("1993906577", new Object[]{this})).booleanValue() : this.isDetailExpand;
    }

    @NotNull
    public final SummaryLineItem copy(@JSONField(name = "title") @Nullable Title title, @JSONField(name = "content") @Nullable Content content, @JSONField(name = "type") @Nullable String type, @JSONField(name = "childs") @Nullable List<SummaryLineItem> children, @JSONField(name = "subTitle") @Nullable JSONObject subTitle, @JSONField(name = "displayTopDivider") boolean displayTopDivider, @JSONField(name = "isRightArrow") @Nullable Boolean isRightArrow, @JSONField(deserialize = false, name = "isDetailExpand", serialize = false) boolean isDetailExpand) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "691482543") ? (SummaryLineItem) iSurgeon.surgeon$dispatch("691482543", new Object[]{this, title, content, type, children, subTitle, Boolean.valueOf(displayTopDivider), isRightArrow, Boolean.valueOf(isDetailExpand)}) : new SummaryLineItem(title, content, type, children, subTitle, displayTopDivider, isRightArrow, isDetailExpand);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1800479927")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1800479927", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof SummaryLineItem)) {
            return false;
        }
        SummaryLineItem summaryLineItem = (SummaryLineItem) other;
        return i.a(this.title, summaryLineItem.title) && i.a(this.content, summaryLineItem.content) && i.a(this.type, summaryLineItem.type) && i.a(this.children, summaryLineItem.children) && i.a(this.subTitle, summaryLineItem.subTitle) && this.displayTopDivider == summaryLineItem.displayTopDivider && i.a(this.isRightArrow, summaryLineItem.isRightArrow) && this.isDetailExpand == summaryLineItem.isDetailExpand;
    }

    @Nullable
    public final List<SummaryLineItem> getChildren() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1642525498") ? (List) iSurgeon.surgeon$dispatch("1642525498", new Object[]{this}) : this.children;
    }

    @Nullable
    public final Content getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1438684813") ? (Content) iSurgeon.surgeon$dispatch("-1438684813", new Object[]{this}) : this.content;
    }

    public final boolean getDisplayTopDivider() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2128518436") ? ((Boolean) iSurgeon.surgeon$dispatch("-2128518436", new Object[]{this})).booleanValue() : this.displayTopDivider;
    }

    @Nullable
    public final JSONObject getSubTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1271784948") ? (JSONObject) iSurgeon.surgeon$dispatch("1271784948", new Object[]{this}) : this.subTitle;
    }

    @Nullable
    public final Title getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1029125493") ? (Title) iSurgeon.surgeon$dispatch("1029125493", new Object[]{this}) : this.title;
    }

    @Nullable
    public final String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-526018802") ? (String) iSurgeon.surgeon$dispatch("-526018802", new Object[]{this}) : this.type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v17, types: [int] */
    /* JADX WARN: Type inference failed for: r3v14, types: [int] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v21 */
    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2122022656")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2122022656", new Object[]{this})).intValue();
        }
        Title title = this.title;
        int iHashCode = (title == null ? 0 : title.hashCode()) * 31;
        Content content = this.content;
        int iHashCode2 = (iHashCode + (content == null ? 0 : content.hashCode())) * 31;
        String str = this.type;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<SummaryLineItem> list = this.children;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        JSONObject jSONObject = this.subTitle;
        int iHashCode5 = (iHashCode4 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        boolean z = this.displayTopDivider;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        int i = (iHashCode5 + r3) * 31;
        Boolean bool = this.isRightArrow;
        int iHashCode6 = (i + (bool != null ? bool.hashCode() : 0)) * 31;
        boolean z2 = this.isDetailExpand;
        return iHashCode6 + (z2 ? 1 : z2);
    }

    public final boolean isDetailExpand() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1051536361") ? ((Boolean) iSurgeon.surgeon$dispatch("-1051536361", new Object[]{this})).booleanValue() : this.isDetailExpand;
    }

    @Nullable
    public final Boolean isRightArrow() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1631664462") ? (Boolean) iSurgeon.surgeon$dispatch("1631664462", new Object[]{this}) : this.isRightArrow;
    }

    public final void setChildren(@Nullable List<SummaryLineItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1110862382")) {
            iSurgeon.surgeon$dispatch("-1110862382", new Object[]{this, list});
        } else {
            this.children = list;
        }
    }

    public final void setContent(@Nullable Content content) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1842685709")) {
            iSurgeon.surgeon$dispatch("1842685709", new Object[]{this, content});
        } else {
            this.content = content;
        }
    }

    public final void setDetailExpand(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "575442911")) {
            iSurgeon.surgeon$dispatch("575442911", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.isDetailExpand = z;
        }
    }

    public final void setDisplayTopDivider(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1931369840")) {
            iSurgeon.surgeon$dispatch("1931369840", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.displayTopDivider = z;
        }
    }

    public final void setRightArrow(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2101898150")) {
            iSurgeon.surgeon$dispatch("-2101898150", new Object[]{this, bool});
        } else {
            this.isRightArrow = bool;
        }
    }

    public final void setSubTitle(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "247473576")) {
            iSurgeon.surgeon$dispatch("247473576", new Object[]{this, jSONObject});
        } else {
            this.subTitle = jSONObject;
        }
    }

    public final void setTitle(@Nullable Title title) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "84733869")) {
            iSurgeon.surgeon$dispatch("84733869", new Object[]{this, title});
        } else {
            this.title = title;
        }
    }

    public final void setType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "580529552")) {
            iSurgeon.surgeon$dispatch("580529552", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1131373316")) {
            return (String) iSurgeon.surgeon$dispatch("1131373316", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SummaryLineItem(title=");
        sb.append(this.title);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", children=");
        sb.append(this.children);
        sb.append(", subTitle=");
        sb.append(this.subTitle);
        sb.append(", displayTopDivider=");
        sb.append(this.displayTopDivider);
        sb.append(", isRightArrow=");
        sb.append(this.isRightArrow);
        sb.append(", isDetailExpand=");
        return c.c(sb, this.isDetailExpand, ')');
    }

    public SummaryLineItem(@JSONField(name = "title") @Nullable Title title, @JSONField(name = "content") @Nullable Content content, @JSONField(name = "type") @Nullable String str, @JSONField(name = "childs") @Nullable List<SummaryLineItem> list, @JSONField(name = "subTitle") @Nullable JSONObject jSONObject, @JSONField(name = "displayTopDivider") boolean z, @JSONField(name = "isRightArrow") @Nullable Boolean bool, @JSONField(deserialize = false, name = "isDetailExpand", serialize = false) boolean z2) {
        this.title = title;
        this.content = content;
        this.type = str;
        this.children = list;
        this.subTitle = jSONObject;
        this.displayTopDivider = z;
        this.isRightArrow = bool;
        this.isDetailExpand = z2;
    }

    public /* synthetic */ SummaryLineItem(Title title, Content content, String str, List list, JSONObject jSONObject, boolean z, Boolean bool, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : title, (i & 2) != 0 ? null : content, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : jSONObject, (i & 32) != 0 ? false : z, (i & 64) != 0 ? Boolean.FALSE : bool, (i & 128) != 0 ? false : z2);
    }
}
