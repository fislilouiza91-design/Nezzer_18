package com.aliexpress.android.moduleaisku.repo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R(\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/android/moduleaisku/repo/AISkuLinkParamsStub;", "Ljava/io/Serializable;", "()V", "levelOneExtF", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "getLevelOneExtF", "()Ljava/util/Map;", "setLevelOneExtF", "(Ljava/util/Map;)V", "pdp_ext_f", "getPdp_ext_f", "()Ljava/lang/String;", "setPdp_ext_f", "(Ljava/lang/String;)V", "productId", "getProductId", "setProductId", "sourceType", "getSourceType", "setSourceType", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuLinkParamsStub implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private Map<String, String> levelOneExtF = new LinkedHashMap();

    @Nullable
    private String pdp_ext_f;

    @Nullable
    private String productId;

    @Nullable
    private String sourceType;

    @NotNull
    public final Map<String, String> getLevelOneExtF() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-393974888") ? (Map) iSurgeon.surgeon$dispatch("-393974888", new Object[]{this}) : this.levelOneExtF;
    }

    @Nullable
    public final String getPdp_ext_f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1121141883") ? (String) iSurgeon.surgeon$dispatch("-1121141883", new Object[]{this}) : this.pdp_ext_f;
    }

    @Nullable
    public final String getProductId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1497574230") ? (String) iSurgeon.surgeon$dispatch("-1497574230", new Object[]{this}) : this.productId;
    }

    @Nullable
    public final String getSourceType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2099882901") ? (String) iSurgeon.surgeon$dispatch("-2099882901", new Object[]{this}) : this.sourceType;
    }

    public final void setLevelOneExtF(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "99057294")) {
            iSurgeon.surgeon$dispatch("99057294", new Object[]{this, map});
        } else {
            i.f(map, "<set-?>");
            this.levelOneExtF = map;
        }
    }

    public final void setPdp_ext_f(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1934102417")) {
            iSurgeon.surgeon$dispatch("1934102417", new Object[]{this, str});
        } else {
            this.pdp_ext_f = str;
        }
    }

    public final void setProductId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1145365748")) {
            iSurgeon.surgeon$dispatch("-1145365748", new Object[]{this, str});
        } else {
            this.productId = str;
        }
    }

    public final void setSourceType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1513223379")) {
            iSurgeon.surgeon$dispatch("1513223379", new Object[]{this, str});
        } else {
            this.sourceType = str;
        }
    }
}
