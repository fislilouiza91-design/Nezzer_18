package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/aliexpress/android/moduleaisku/viewmodel/SkuImage;", "Ljava/io/Serializable;", "pvId", InitSecurityBridge.BLANK_STRING, DialogData.ActionBtn.ACTION_URL, "pvName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPvId", "()Ljava/lang/String;", "getPvName", "getUrl", "component1", "component2", "component3", "copy", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SkuImage implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final String pvId;

    @Nullable
    private final String pvName;

    @NotNull
    private final String url;

    public SkuImage(@Nullable String str, @NotNull String str2, @Nullable String str3) {
        kotlin.jvm.internal.i.f(str2, DialogData.ActionBtn.ACTION_URL);
        this.pvId = str;
        this.url = str2;
        this.pvName = str3;
    }

    public static /* synthetic */ SkuImage copy$default(SkuImage skuImage, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = skuImage.pvId;
        }
        if ((i & 2) != 0) {
            str2 = skuImage.url;
        }
        if ((i & 4) != 0) {
            str3 = skuImage.pvName;
        }
        return skuImage.copy(str, str2, str3);
    }

    @Nullable
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-137672565") ? (String) iSurgeon.surgeon$dispatch("-137672565", new Object[]{this}) : this.pvId;
    }

    @NotNull
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "73678348") ? (String) iSurgeon.surgeon$dispatch("73678348", new Object[]{this}) : this.url;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "285029261") ? (String) iSurgeon.surgeon$dispatch("285029261", new Object[]{this}) : this.pvName;
    }

    @NotNull
    public final SkuImage copy(@Nullable String pvId, @NotNull String url, @Nullable String pvName) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "165177829")) {
            return (SkuImage) iSurgeon.surgeon$dispatch("165177829", new Object[]{this, pvId, url, pvName});
        }
        kotlin.jvm.internal.i.f(url, DialogData.ActionBtn.ACTION_URL);
        return new SkuImage(pvId, url, pvName);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "346281802")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("346281802", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof SkuImage)) {
            return false;
        }
        SkuImage skuImage = (SkuImage) other;
        return kotlin.jvm.internal.i.a(this.pvId, skuImage.pvId) && kotlin.jvm.internal.i.a(this.url, skuImage.url) && kotlin.jvm.internal.i.a(this.pvName, skuImage.pvName);
    }

    @Nullable
    public final String getPvId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "117909526") ? (String) iSurgeon.surgeon$dispatch("117909526", new Object[]{this}) : this.pvId;
    }

    @Nullable
    public final String getPvName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1712787846") ? (String) iSurgeon.surgeon$dispatch("1712787846", new Object[]{this}) : this.pvName;
    }

    @NotNull
    public final String getUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1777888624") ? (String) iSurgeon.surgeon$dispatch("1777888624", new Object[]{this}) : this.url;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "919314177")) {
            return ((Integer) iSurgeon.surgeon$dispatch("919314177", new Object[]{this})).intValue();
        }
        String str = this.pvId;
        int iA = androidx.credentials.d1.a((str == null ? 0 : str.hashCode()) * 31, 31, this.url);
        String str2 = this.pvName;
        return iA + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1038489821")) {
            return (String) iSurgeon.surgeon$dispatch("-1038489821", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SkuImage(pvId=");
        sb.append(this.pvId);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", pvName=");
        return aa0.z0.b(sb, this.pvName, ')');
    }
}
