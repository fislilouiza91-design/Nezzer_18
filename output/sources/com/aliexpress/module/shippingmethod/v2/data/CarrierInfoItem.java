package com.aliexpress.module.shippingmethod.v2.data;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u0000 *2\u00020\u0001:\u0001+BW\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJp\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b$\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b%\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b&\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b'\u0010\u000eR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b(\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b)\u0010\u000e¨\u0006,"}, d2 = {"Lcom/aliexpress/module/shippingmethod/v2/data/CarrierInfoItem;", "Ljava/io/Serializable;", "", "type", "title", "content", "clickDesc", "icon", "clickType", "successDesc", "failDesc", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/aliexpress/module/shippingmethod/v2/data/CarrierInfoItem;", "toString", "", "hashCode", "()I", "", CyPrCtPickerV2ResultParams.TYPE_OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getType", "getTitle", "getContent", "getClickDesc", "getIcon", "getClickType", "getSuccessDesc", "getFailDesc", "Companion", "a", "module-shipping-method_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class CarrierInfoItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    private static final String ACTION_COPY = "1";

    @NotNull
    private static final String ACTION_MAIL = "3";

    @NotNull
    private static final String ACTION_NAV = "4";

    @NotNull
    private static final String ACTION_PHONE = "2";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private static final String SHOW_TYPE_BTN = "2";

    @NotNull
    private static final String SHOW_TYPE_DIVIDER = "3";

    @NotNull
    private static final String SHOW_TYPE_TEXT = "1";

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

    /* JADX INFO: renamed from: com.aliexpress.module.shippingmethod.v2.data.CarrierInfoItem$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1251607641") ? (String) iSurgeon.surgeon$dispatch("-1251607641", new Object[]{this}) : CarrierInfoItem.ACTION_COPY;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "760388841") ? (String) iSurgeon.surgeon$dispatch("760388841", new Object[]{this}) : CarrierInfoItem.ACTION_MAIL;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1915295623") ? (String) iSurgeon.surgeon$dispatch("1915295623", new Object[]{this}) : CarrierInfoItem.ACTION_NAV;
        }

        @NotNull
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1966607854") ? (String) iSurgeon.surgeon$dispatch("-1966607854", new Object[]{this}) : CarrierInfoItem.ACTION_PHONE;
        }

        @NotNull
        public final String e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1298673790") ? (String) iSurgeon.surgeon$dispatch("-1298673790", new Object[]{this}) : CarrierInfoItem.SHOW_TYPE_BTN;
        }

        @NotNull
        public final String f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-595954113") ? (String) iSurgeon.surgeon$dispatch("-595954113", new Object[]{this}) : CarrierInfoItem.SHOW_TYPE_DIVIDER;
        }
    }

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

    public static /* synthetic */ CarrierInfoItem copy$default(CarrierInfoItem carrierInfoItem, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = carrierInfoItem.type;
        }
        if ((i12 & 2) != 0) {
            str2 = carrierInfoItem.title;
        }
        if ((i12 & 4) != 0) {
            str3 = carrierInfoItem.content;
        }
        if ((i12 & 8) != 0) {
            str4 = carrierInfoItem.clickDesc;
        }
        if ((i12 & 16) != 0) {
            str5 = carrierInfoItem.icon;
        }
        if ((i12 & 32) != 0) {
            str6 = carrierInfoItem.clickType;
        }
        if ((i12 & 64) != 0) {
            str7 = carrierInfoItem.successDesc;
        }
        if ((i12 & 128) != 0) {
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
        return InstrumentAPI.support(iSurgeon, "-1028954581") ? (String) iSurgeon.surgeon$dispatch("-1028954581", new Object[]{this}) : this.type;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-817603668") ? (String) iSurgeon.surgeon$dispatch("-817603668", new Object[]{this}) : this.title;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-606252755") ? (String) iSurgeon.surgeon$dispatch("-606252755", new Object[]{this}) : this.content;
    }

    @Nullable
    public final String component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-394901842") ? (String) iSurgeon.surgeon$dispatch("-394901842", new Object[]{this}) : this.clickDesc;
    }

    @Nullable
    public final String component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-183550929") ? (String) iSurgeon.surgeon$dispatch("-183550929", new Object[]{this}) : this.icon;
    }

    @Nullable
    public final String component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "27799984") ? (String) iSurgeon.surgeon$dispatch("27799984", new Object[]{this}) : this.clickType;
    }

    @Nullable
    public final String component7() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "239150897") ? (String) iSurgeon.surgeon$dispatch("239150897", new Object[]{this}) : this.successDesc;
    }

    @Nullable
    public final String component8() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "450501810") ? (String) iSurgeon.surgeon$dispatch("450501810", new Object[]{this}) : this.failDesc;
    }

    @NotNull
    public final CarrierInfoItem copy(@Nullable String type, @Nullable String title, @Nullable String content, @Nullable String clickDesc, @Nullable String icon, @Nullable String clickType, @Nullable String successDesc, @Nullable String failDesc) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1481305594") ? (CarrierInfoItem) iSurgeon.surgeon$dispatch("-1481305594", new Object[]{this, type, title, content, clickDesc, icon, clickType, successDesc, failDesc}) : new CarrierInfoItem(type, title, content, clickDesc, icon, clickType, successDesc, failDesc);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1731093078")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1731093078", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarrierInfoItem)) {
            return false;
        }
        CarrierInfoItem carrierInfoItem = (CarrierInfoItem) other;
        return kotlin.jvm.internal.i.a(this.type, carrierInfoItem.type) && kotlin.jvm.internal.i.a(this.title, carrierInfoItem.title) && kotlin.jvm.internal.i.a(this.content, carrierInfoItem.content) && kotlin.jvm.internal.i.a(this.clickDesc, carrierInfoItem.clickDesc) && kotlin.jvm.internal.i.a(this.icon, carrierInfoItem.icon) && kotlin.jvm.internal.i.a(this.clickType, carrierInfoItem.clickType) && kotlin.jvm.internal.i.a(this.successDesc, carrierInfoItem.successDesc) && kotlin.jvm.internal.i.a(this.failDesc, carrierInfoItem.failDesc);
    }

    @Nullable
    public final String getClickDesc() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "737454170") ? (String) iSurgeon.surgeon$dispatch("737454170", new Object[]{this}) : this.clickDesc;
    }

    @Nullable
    public final String getClickType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1032735363") ? (String) iSurgeon.surgeon$dispatch("1032735363", new Object[]{this}) : this.clickType;
    }

    @Nullable
    public final String getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-134920678") ? (String) iSurgeon.surgeon$dispatch("-134920678", new Object[]{this}) : this.content;
    }

    @Nullable
    public final String getFailDesc() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "979497860") ? (String) iSurgeon.surgeon$dispatch("979497860", new Object[]{this}) : this.failDesc;
    }

    @Nullable
    public final String getIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1689325266") ? (String) iSurgeon.surgeon$dispatch("-1689325266", new Object[]{this}) : this.icon;
    }

    @Nullable
    public final String getSuccessDesc() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-325041067") ? (String) iSurgeon.surgeon$dispatch("-325041067", new Object[]{this}) : this.successDesc;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "816655353") ? (String) iSurgeon.surgeon$dispatch("816655353", new Object[]{this}) : this.title;
    }

    @Nullable
    public final String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-456631953") ? (String) iSurgeon.surgeon$dispatch("-456631953", new Object[]{this}) : this.type;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-586013343")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-586013343", new Object[]{this})).intValue();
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
        if (InstrumentAPI.support(iSurgeon, "-1012601661")) {
            return (String) iSurgeon.surgeon$dispatch("-1012601661", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("CarrierInfoItem(type=");
        sb2.append(this.type);
        sb2.append(", title=");
        sb2.append(this.title);
        sb2.append(", content=");
        sb2.append(this.content);
        sb2.append(", clickDesc=");
        sb2.append(this.clickDesc);
        sb2.append(", icon=");
        sb2.append(this.icon);
        sb2.append(", clickType=");
        sb2.append(this.clickType);
        sb2.append(", successDesc=");
        sb2.append(this.successDesc);
        sb2.append(", failDesc=");
        return z0.b(sb2, this.failDesc, ')');
    }
}
