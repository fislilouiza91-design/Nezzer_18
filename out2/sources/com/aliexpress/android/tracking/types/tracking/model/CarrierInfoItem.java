package com.aliexpress.android.tracking.types.tracking.model;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 %2\u00020\u0001:\u0001%BU\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006&"}, d2 = {"Lcom/aliexpress/android/tracking/types/tracking/model/CarrierInfoItem;", "Ljava/io/Serializable;", "type", InitSecurityBridge.BLANK_STRING, "title", "content", "clickDesc", AEDetailRichTextBannerItem.TYPE_ICON, "clickType", "successDesc", "failDesc", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getClickDesc", "()Ljava/lang/String;", "getClickType", "getContent", "getFailDesc", "getIcon", "getSuccessDesc", "getTitle", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "Companion", "harness-tracking_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class CarrierInfoItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String ACTION_COPY = "1";

    @NotNull
    public static final String ACTION_MAIL = "3";

    @NotNull
    public static final String ACTION_NAV = "4";

    @NotNull
    public static final String ACTION_PHONE = "2";

    @NotNull
    public static final String SHOW_TYPE_BTN = "2";

    @NotNull
    public static final String SHOW_TYPE_DIVIDER = "3";

    @NotNull
    public static final String SHOW_TYPE_TEXT = "1";
    private static final long serialVersionUID = 1;

    @Nullable
    private final String clickDesc;

    @Nullable
    private final String clickType;

    @Nullable
    private final String content;

    @Nullable
    private final String failDesc;

    @Nullable
    private final String icon;

    @Nullable
    private final String successDesc;

    @Nullable
    private final String title;

    @Nullable
    private final String type;

    public CarrierInfoItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this.type = str;
        this.title = str2;
        this.content = str3;
        this.clickDesc = str4;
        this.icon = str5;
        this.clickType = str6;
        this.successDesc = str7;
        this.failDesc = str8;
    }

    public static /* synthetic */ CarrierInfoItem copy$default(CarrierInfoItem carrierInfoItem, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            str = carrierInfoItem.type;
        }
        if ((i & 2) != 0) {
            str2 = carrierInfoItem.title;
        }
        if ((i & 4) != 0) {
            str3 = carrierInfoItem.content;
        }
        if ((i & 8) != 0) {
            str4 = carrierInfoItem.clickDesc;
        }
        if ((i & 16) != 0) {
            str5 = carrierInfoItem.icon;
        }
        if ((i & 32) != 0) {
            str6 = carrierInfoItem.clickType;
        }
        if ((i & 64) != 0) {
            str7 = carrierInfoItem.successDesc;
        }
        if ((i & 128) != 0) {
            str8 = carrierInfoItem.failDesc;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return carrierInfoItem.copy(str, str2, str3, str4, str11, str12, str9, str10);
    }

    @Nullable
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "926233931") ? (String) iSurgeon.surgeon$dispatch("926233931", new Object[]{this}) : this.type;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1137584844") ? (String) iSurgeon.surgeon$dispatch("1137584844", new Object[]{this}) : this.title;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1348935757") ? (String) iSurgeon.surgeon$dispatch("1348935757", new Object[]{this}) : this.content;
    }

    @Nullable
    public final String component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1560286670") ? (String) iSurgeon.surgeon$dispatch("1560286670", new Object[]{this}) : this.clickDesc;
    }

    @Nullable
    public final String component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1771637583") ? (String) iSurgeon.surgeon$dispatch("1771637583", new Object[]{this}) : this.icon;
    }

    @Nullable
    public final String component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1982988496") ? (String) iSurgeon.surgeon$dispatch("1982988496", new Object[]{this}) : this.clickType;
    }

    @Nullable
    public final String component7() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2100627887") ? (String) iSurgeon.surgeon$dispatch("-2100627887", new Object[]{this}) : this.successDesc;
    }

    @Nullable
    public final String component8() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1889276974") ? (String) iSurgeon.surgeon$dispatch("-1889276974", new Object[]{this}) : this.failDesc;
    }

    @NotNull
    public final CarrierInfoItem copy(@Nullable String type, @Nullable String title, @Nullable String content, @Nullable String clickDesc, @Nullable String icon, @Nullable String clickType, @Nullable String successDesc, @Nullable String failDesc) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1298692999") ? (CarrierInfoItem) iSurgeon.surgeon$dispatch("1298692999", new Object[]{this, type, title, content, clickDesc, icon, clickType, successDesc, failDesc}) : new CarrierInfoItem(type, title, content, clickDesc, icon, clickType, successDesc, failDesc);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "193929866")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("193929866", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarrierInfoItem)) {
            return false;
        }
        CarrierInfoItem carrierInfoItem = (CarrierInfoItem) other;
        return i.a(this.type, carrierInfoItem.type) && i.a(this.title, carrierInfoItem.title) && i.a(this.content, carrierInfoItem.content) && i.a(this.clickDesc, carrierInfoItem.clickDesc) && i.a(this.icon, carrierInfoItem.icon) && i.a(this.clickType, carrierInfoItem.clickType) && i.a(this.successDesc, carrierInfoItem.successDesc) && i.a(this.failDesc, carrierInfoItem.failDesc);
    }

    @Nullable
    public final String getClickDesc() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1522061446") ? (String) iSurgeon.surgeon$dispatch("-1522061446", new Object[]{this}) : this.clickDesc;
    }

    @Nullable
    public final String getClickType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1226780253") ? (String) iSurgeon.surgeon$dispatch("-1226780253", new Object[]{this}) : this.clickType;
    }

    @Nullable
    public final String getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1820267834") ? (String) iSurgeon.surgeon$dispatch("1820267834", new Object[]{this}) : this.content;
    }

    @Nullable
    public final String getFailDesc() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1460799588") ? (String) iSurgeon.surgeon$dispatch("1460799588", new Object[]{this}) : this.failDesc;
    }

    @Nullable
    public final String getIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "235697678") ? (String) iSurgeon.surgeon$dispatch("235697678", new Object[]{this}) : this.icon;
    }

    @Nullable
    public final String getSuccessDesc() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1533903733") ? (String) iSurgeon.surgeon$dispatch("1533903733", new Object[]{this}) : this.successDesc;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "362824473") ? (String) iSurgeon.surgeon$dispatch("362824473", new Object[]{this}) : this.title;
    }

    @Nullable
    public final String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1468390991") ? (String) iSurgeon.surgeon$dispatch("1468390991", new Object[]{this}) : this.type;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1110796865")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1110796865", new Object[]{this})).intValue();
        }
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.content;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.clickDesc;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.icon;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.clickType;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.successDesc;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.failDesc;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1466432541")) {
            return (String) iSurgeon.surgeon$dispatch("-1466432541", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CarrierInfoItem(type=");
        sb.append(this.type);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", clickDesc=");
        sb.append(this.clickDesc);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", clickType=");
        sb.append(this.clickType);
        sb.append(", successDesc=");
        sb.append(this.successDesc);
        sb.append(", failDesc=");
        return z0.b(sb, this.failDesc, ')');
    }
}
