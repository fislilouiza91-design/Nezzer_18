package com.aliexpress.android.placeorder.types;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.aliexpresshd.home.ui.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0087\u0001\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006-"}, d2 = {"Lcom/aliexpress/android/placeorder/types/SubmitOrderParams;", "Ljava/io/Serializable;", "galaxyParams", InitSecurityBridge.BLANK_STRING, "collectedData", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "paymentComponentData", "paymentOption", "productJsonString", "submitref", "additionalParams", "ultronParam", "extraParam", "contextID", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAdditionalParams", "()Ljava/lang/String;", "getCollectedData", "()Ljava/util/Map;", "getContextID", "getExtraParam", "getGalaxyParams", "getPaymentComponentData", "getPaymentOption", "getProductJsonString", "getSubmitref", "getUltronParam", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SubmitOrderParams implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final String additionalParams;

    @NotNull
    private final Map<String, Object> collectedData;

    @Nullable
    private final String contextID;

    @Nullable
    private final String extraParam;

    @NotNull
    private final String galaxyParams;

    @Nullable
    private final String paymentComponentData;

    @Nullable
    private final String paymentOption;

    @NotNull
    private final String productJsonString;

    @NotNull
    private final String submitref;

    @Nullable
    private final String ultronParam;

    public SubmitOrderParams(@NotNull String str, @NotNull Map<String, ? extends Object> map, @Nullable String str2, @Nullable String str3, @NotNull String str4, @NotNull String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
        i.f(str, "galaxyParams");
        i.f(map, "collectedData");
        i.f(str4, "productJsonString");
        i.f(str5, "submitref");
        this.galaxyParams = str;
        this.collectedData = map;
        this.paymentComponentData = str2;
        this.paymentOption = str3;
        this.productJsonString = str4;
        this.submitref = str5;
        this.additionalParams = str6;
        this.ultronParam = str7;
        this.extraParam = str8;
        this.contextID = str9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubmitOrderParams copy$default(SubmitOrderParams submitOrderParams, String str, Map map, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, Object obj) {
        if ((i & 1) != 0) {
            str = submitOrderParams.galaxyParams;
        }
        if ((i & 2) != 0) {
            map = submitOrderParams.collectedData;
        }
        if ((i & 4) != 0) {
            str2 = submitOrderParams.paymentComponentData;
        }
        if ((i & 8) != 0) {
            str3 = submitOrderParams.paymentOption;
        }
        if ((i & 16) != 0) {
            str4 = submitOrderParams.productJsonString;
        }
        if ((i & 32) != 0) {
            str5 = submitOrderParams.submitref;
        }
        if ((i & 64) != 0) {
            str6 = submitOrderParams.additionalParams;
        }
        if ((i & 128) != 0) {
            str7 = submitOrderParams.ultronParam;
        }
        if ((i & 256) != 0) {
            str8 = submitOrderParams.extraParam;
        }
        if ((i & 512) != 0) {
            str9 = submitOrderParams.contextID;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str4;
        String str15 = str5;
        return submitOrderParams.copy(str, map, str2, str3, str14, str15, str12, str13, str10, str11);
    }

    @NotNull
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1428085314") ? (String) iSurgeon.surgeon$dispatch("-1428085314", new Object[]{this}) : this.galaxyParams;
    }

    @Nullable
    public final String component10() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2074969192") ? (String) iSurgeon.surgeon$dispatch("2074969192", new Object[]{this}) : this.contextID;
    }

    @NotNull
    public final Map<String, Object> component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1617328138") ? (Map) iSurgeon.surgeon$dispatch("-1617328138", new Object[]{this}) : this.collectedData;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1005383488") ? (String) iSurgeon.surgeon$dispatch("-1005383488", new Object[]{this}) : this.paymentComponentData;
    }

    @Nullable
    public final String component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-794032575") ? (String) iSurgeon.surgeon$dispatch("-794032575", new Object[]{this}) : this.paymentOption;
    }

    @NotNull
    public final String component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-582681662") ? (String) iSurgeon.surgeon$dispatch("-582681662", new Object[]{this}) : this.productJsonString;
    }

    @NotNull
    public final String component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-371330749") ? (String) iSurgeon.surgeon$dispatch("-371330749", new Object[]{this}) : this.submitref;
    }

    @Nullable
    public final String component7() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-159979836") ? (String) iSurgeon.surgeon$dispatch("-159979836", new Object[]{this}) : this.additionalParams;
    }

    @Nullable
    public final String component8() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "51371077") ? (String) iSurgeon.surgeon$dispatch("51371077", new Object[]{this}) : this.ultronParam;
    }

    @Nullable
    public final String component9() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "262721990") ? (String) iSurgeon.surgeon$dispatch("262721990", new Object[]{this}) : this.extraParam;
    }

    @NotNull
    public final SubmitOrderParams copy(@NotNull String galaxyParams, @NotNull Map<String, ? extends Object> collectedData, @Nullable String paymentComponentData, @Nullable String paymentOption, @NotNull String productJsonString, @NotNull String submitref, @Nullable String additionalParams, @Nullable String ultronParam, @Nullable String extraParam, @Nullable String contextID) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-933549106")) {
            return (SubmitOrderParams) iSurgeon.surgeon$dispatch("-933549106", new Object[]{this, galaxyParams, collectedData, paymentComponentData, paymentOption, productJsonString, submitref, additionalParams, ultronParam, extraParam, contextID});
        }
        i.f(galaxyParams, "galaxyParams");
        i.f(collectedData, "collectedData");
        i.f(productJsonString, "productJsonString");
        i.f(submitref, "submitref");
        return new SubmitOrderParams(galaxyParams, collectedData, paymentComponentData, paymentOption, productJsonString, submitref, additionalParams, ultronParam, extraParam, contextID);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "483344119")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("483344119", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubmitOrderParams)) {
            return false;
        }
        SubmitOrderParams submitOrderParams = (SubmitOrderParams) other;
        return i.a(this.galaxyParams, submitOrderParams.galaxyParams) && i.a(this.collectedData, submitOrderParams.collectedData) && i.a(this.paymentComponentData, submitOrderParams.paymentComponentData) && i.a(this.paymentOption, submitOrderParams.paymentOption) && i.a(this.productJsonString, submitOrderParams.productJsonString) && i.a(this.submitref, submitOrderParams.submitref) && i.a(this.additionalParams, submitOrderParams.additionalParams) && i.a(this.ultronParam, submitOrderParams.ultronParam) && i.a(this.extraParam, submitOrderParams.extraParam) && i.a(this.contextID, submitOrderParams.contextID);
    }

    @Nullable
    public final String getAdditionalParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1447621105") ? (String) iSurgeon.surgeon$dispatch("-1447621105", new Object[]{this}) : this.additionalParams;
    }

    @NotNull
    public final Map<String, Object> getCollectedData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2114992082") ? (Map) iSurgeon.surgeon$dispatch("-2114992082", new Object[]{this}) : this.collectedData;
    }

    @Nullable
    public final String getContextID() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-976185474") ? (String) iSurgeon.surgeon$dispatch("-976185474", new Object[]{this}) : this.contextID;
    }

    @Nullable
    public final String getExtraParam() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "580121887") ? (String) iSurgeon.surgeon$dispatch("580121887", new Object[]{this}) : this.extraParam;
    }

    @NotNull
    public final String getGalaxyParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "205073208") ? (String) iSurgeon.surgeon$dispatch("205073208", new Object[]{this}) : this.galaxyParams;
    }

    @Nullable
    public final String getPaymentComponentData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-613288477") ? (String) iSurgeon.surgeon$dispatch("-613288477", new Object[]{this}) : this.paymentComponentData;
    }

    @Nullable
    public final String getPaymentOption() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1007262833") ? (String) iSurgeon.surgeon$dispatch("-1007262833", new Object[]{this}) : this.paymentOption;
    }

    @NotNull
    public final String getProductJsonString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1204950564") ? (String) iSurgeon.surgeon$dispatch("-1204950564", new Object[]{this}) : this.productJsonString;
    }

    @NotNull
    public final String getSubmitref() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "843040623") ? (String) iSurgeon.surgeon$dispatch("843040623", new Object[]{this}) : this.submitref;
    }

    @Nullable
    public final String getUltronParam() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1227287123") ? (String) iSurgeon.surgeon$dispatch("-1227287123", new Object[]{this}) : this.ultronParam;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "588120238")) {
            return ((Integer) iSurgeon.surgeon$dispatch("588120238", new Object[]{this})).intValue();
        }
        int iB = j.b(this.galaxyParams.hashCode() * 31, 31, this.collectedData);
        String str = this.paymentComponentData;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.paymentOption;
        int iA = d1.a(d1.a((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.productJsonString), 31, this.submitref);
        String str3 = this.additionalParams;
        int iHashCode2 = (iA + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ultronParam;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.extraParam;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.contextID;
        return iHashCode4 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1084525290")) {
            return (String) iSurgeon.surgeon$dispatch("-1084525290", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SubmitOrderParams(galaxyParams=");
        sb.append(this.galaxyParams);
        sb.append(", collectedData=");
        sb.append(this.collectedData);
        sb.append(", paymentComponentData=");
        sb.append(this.paymentComponentData);
        sb.append(", paymentOption=");
        sb.append(this.paymentOption);
        sb.append(", productJsonString=");
        sb.append(this.productJsonString);
        sb.append(", submitref=");
        sb.append(this.submitref);
        sb.append(", additionalParams=");
        sb.append(this.additionalParams);
        sb.append(", ultronParam=");
        sb.append(this.ultronParam);
        sb.append(", extraParam=");
        sb.append(this.extraParam);
        sb.append(", contextID=");
        return z0.b(sb, this.contextID, ')');
    }

    public /* synthetic */ SubmitOrderParams(String str, Map map, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, map, str2, str3, str4, str5, str6, str7, (i & 256) != 0 ? null : str8, (i & 512) != 0 ? null : str9);
    }
}
