package com.aliexpress.android.aeaicart.types.summary;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import d20.c;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u0000 (2\u00020\u0001:\u0001)BG\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0012\b\u0003\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005\u0012\u0012\b\u0003\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u001a\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJP\u0010\u0011\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0012\b\u0003\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00052\u0012\b\u0003\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u001fR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b \u0010\f\"\u0004\b!\u0010\u001fR,\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010%R,\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\"\u001a\u0004\b&\u0010\u000f\"\u0004\b'\u0010%¨\u0006*"}, d2 = {"Lcom/aliexpress/android/aeaicart/types/summary/AfterDiscountPriceInfo;", "Ljava/io/Serializable;", InitSecurityBridge.BLANK_STRING, "title", "tip", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/aeaicart/types/summary/SummaryLineItem;", "summaryLines", "totalLines", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/aliexpress/android/aeaicart/types/summary/AfterDiscountPriceInfo;", "toString", InitSecurityBridge.BLANK_STRING, "hashCode", "()I", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "setTitle", "(Ljava/lang/String;)V", "getTip", "setTip", "Ljava/util/List;", "getSummaryLines", "setSummaryLines", "(Ljava/util/List;)V", "getTotalLines", "setTotalLines", "Companion", "a", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AfterDiscountPriceInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Nullable
    private List<SummaryLineItem> summaryLines;

    @Nullable
    private String tip;

    @Nullable
    private String title;

    @Nullable
    private List<SummaryLineItem> totalLines;

    /* JADX INFO: renamed from: com.aliexpress.android.aeaicart.types.summary.AfterDiscountPriceInfo$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
    }

    public AfterDiscountPriceInfo() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AfterDiscountPriceInfo copy$default(AfterDiscountPriceInfo afterDiscountPriceInfo, String str, String str2, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = afterDiscountPriceInfo.title;
        }
        if ((i & 2) != 0) {
            str2 = afterDiscountPriceInfo.tip;
        }
        if ((i & 4) != 0) {
            list = afterDiscountPriceInfo.summaryLines;
        }
        if ((i & 8) != 0) {
            list2 = afterDiscountPriceInfo.totalLines;
        }
        return afterDiscountPriceInfo.copy(str, str2, list, list2);
    }

    @Nullable
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-934431781") ? (String) iSurgeon.surgeon$dispatch("-934431781", new Object[]{this}) : this.title;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-723080868") ? (String) iSurgeon.surgeon$dispatch("-723080868", new Object[]{this}) : this.tip;
    }

    @Nullable
    public final List<SummaryLineItem> component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1371203524") ? (List) iSurgeon.surgeon$dispatch("1371203524", new Object[]{this}) : this.summaryLines;
    }

    @Nullable
    public final List<SummaryLineItem> component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "526731653") ? (List) iSurgeon.surgeon$dispatch("526731653", new Object[]{this}) : this.totalLines;
    }

    @NotNull
    public final AfterDiscountPriceInfo copy(@JSONField(name = "title") @Nullable String title, @JSONField(name = "tip") @Nullable String tip, @JSONField(name = "summaryLines") @Nullable List<SummaryLineItem> summaryLines, @JSONField(name = "totalLines") @Nullable List<SummaryLineItem> totalLines) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1081625026") ? (AfterDiscountPriceInfo) iSurgeon.surgeon$dispatch("-1081625026", new Object[]{this, title, tip, summaryLines, totalLines}) : new AfterDiscountPriceInfo(title, tip, summaryLines, totalLines);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "93957626")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("93957626", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AfterDiscountPriceInfo)) {
            return false;
        }
        AfterDiscountPriceInfo afterDiscountPriceInfo = (AfterDiscountPriceInfo) other;
        return i.a(this.title, afterDiscountPriceInfo.title) && i.a(this.tip, afterDiscountPriceInfo.tip) && i.a(this.summaryLines, afterDiscountPriceInfo.summaryLines) && i.a(this.totalLines, afterDiscountPriceInfo.totalLines);
    }

    @Nullable
    public final List<SummaryLineItem> getSummaryLines() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2139838245") ? (List) iSurgeon.surgeon$dispatch("2139838245", new Object[]{this}) : this.summaryLines;
    }

    @Nullable
    public final String getTip() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-99373588") ? (String) iSurgeon.surgeon$dispatch("-99373588", new Object[]{this}) : this.tip;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1558652329") ? (String) iSurgeon.surgeon$dispatch("1558652329", new Object[]{this}) : this.title;
    }

    @Nullable
    public final List<SummaryLineItem> getTotalLines() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "67385415") ? (List) iSurgeon.surgeon$dispatch("67385415", new Object[]{this}) : this.totalLines;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1339763279")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1339763279", new Object[]{this})).intValue();
        }
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tip;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<SummaryLineItem> list = this.summaryLines;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<SummaryLineItem> list2 = this.totalLines;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public final void setSummaryLines(@Nullable List<SummaryLineItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "706139463")) {
            iSurgeon.surgeon$dispatch("706139463", new Object[]{this, list});
        } else {
            this.summaryLines = list;
        }
    }

    public final void setTip(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1662033142")) {
            iSurgeon.surgeon$dispatch("-1662033142", new Object[]{this, str});
        } else {
            this.tip = str;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-730017811")) {
            iSurgeon.surgeon$dispatch("-730017811", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }

    public final void setTotalLines(@Nullable List<SummaryLineItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1182800539")) {
            iSurgeon.surgeon$dispatch("-1182800539", new Object[]{this, list});
        } else {
            this.totalLines = list;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-270604685")) {
            return (String) iSurgeon.surgeon$dispatch("-270604685", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("AfterDiscountPriceInfo(title=");
        sb.append(this.title);
        sb.append(", tip=");
        sb.append(this.tip);
        sb.append(", summaryLines=");
        sb.append(this.summaryLines);
        sb.append(", totalLines=");
        return c.a(sb, this.totalLines, ')');
    }

    public AfterDiscountPriceInfo(@JSONField(name = "title") @Nullable String str, @JSONField(name = "tip") @Nullable String str2, @JSONField(name = "summaryLines") @Nullable List<SummaryLineItem> list, @JSONField(name = "totalLines") @Nullable List<SummaryLineItem> list2) {
        this.title = str;
        this.tip = str2;
        this.summaryLines = list;
        this.totalLines = list2;
    }

    public /* synthetic */ AfterDiscountPriceInfo(String str, String str2, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : list2);
    }
}
