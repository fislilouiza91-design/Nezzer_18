package com.aliexpress.android.aeaicart.types.summary;

import aa0.z0;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u0000 22\u00020\u0001:\u00013BU\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006\u0012\u0012\b\u0003\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000fJ^\u0010\u0017\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00062\u0012\b\u0003\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000fJ\u0010\u0010\u001a\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0013J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000f\"\u0004\b\"\u0010#R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010 \u001a\u0004\b$\u0010\u000f\"\u0004\b%\u0010#R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010 \u001a\u0004\b&\u0010\u000f\"\u0004\b'\u0010#R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010\u0013\"\u0004\b*\u0010+R,\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010,\u001a\u0004\b-\u0010\u0015\"\u0004\b.\u0010/R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010 \u001a\u0004\b0\u0010\u000f\"\u0004\b1\u0010#¨\u00064"}, d2 = {"Lcom/aliexpress/android/aeaicart/types/summary/SummaryItemInfo;", "Ljava/io/Serializable;", InitSecurityBridge.BLANK_STRING, "title", "tip", "tipBgColor", InitSecurityBridge.BLANK_STRING, "itemNum", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/aeaicart/types/summary/PriceBlockItem;", "priceBlockList", "version", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()I", "component5", "()Ljava/util/List;", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/lang/String;)Lcom/aliexpress/android/aeaicart/types/summary/SummaryItemInfo;", "toString", "hashCode", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "setTitle", "(Ljava/lang/String;)V", "getTip", "setTip", "getTipBgColor", "setTipBgColor", "I", "getItemNum", "setItemNum", "(I)V", "Ljava/util/List;", "getPriceBlockList", "setPriceBlockList", "(Ljava/util/List;)V", "getVersion", "setVersion", "Companion", "a", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SummaryItemInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    private int itemNum;

    @Nullable
    private List<PriceBlockItem> priceBlockList;

    @Nullable
    private String tip;

    @Nullable
    private String tipBgColor;

    @Nullable
    private String title;

    @Nullable
    private String version;

    /* JADX INFO: renamed from: com.aliexpress.android.aeaicart.types.summary.SummaryItemInfo$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final SummaryItemInfo a(@Nullable JSONObject jSONObject) {
            JSONArray jSONArray;
            int iIntValue = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-160778053")) {
                return (SummaryItemInfo) iSurgeon.surgeon$dispatch("-160778053", new Object[]{this, jSONObject});
            }
            if (jSONObject == null) {
                return null;
            }
            try {
                SummaryItemInfo summaryItemInfo = new SummaryItemInfo(null, null, null, 0, null, null, 63, null);
                summaryItemInfo.setTitle(jSONObject.getString("title"));
                summaryItemInfo.setTip(jSONObject.getString("tip"));
                summaryItemInfo.setTipBgColor(jSONObject.getString("tipBgColor"));
                Integer integer = jSONObject.getInteger("itemNum");
                if (integer == null) {
                    integer = jSONObject.getInteger("selectItemNum");
                }
                if (integer != null) {
                    iIntValue = integer.intValue();
                }
                summaryItemInfo.setItemNum(iIntValue);
                summaryItemInfo.setVersion(jSONObject.getString("version"));
                if (jSONObject.containsKey("priceBlockList") && (jSONArray = jSONObject.getJSONArray("priceBlockList")) != null && (!jSONArray.isEmpty())) {
                    summaryItemInfo.setPriceBlockList(new ArrayList());
                    for (Object obj : jSONArray) {
                        PriceBlockItem priceBlockItemA = PriceBlockItem.INSTANCE.a(obj instanceof JSONObject ? (JSONObject) obj : null);
                        List<PriceBlockItem> priceBlockList = summaryItemInfo.getPriceBlockList();
                        if (priceBlockList != null) {
                            priceBlockList.add(priceBlockItemA);
                        }
                    }
                }
                return summaryItemInfo;
            } catch (Throwable th) {
                Object obj2 = Result.constructor-impl(g.a(th));
                return (SummaryItemInfo) (Result.isFailure-impl(obj2) ? null : obj2);
            }
        }
    }

    public SummaryItemInfo() {
        this(null, null, null, 0, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SummaryItemInfo copy$default(SummaryItemInfo summaryItemInfo, String str, String str2, String str3, int i, List list, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = summaryItemInfo.title;
        }
        if ((i2 & 2) != 0) {
            str2 = summaryItemInfo.tip;
        }
        if ((i2 & 4) != 0) {
            str3 = summaryItemInfo.tipBgColor;
        }
        if ((i2 & 8) != 0) {
            i = summaryItemInfo.itemNum;
        }
        if ((i2 & 16) != 0) {
            list = summaryItemInfo.priceBlockList;
        }
        if ((i2 & 32) != 0) {
            str4 = summaryItemInfo.version;
        }
        List list2 = list;
        String str5 = str4;
        return summaryItemInfo.copy(str, str2, str3, i, list2, str5);
    }

    @Nullable
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "410252646") ? (String) iSurgeon.surgeon$dispatch("410252646", new Object[]{this}) : this.title;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "621603559") ? (String) iSurgeon.surgeon$dispatch("621603559", new Object[]{this}) : this.tip;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "832954472") ? (String) iSurgeon.surgeon$dispatch("832954472", new Object[]{this}) : this.tipBgColor;
    }

    public final int component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1542365302") ? ((Integer) iSurgeon.surgeon$dispatch("-1542365302", new Object[]{this})).intValue() : this.itemNum;
    }

    @Nullable
    public final List<PriceBlockItem> component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-731982959") ? (List) iSurgeon.surgeon$dispatch("-731982959", new Object[]{this}) : this.priceBlockList;
    }

    @Nullable
    public final String component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1467007211") ? (String) iSurgeon.surgeon$dispatch("1467007211", new Object[]{this}) : this.version;
    }

    @NotNull
    public final SummaryItemInfo copy(@JSONField(name = "title") @Nullable String title, @JSONField(name = "tip") @Nullable String tip, @JSONField(name = "tipBgColor") @Nullable String tipBgColor, @JSONField(alternateNames = {"itemNum", "selectItemNum"}) int itemNum, @JSONField(name = "priceBlockList") @Nullable List<PriceBlockItem> priceBlockList, @JSONField(name = "version") @Nullable String version) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-45656732") ? (SummaryItemInfo) iSurgeon.surgeon$dispatch("-45656732", new Object[]{this, title, tip, tipBgColor, Integer.valueOf(itemNum), priceBlockList, version}) : new SummaryItemInfo(title, tip, tipBgColor, itemNum, priceBlockList, version);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1997615025")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1997615025", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof SummaryItemInfo)) {
            return false;
        }
        SummaryItemInfo summaryItemInfo = (SummaryItemInfo) other;
        return i.a(this.title, summaryItemInfo.title) && i.a(this.tip, summaryItemInfo.tip) && i.a(this.tipBgColor, summaryItemInfo.tipBgColor) && this.itemNum == summaryItemInfo.itemNum && i.a(this.priceBlockList, summaryItemInfo.priceBlockList) && i.a(this.version, summaryItemInfo.version);
    }

    public final int getItemNum() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1687680668") ? ((Integer) iSurgeon.surgeon$dispatch("-1687680668", new Object[]{this})).intValue() : this.itemNum;
    }

    @Nullable
    public final List<PriceBlockItem> getPriceBlockList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "557521475") ? (List) iSurgeon.surgeon$dispatch("557521475", new Object[]{this}) : this.priceBlockList;
    }

    @Nullable
    public final String getTip() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "387345655") ? (String) iSurgeon.surgeon$dispatch("387345655", new Object[]{this}) : this.tip;
    }

    @Nullable
    public final String getTipBgColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1744621597") ? (String) iSurgeon.surgeon$dispatch("1744621597", new Object[]{this}) : this.tipBgColor;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1144409588") ? (String) iSurgeon.surgeon$dispatch("1144409588", new Object[]{this}) : this.title;
    }

    @Nullable
    public final String getVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-189081548") ? (String) iSurgeon.surgeon$dispatch("-189081548", new Object[]{this}) : this.version;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "225133062")) {
            return ((Integer) iSurgeon.surgeon$dispatch("225133062", new Object[]{this})).intValue();
        }
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tip;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tipBgColor;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.itemNum) * 31;
        List<PriceBlockItem> list = this.priceBlockList;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.version;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setItemNum(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1744767782")) {
            iSurgeon.surgeon$dispatch("1744767782", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.itemNum = i;
        }
    }

    public final void setPriceBlockList(@Nullable List<PriceBlockItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1406724329")) {
            iSurgeon.surgeon$dispatch("1406724329", new Object[]{this, list});
        } else {
            this.priceBlockList = list;
        }
    }

    public final void setTip(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "541361503")) {
            iSurgeon.surgeon$dispatch("541361503", new Object[]{this, str});
        } else {
            this.tip = str;
        }
    }

    public final void setTipBgColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "433778529")) {
            iSurgeon.surgeon$dispatch("433778529", new Object[]{this, str});
        } else {
            this.tipBgColor = str;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-686640894")) {
            iSurgeon.surgeon$dispatch("-686640894", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }

    public final void setVersion(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1112153026")) {
            iSurgeon.surgeon$dispatch("1112153026", new Object[]{this, str});
        } else {
            this.version = str;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-684847426")) {
            return (String) iSurgeon.surgeon$dispatch("-684847426", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SummaryItemInfo(title=");
        sb.append(this.title);
        sb.append(", tip=");
        sb.append(this.tip);
        sb.append(", tipBgColor=");
        sb.append(this.tipBgColor);
        sb.append(", itemNum=");
        sb.append(this.itemNum);
        sb.append(", priceBlockList=");
        sb.append(this.priceBlockList);
        sb.append(", version=");
        return z0.b(sb, this.version, ')');
    }

    public SummaryItemInfo(@JSONField(name = "title") @Nullable String str, @JSONField(name = "tip") @Nullable String str2, @JSONField(name = "tipBgColor") @Nullable String str3, @JSONField(alternateNames = {"itemNum", "selectItemNum"}) int i, @JSONField(name = "priceBlockList") @Nullable List<PriceBlockItem> list, @JSONField(name = "version") @Nullable String str4) {
        this.title = str;
        this.tip = str2;
        this.tipBgColor = str3;
        this.itemNum = i;
        this.priceBlockList = list;
        this.version = str4;
    }

    public /* synthetic */ SummaryItemInfo(String str, String str2, String str3, int i, List list, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? null : list, (i2 & 32) != 0 ? null : str4);
    }
}
