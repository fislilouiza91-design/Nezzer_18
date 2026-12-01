package com.aliexpress.android.placeorder.types;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jg\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006%"}, d2 = {"Lcom/aliexpress/android/placeorder/types/AsyncRefreshParams;", "Ljava/io/Serializable;", "params", InitSecurityBridge.BLANK_STRING, "frontComponentDataJsonStr", "paymentComponentData", "paymentOption", "additionalParams", "extraParam", "overrideAsyncCacheId", "contextID", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAdditionalParams", "()Ljava/lang/String;", "getContextID", "getExtraParam", "getFrontComponentDataJsonStr", "getOverrideAsyncCacheId", "getParams", "getPaymentComponentData", "getPaymentOption", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AsyncRefreshParams implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final String additionalParams;

    @Nullable
    private final String contextID;

    @Nullable
    private final String extraParam;

    @Nullable
    private final String frontComponentDataJsonStr;

    @Nullable
    private final String overrideAsyncCacheId;

    @NotNull
    private final String params;

    @Nullable
    private final String paymentComponentData;

    @Nullable
    private final String paymentOption;

    public AsyncRefreshParams(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        i.f(str, "params");
        this.params = str;
        this.frontComponentDataJsonStr = str2;
        this.paymentComponentData = str3;
        this.paymentOption = str4;
        this.additionalParams = str5;
        this.extraParam = str6;
        this.overrideAsyncCacheId = str7;
        this.contextID = str8;
    }

    public static /* synthetic */ AsyncRefreshParams copy$default(AsyncRefreshParams asyncRefreshParams, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            str = asyncRefreshParams.params;
        }
        if ((i & 2) != 0) {
            str2 = asyncRefreshParams.frontComponentDataJsonStr;
        }
        if ((i & 4) != 0) {
            str3 = asyncRefreshParams.paymentComponentData;
        }
        if ((i & 8) != 0) {
            str4 = asyncRefreshParams.paymentOption;
        }
        if ((i & 16) != 0) {
            str5 = asyncRefreshParams.additionalParams;
        }
        if ((i & 32) != 0) {
            str6 = asyncRefreshParams.extraParam;
        }
        if ((i & 64) != 0) {
            str7 = asyncRefreshParams.overrideAsyncCacheId;
        }
        if ((i & 128) != 0) {
            str8 = asyncRefreshParams.contextID;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return asyncRefreshParams.copy(str, str2, str3, str4, str11, str12, str9, str10);
    }

    @NotNull
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-413995005") ? (String) iSurgeon.surgeon$dispatch("-413995005", new Object[]{this}) : this.params;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-202644092") ? (String) iSurgeon.surgeon$dispatch("-202644092", new Object[]{this}) : this.frontComponentDataJsonStr;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "8706821") ? (String) iSurgeon.surgeon$dispatch("8706821", new Object[]{this}) : this.paymentComponentData;
    }

    @Nullable
    public final String component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "220057734") ? (String) iSurgeon.surgeon$dispatch("220057734", new Object[]{this}) : this.paymentOption;
    }

    @Nullable
    public final String component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "431408647") ? (String) iSurgeon.surgeon$dispatch("431408647", new Object[]{this}) : this.additionalParams;
    }

    @Nullable
    public final String component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "642759560") ? (String) iSurgeon.surgeon$dispatch("642759560", new Object[]{this}) : this.extraParam;
    }

    @Nullable
    public final String component7() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "854110473") ? (String) iSurgeon.surgeon$dispatch("854110473", new Object[]{this}) : this.overrideAsyncCacheId;
    }

    @Nullable
    public final String component8() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1065461386") ? (String) iSurgeon.surgeon$dispatch("1065461386", new Object[]{this}) : this.contextID;
    }

    @NotNull
    public final AsyncRefreshParams copy(@NotNull String params, @Nullable String frontComponentDataJsonStr, @Nullable String paymentComponentData, @Nullable String paymentOption, @Nullable String additionalParams, @Nullable String extraParam, @Nullable String overrideAsyncCacheId, @Nullable String contextID) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "387285253")) {
            return (AsyncRefreshParams) iSurgeon.surgeon$dispatch("387285253", new Object[]{this, params, frontComponentDataJsonStr, paymentComponentData, paymentOption, additionalParams, extraParam, overrideAsyncCacheId, contextID});
        }
        i.f(params, "params");
        return new AsyncRefreshParams(params, frontComponentDataJsonStr, paymentComponentData, paymentOption, additionalParams, extraParam, overrideAsyncCacheId, contextID);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1531829550")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1531829550", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AsyncRefreshParams)) {
            return false;
        }
        AsyncRefreshParams asyncRefreshParams = (AsyncRefreshParams) other;
        return i.a(this.params, asyncRefreshParams.params) && i.a(this.frontComponentDataJsonStr, asyncRefreshParams.frontComponentDataJsonStr) && i.a(this.paymentComponentData, asyncRefreshParams.paymentComponentData) && i.a(this.paymentOption, asyncRefreshParams.paymentOption) && i.a(this.additionalParams, asyncRefreshParams.additionalParams) && i.a(this.extraParam, asyncRefreshParams.extraParam) && i.a(this.overrideAsyncCacheId, asyncRefreshParams.overrideAsyncCacheId) && i.a(this.contextID, asyncRefreshParams.contextID);
    }

    @Nullable
    public final String getAdditionalParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1485569686") ? (String) iSurgeon.surgeon$dispatch("-1485569686", new Object[]{this}) : this.additionalParams;
    }

    @Nullable
    public final String getContextID() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1392974717") ? (String) iSurgeon.surgeon$dispatch("-1392974717", new Object[]{this}) : this.contextID;
    }

    @Nullable
    public final String getExtraParam() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "544557242") ? (String) iSurgeon.surgeon$dispatch("544557242", new Object[]{this}) : this.extraParam;
    }

    @Nullable
    public final String getFrontComponentDataJsonStr() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1709481308") ? (String) iSurgeon.surgeon$dispatch("-1709481308", new Object[]{this}) : this.frontComponentDataJsonStr;
    }

    @Nullable
    public final String getOverrideAsyncCacheId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-355576854") ? (String) iSurgeon.surgeon$dispatch("-355576854", new Object[]{this}) : this.overrideAsyncCacheId;
    }

    @NotNull
    public final String getParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1952435811") ? (String) iSurgeon.surgeon$dispatch("1952435811", new Object[]{this}) : this.params;
    }

    @Nullable
    public final String getPaymentComponentData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "8373182") ? (String) iSurgeon.surgeon$dispatch("8373182", new Object[]{this}) : this.paymentComponentData;
    }

    @Nullable
    public final String getPaymentOption() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "343320084") ? (String) iSurgeon.surgeon$dispatch("343320084", new Object[]{this}) : this.paymentOption;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "380762761")) {
            return ((Integer) iSurgeon.surgeon$dispatch("380762761", new Object[]{this})).intValue();
        }
        int iHashCode = this.params.hashCode() * 31;
        String str = this.frontComponentDataJsonStr;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.paymentComponentData;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.paymentOption;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.additionalParams;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.extraParam;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.overrideAsyncCacheId;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.contextID;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "869600411")) {
            return (String) iSurgeon.surgeon$dispatch("869600411", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("AsyncRefreshParams(params=");
        sb.append(this.params);
        sb.append(", frontComponentDataJsonStr=");
        sb.append(this.frontComponentDataJsonStr);
        sb.append(", paymentComponentData=");
        sb.append(this.paymentComponentData);
        sb.append(", paymentOption=");
        sb.append(this.paymentOption);
        sb.append(", additionalParams=");
        sb.append(this.additionalParams);
        sb.append(", extraParam=");
        sb.append(this.extraParam);
        sb.append(", overrideAsyncCacheId=");
        sb.append(this.overrideAsyncCacheId);
        sb.append(", contextID=");
        return z0.b(sb, this.contextID, ')');
    }

    public /* synthetic */ AsyncRefreshParams(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, str3, str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8);
    }
}
