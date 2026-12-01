package com.aliexpress.android.aeaicart.viewmodel.parser;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u0000 S2\u00020\u0001:\u0002TUB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001d\u0010\b\"\u0004\b\u001e\u0010\nR$\u0010\u001f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b \u0010\b\"\u0004\b!\u0010\nR$\u0010\"\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\r\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010\u0011R$\u0010%\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\r\u001a\u0004\b&\u0010\u000f\"\u0004\b'\u0010\u0011R$\u0010(\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\r\u001a\u0004\b)\u0010\u000f\"\u0004\b*\u0010\u0011R$\u0010+\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010\r\u001a\u0004\b,\u0010\u000f\"\u0004\b-\u0010\u0011R$\u0010.\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0006\u001a\u0004\b/\u0010\b\"\u0004\b0\u0010\nR$\u00101\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010\u0006\u001a\u0004\b2\u0010\b\"\u0004\b3\u0010\nR$\u00104\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010\u0006\u001a\u0004\b5\u0010\b\"\u0004\b6\u0010\nR$\u00108\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R.\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020?0>8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010G\u001a\u00020F8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010M\u001a\u00020F8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010H\u001a\u0004\bN\u0010J\"\u0004\bO\u0010LR$\u0010P\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bP\u0010\u0006\u001a\u0004\bQ\u0010\b\"\u0004\bR\u0010\n¨\u0006V"}, d2 = {"Lcom/aliexpress/android/aeaicart/viewmodel/parser/PageConfig;", "Ljava/io/Serializable;", "<init>", "()V", "Lcom/alibaba/fastjson/JSONObject;", "buttons", "Lcom/alibaba/fastjson/JSONObject;", "getButtons", "()Lcom/alibaba/fastjson/JSONObject;", "setButtons", "(Lcom/alibaba/fastjson/JSONObject;)V", InitSecurityBridge.BLANK_STRING, "customType", "Ljava/lang/String;", "getCustomType", "()Ljava/lang/String;", "setCustomType", "(Ljava/lang/String;)V", "cartLinesInfo", "getCartLinesInfo", "setCartLinesInfo", "Lcom/aliexpress/android/aeaicart/viewmodel/parser/PageConfig$PriceLogInfo;", "priceLogInfo", "Lcom/aliexpress/android/aeaicart/viewmodel/parser/PageConfig$PriceLogInfo;", "getPriceLogInfo", "()Lcom/aliexpress/android/aeaicart/viewmodel/parser/PageConfig$PriceLogInfo;", "setPriceLogInfo", "(Lcom/aliexpress/android/aeaicart/viewmodel/parser/PageConfig$PriceLogInfo;)V", "globalDataToastTip", "getGlobalDataToastTip", "setGlobalDataToastTip", "trackInfo", "getTrackInfo", "setTrackInfo", "cartVersion", "getCartVersion", "setCartVersion", "dropletVersion", "getDropletVersion", "setDropletVersion", "cartBusinessScenario", "getCartBusinessScenario", "setCartBusinessScenario", "hitDeviceOptimization", "getHitDeviceOptimization", "setHitDeviceOptimization", "global_price_local_config", "getGlobal_price_local_config", "setGlobal_price_local_config", "differenceProtocolData", "getDifferenceProtocolData", "setDifferenceProtocolData", "pageData", "getPageData", "setPageData", "Lcom/alibaba/fastjson/JSONArray;", "newFunctionGuidance", "Lcom/alibaba/fastjson/JSONArray;", "getNewFunctionGuidance", "()Lcom/alibaba/fastjson/JSONArray;", "setNewFunctionGuidance", "(Lcom/alibaba/fastjson/JSONArray;)V", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "localParams", "Ljava/util/Map;", "getLocalParams", "()Ljava/util/Map;", "setLocalParams", "(Ljava/util/Map;)V", InitSecurityBridge.BLANK_STRING, "notBreath", "Z", "getNotBreath", "()Z", "setNotBreath", "(Z)V", "fromCache", "getFromCache", "setFromCache", "rawGlobal", "getRawGlobal", "setRawGlobal", "Companion", "a", "PriceLogInfo", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PageConfig implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1;

    @Nullable
    private JSONObject buttons;

    @Nullable
    private String cartBusinessScenario;

    @Nullable
    private String cartLinesInfo;

    @Nullable
    private String cartVersion;

    @Nullable
    private String customType;

    @JSONField(name = "differenceProtocolData")
    @Nullable
    private JSONObject differenceProtocolData;

    @Nullable
    private String dropletVersion;
    private boolean fromCache;

    @Nullable
    private JSONObject globalDataToastTip;

    @JSONField(name = "global_price_local_config")
    @Nullable
    private JSONObject global_price_local_config;

    @Nullable
    private String hitDeviceOptimization;

    @JSONField(deserialize = false, serialize = false)
    @NotNull
    private Map<String, Object> localParams = new HashMap();

    @JSONField(name = "newFunctionGuidance")
    @Nullable
    private JSONArray newFunctionGuidance;
    private boolean notBreath;

    @Nullable
    private JSONObject pageData;

    @Nullable
    private PriceLogInfo priceLogInfo;

    @JSONField(deserialize = false, serialize = false)
    @Nullable
    private JSONObject rawGlobal;

    @Nullable
    private JSONObject trackInfo;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/aliexpress/android/aeaicart/viewmodel/parser/PageConfig$PriceLogInfo;", "Ljava/io/Serializable;", "<init>", "()V", "Lcom/alibaba/fastjson/JSONObject;", "cartPriceInfo", "Lcom/alibaba/fastjson/JSONObject;", "getCartPriceInfo", "()Lcom/alibaba/fastjson/JSONObject;", "setCartPriceInfo", "(Lcom/alibaba/fastjson/JSONObject;)V", "Companion", "a", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class PriceLogInfo implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = 1;

        @Nullable
        private JSONObject cartPriceInfo;

        @Nullable
        public final JSONObject getCartPriceInfo() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "20938392") ? (JSONObject) iSurgeon.surgeon$dispatch("20938392", new Object[]{this}) : this.cartPriceInfo;
        }

        public final void setCartPriceInfo(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1410395412")) {
                iSurgeon.surgeon$dispatch("-1410395412", new Object[]{this, jSONObject});
            } else {
                this.cartPriceInfo = jSONObject;
            }
        }
    }

    @Nullable
    public final JSONObject getButtons() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1183134633") ? (JSONObject) iSurgeon.surgeon$dispatch("-1183134633", new Object[]{this}) : this.buttons;
    }

    @Nullable
    public final String getCartBusinessScenario() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1127391714") ? (String) iSurgeon.surgeon$dispatch("-1127391714", new Object[]{this}) : this.cartBusinessScenario;
    }

    @Nullable
    public final String getCartLinesInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2131318293") ? (String) iSurgeon.surgeon$dispatch("2131318293", new Object[]{this}) : this.cartLinesInfo;
    }

    @Nullable
    public final String getCartVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1985205664") ? (String) iSurgeon.surgeon$dispatch("-1985205664", new Object[]{this}) : this.cartVersion;
    }

    @Nullable
    public final String getCustomType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "104577529") ? (String) iSurgeon.surgeon$dispatch("104577529", new Object[]{this}) : this.customType;
    }

    @Nullable
    public final JSONObject getDifferenceProtocolData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-894565709") ? (JSONObject) iSurgeon.surgeon$dispatch("-894565709", new Object[]{this}) : this.differenceProtocolData;
    }

    @Nullable
    public final String getDropletVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2076747290") ? (String) iSurgeon.surgeon$dispatch("2076747290", new Object[]{this}) : this.dropletVersion;
    }

    public final boolean getFromCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "169133732") ? ((Boolean) iSurgeon.surgeon$dispatch("169133732", new Object[]{this})).booleanValue() : this.fromCache;
    }

    @Nullable
    public final JSONObject getGlobalDataToastTip() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1574056911") ? (JSONObject) iSurgeon.surgeon$dispatch("-1574056911", new Object[]{this}) : this.globalDataToastTip;
    }

    @Nullable
    public final JSONObject getGlobal_price_local_config() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "561523664") ? (JSONObject) iSurgeon.surgeon$dispatch("561523664", new Object[]{this}) : this.global_price_local_config;
    }

    @Nullable
    public final String getHitDeviceOptimization() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1181076130") ? (String) iSurgeon.surgeon$dispatch("-1181076130", new Object[]{this}) : this.hitDeviceOptimization;
    }

    @NotNull
    public final Map<String, Object> getLocalParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1473996196") ? (Map) iSurgeon.surgeon$dispatch("-1473996196", new Object[]{this}) : this.localParams;
    }

    @Nullable
    public final JSONArray getNewFunctionGuidance() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1206093706") ? (JSONArray) iSurgeon.surgeon$dispatch("-1206093706", new Object[]{this}) : this.newFunctionGuidance;
    }

    public final boolean getNotBreath() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1242913193") ? ((Boolean) iSurgeon.surgeon$dispatch("1242913193", new Object[]{this})).booleanValue() : this.notBreath;
    }

    @Nullable
    public final JSONObject getPageData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2008686745") ? (JSONObject) iSurgeon.surgeon$dispatch("2008686745", new Object[]{this}) : this.pageData;
    }

    @Nullable
    public final PriceLogInfo getPriceLogInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-939572975") ? (PriceLogInfo) iSurgeon.surgeon$dispatch("-939572975", new Object[]{this}) : this.priceLogInfo;
    }

    @Nullable
    public final JSONObject getRawGlobal() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1369764627") ? (JSONObject) iSurgeon.surgeon$dispatch("-1369764627", new Object[]{this}) : this.rawGlobal;
    }

    @Nullable
    public final JSONObject getTrackInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1308613503") ? (JSONObject) iSurgeon.surgeon$dispatch("1308613503", new Object[]{this}) : this.trackInfo;
    }

    public final void setButtons(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2037324787")) {
            iSurgeon.surgeon$dispatch("-2037324787", new Object[]{this, jSONObject});
        } else {
            this.buttons = jSONObject;
        }
    }

    public final void setCartBusinessScenario(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1531715456")) {
            iSurgeon.surgeon$dispatch("-1531715456", new Object[]{this, str});
        } else {
            this.cartBusinessScenario = str;
        }
    }

    public final void setCartLinesInfo(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-222306047")) {
            iSurgeon.surgeon$dispatch("-222306047", new Object[]{this, str});
        } else {
            this.cartLinesInfo = str;
        }
    }

    public final void setCartVersion(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "583182614")) {
            iSurgeon.surgeon$dispatch("583182614", new Object[]{this, str});
        } else {
            this.cartVersion = str;
        }
    }

    public final void setCustomType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1132019973")) {
            iSurgeon.surgeon$dispatch("1132019973", new Object[]{this, str});
        } else {
            this.customType = str;
        }
    }

    public final void setDifferenceProtocolData(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1481810999")) {
            iSurgeon.surgeon$dispatch("-1481810999", new Object[]{this, jSONObject});
        } else {
            this.differenceProtocolData = jSONObject;
        }
    }

    public final void setDropletVersion(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "837549828")) {
            iSurgeon.surgeon$dispatch("837549828", new Object[]{this, str});
        } else {
            this.dropletVersion = str;
        }
    }

    public final void setFromCache(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-883218776")) {
            iSurgeon.surgeon$dispatch("-883218776", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.fromCache = z;
        }
    }

    public final void setGlobalDataToastTip(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-980178933")) {
            iSurgeon.surgeon$dispatch("-980178933", new Object[]{this, jSONObject});
        } else {
            this.globalDataToastTip = jSONObject;
        }
    }

    public final void setGlobal_price_local_config(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1496383156")) {
            iSurgeon.surgeon$dispatch("1496383156", new Object[]{this, jSONObject});
        } else {
            this.global_price_local_config = jSONObject;
        }
    }

    public final void setHitDeviceOptimization(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1576410840")) {
            iSurgeon.surgeon$dispatch("1576410840", new Object[]{this, str});
        } else {
            this.hitDeviceOptimization = str;
        }
    }

    public final void setLocalParams(@NotNull Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1233955150")) {
            iSurgeon.surgeon$dispatch("-1233955150", new Object[]{this, map});
        } else {
            i.f(map, "<set-?>");
            this.localParams = map;
        }
    }

    public final void setNewFunctionGuidance(@Nullable JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "339521020")) {
            iSurgeon.surgeon$dispatch("339521020", new Object[]{this, jSONArray});
        } else {
            this.newFunctionGuidance = jSONArray;
        }
    }

    public final void setNotBreath(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1955793853")) {
            iSurgeon.surgeon$dispatch("-1955793853", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.notBreath = z;
        }
    }

    public final void setPageData(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1616592803")) {
            iSurgeon.surgeon$dispatch("1616592803", new Object[]{this, jSONObject});
        } else {
            this.pageData = jSONObject;
        }
    }

    public final void setPriceLogInfo(@Nullable PriceLogInfo priceLogInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1240950175")) {
            iSurgeon.surgeon$dispatch("-1240950175", new Object[]{this, priceLogInfo});
        } else {
            this.priceLogInfo = priceLogInfo;
        }
    }

    public final void setRawGlobal(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "832416055")) {
            iSurgeon.surgeon$dispatch("832416055", new Object[]{this, jSONObject});
        } else {
            this.rawGlobal = jSONObject;
        }
    }

    public final void setTrackInfo(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2037207835")) {
            iSurgeon.surgeon$dispatch("-2037207835", new Object[]{this, jSONObject});
        } else {
            this.trackInfo = jSONObject;
        }
    }
}
