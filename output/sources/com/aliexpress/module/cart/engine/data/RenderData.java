package com.aliexpress.module.cart.engine.data;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class RenderData {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final lt.c f29330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final PageConfig f29331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public boolean f29332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public String f29333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f29334e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f29335f = false;

    public static class AddOnItem implements Serializable {

        @Nullable
        public String cartId;

        @Nullable
        public String cartProdIds;

        @Nullable
        public String cateId;

        @Nullable
        public String sellerId;

        private AddOnItem() {
        }
    }

    public static class BizErrorInfo implements Serializable {

        @Nullable
        public String errorCode;

        @Nullable
        public String errorMsg;

        @Nullable
        public String showType;

        private BizErrorInfo() {
        }
    }

    public static final class PageConfig implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public JSONObject buttons;

        @Nullable
        public String cartBusinessScenario;

        @Nullable
        public String cartLinesInfo;

        @Nullable
        public String cartVersion;

        @Nullable
        public String customType;

        @JSONField(name = "differenceProtocolData")
        @Nullable
        public JSONObject differenceProtocolData;

        @Nullable
        public String dropletVersion;
        public boolean fromCache;

        @Nullable
        public JSONObject globalDataToastTip;

        @JSONField(name = "global_price_local_config")
        @Nullable
        public JSONObject global_price_local_config;

        @Nullable
        public String hitDeviceOptimization;

        @JSONField(deserialize = false, serialize = false)
        @NotNull
        private Map<String, Object> localParams = new HashMap();

        @JSONField(name = "newFunctionGuidance")
        @Nullable
        public JSONArray newFunctionGuidance;
        public boolean notBreath;

        @Nullable
        public JSONObject pageData;

        @Nullable
        public PriceLogInfo priceLogInfo;
        public JSONObject rawGlobal;

        @Nullable
        public JSONObject trackInfo;

        @NotNull
        public Map<String, Object> getLocalParams() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1284155812") ? (Map) iSurgeon.surgeon$dispatch("-1284155812", new Object[]{this}) : this.localParams;
        }

        public void setLocalParams(@NotNull Map<String, Object> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "356129458")) {
                iSurgeon.surgeon$dispatch("356129458", new Object[]{this, map});
            } else {
                this.localParams = map;
            }
        }
    }

    public static class PriceLogInfo implements Serializable {

        @Nullable
        public JSONObject cartPriceInfo;
    }

    public RenderData(@NotNull lt.c cVar, @Nullable PageConfig pageConfig) {
        this.f29330a = cVar;
        this.f29331b = pageConfig;
    }

    @Nullable
    public final PageConfig a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "62233871") ? (PageConfig) iSurgeon.surgeon$dispatch("62233871", new Object[]{this}) : this.f29331b;
    }

    @NotNull
    public final lt.c b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1224669090") ? (lt.c) iSurgeon.surgeon$dispatch("-1224669090", new Object[]{this}) : this.f29330a;
    }
}
