package com.aliexpress.android.moduleaisku.data.model;

import androidx.recyclerview.widget.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\u0006\u0010\u0015\u001a\u00020\u0006J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/aliexpress/android/moduleaisku/data/model/AISkuCustomParam;", InitSecurityBridge.BLANK_STRING, "productId", InitSecurityBridge.BLANK_STRING, "_img_ut_floor_type", "doMeasure", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;Ljava/lang/String;Z)V", "get_img_ut_floor_type", "()Ljava/lang/String;", "getDoMeasure", "()Z", "getProductId", "component1", "component2", "component3", "copy", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, "hashCode", InitSecurityBridge.BLANK_STRING, "measureNoWVListener", "toString", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AISkuCustomParam {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final String _img_ut_floor_type;
    private final boolean doMeasure;

    @Nullable
    private final String productId;

    public AISkuCustomParam(@Nullable String str, @Nullable String str2, boolean z) {
        this.productId = str;
        this._img_ut_floor_type = str2;
        this.doMeasure = z;
    }

    public static /* synthetic */ AISkuCustomParam copy$default(AISkuCustomParam aISkuCustomParam, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aISkuCustomParam.productId;
        }
        if ((i & 2) != 0) {
            str2 = aISkuCustomParam._img_ut_floor_type;
        }
        if ((i & 4) != 0) {
            z = aISkuCustomParam.doMeasure;
        }
        return aISkuCustomParam.copy(str, str2, z);
    }

    @Nullable
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1705912013") ? (String) iSurgeon.surgeon$dispatch("1705912013", new Object[]{this}) : this.productId;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1917262926") ? (String) iSurgeon.surgeon$dispatch("1917262926", new Object[]{this}) : this._img_ut_floor_type;
    }

    public final boolean component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1577843979") ? ((Boolean) iSurgeon.surgeon$dispatch("-1577843979", new Object[]{this})).booleanValue() : this.doMeasure;
    }

    @NotNull
    public final AISkuCustomParam copy(@Nullable String productId, @Nullable String _img_ut_floor_type, boolean doMeasure) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "256037626") ? (AISkuCustomParam) iSurgeon.surgeon$dispatch("256037626", new Object[]{this, productId, _img_ut_floor_type, Boolean.valueOf(doMeasure)}) : new AISkuCustomParam(productId, _img_ut_floor_type, doMeasure);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1548914616")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1548914616", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AISkuCustomParam)) {
            return false;
        }
        AISkuCustomParam aISkuCustomParam = (AISkuCustomParam) other;
        return i.a(this.productId, aISkuCustomParam.productId) && i.a(this._img_ut_floor_type, aISkuCustomParam._img_ut_floor_type) && this.doMeasure == aISkuCustomParam.doMeasure;
    }

    public final boolean getDoMeasure() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "953139278") ? ((Boolean) iSurgeon.surgeon$dispatch("953139278", new Object[]{this})).booleanValue() : this.doMeasure;
    }

    @Nullable
    public final String getProductId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "849471533") ? (String) iSurgeon.surgeon$dispatch("849471533", new Object[]{this}) : this.productId;
    }

    @Nullable
    public final String get_img_ut_floor_type() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2031951387") ? (String) iSurgeon.surgeon$dispatch("-2031951387", new Object[]{this}) : this._img_ut_floor_type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "779285503")) {
            return ((Integer) iSurgeon.surgeon$dispatch("779285503", new Object[]{this})).intValue();
        }
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this._img_ut_floor_type;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z = this.doMeasure;
        return iHashCode2 + (z ? 1 : z);
    }

    public final boolean measureNoWVListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "481289909")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("481289909", new Object[]{this})).booleanValue();
        }
        return z.a.j1() && this.doMeasure;
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "339963365")) {
            return (String) iSurgeon.surgeon$dispatch("339963365", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("AISkuCustomParam(productId=");
        sb.append(this.productId);
        sb.append(", _img_ut_floor_type=");
        sb.append(this._img_ut_floor_type);
        sb.append(", doMeasure=");
        return c.c(sb, this.doMeasure, ')');
    }

    public /* synthetic */ AISkuCustomParam(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? false : z);
    }
}
