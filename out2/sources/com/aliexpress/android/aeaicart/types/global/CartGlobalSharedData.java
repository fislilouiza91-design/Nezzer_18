package com.aliexpress.android.aeaicart.types.global;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR(\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/aliexpress/android/aeaicart/types/global/CartGlobalSharedData;", "Ljava/io/Serializable;", "()V", "addOnInfo", "Lcom/alibaba/fastjson/JSONObject;", "getAddOnInfo", "()Lcom/alibaba/fastjson/JSONObject;", "setAddOnInfo", "(Lcom/alibaba/fastjson/JSONObject;)V", "defaultCartItemCount", InitSecurityBridge.BLANK_STRING, "getDefaultCartItemCount", "()I", "setDefaultCartItemCount", "(I)V", "esMartData", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "getEsMartData", "()Ljava/util/Map;", "setEsMartData", "(Ljava/util/Map;)V", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CartGlobalSharedData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private JSONObject addOnInfo;
    private int defaultCartItemCount;

    @Nullable
    private Map<String, String> esMartData;

    @Nullable
    public final JSONObject getAddOnInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1382768056") ? (JSONObject) iSurgeon.surgeon$dispatch("1382768056", new Object[]{this}) : this.addOnInfo;
    }

    public final int getDefaultCartItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2141940196") ? ((Integer) iSurgeon.surgeon$dispatch("-2141940196", new Object[]{this})).intValue() : this.defaultCartItemCount;
    }

    @Nullable
    public final Map<String, String> getEsMartData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-916317429") ? (Map) iSurgeon.surgeon$dispatch("-916317429", new Object[]{this}) : this.esMartData;
    }

    public final void setAddOnInfo(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "261583308")) {
            iSurgeon.surgeon$dispatch("261583308", new Object[]{this, jSONObject});
        } else {
            this.addOnInfo = jSONObject;
        }
    }

    public final void setDefaultCartItemCount(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "973826822")) {
            iSurgeon.surgeon$dispatch("973826822", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.defaultCartItemCount = i;
        }
    }

    public final void setEsMartData(@Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1435259003")) {
            iSurgeon.surgeon$dispatch("1435259003", new Object[]{this, map});
        } else {
            this.esMartData = map;
        }
    }
}
