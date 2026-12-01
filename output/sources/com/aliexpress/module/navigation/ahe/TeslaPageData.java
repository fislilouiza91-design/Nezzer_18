package com.aliexpress.module.navigation.ahe;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.module.base.tab.repository.model.DataResultParser;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/module/navigation/ahe/TeslaPageData;", "Ljava/io/Serializable;", DataResultParser.KEY_TPP_RESULT, "Lcom/alibaba/fastjson/JSONObject;", "(Lcom/alibaba/fastjson/JSONObject;)V", "getResultValue", "()Lcom/alibaba/fastjson/JSONObject;", "setResultValue", "component1", "copy", "equals", "", CyPrCtPickerV2ResultParams.TYPE_OTHER, "", "hashCode", "", "toString", "", "module-navigation_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class TeslaPageData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private JSONObject resultValue;

    /* JADX WARN: Multi-variable type inference failed */
    public TeslaPageData() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ TeslaPageData copy$default(TeslaPageData teslaPageData, JSONObject jSONObject, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            jSONObject = teslaPageData.resultValue;
        }
        return teslaPageData.copy(jSONObject);
    }

    @Nullable
    public final JSONObject component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1841189079") ? (JSONObject) iSurgeon.surgeon$dispatch("1841189079", new Object[]{this}) : this.resultValue;
    }

    @NotNull
    public final TeslaPageData copy(@Nullable JSONObject resultValue) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2005791603") ? (TeslaPageData) iSurgeon.surgeon$dispatch("2005791603", new Object[]{this, resultValue}) : new TeslaPageData(resultValue);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-304537396")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-304537396", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        return (other instanceof TeslaPageData) && kotlin.jvm.internal.i.a(this.resultValue, ((TeslaPageData) other).resultValue);
    }

    @Nullable
    public final JSONObject getResultValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "663050829") ? (JSONObject) iSurgeon.surgeon$dispatch("663050829", new Object[]{this}) : this.resultValue;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1652042883")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1652042883", new Object[]{this})).intValue();
        }
        JSONObject jSONObject = this.resultValue;
        if (jSONObject == null) {
            return 0;
        }
        return jSONObject.hashCode();
    }

    public final void setResultValue(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2083601111")) {
            iSurgeon.surgeon$dispatch("2083601111", new Object[]{this, jSONObject});
        } else {
            this.resultValue = jSONObject;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "260951521") ? (String) iSurgeon.surgeon$dispatch("260951521", new Object[]{this}) : android.taobao.windvane.webview.c.b(new StringBuilder("TeslaPageData(resultValue="), this.resultValue, ')');
    }

    public TeslaPageData(@Nullable JSONObject jSONObject) {
        this.resultValue = jSONObject;
    }

    public /* synthetic */ TeslaPageData(JSONObject jSONObject, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? null : jSONObject);
    }
}
