package com.aliexpress.channel.hybrid.model;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\u0010\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/aliexpress/channel/hybrid/model/HybridPageData;", InitSecurityBridge.BLANK_STRING, DialogData.ActionBtn.ACTION_URL, InitSecurityBridge.BLANK_STRING, "fromCache", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;Z)V", "getFromCache", "()Z", "setFromCache", "(Z)V", "getUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, "hashCode", InitSecurityBridge.BLANK_STRING, "isSameUrl", "newUrl", "toString", "module-gop-channel_release"}, k = 1, mv = {1, 4, 2})
public final /* data */ class HybridPageData {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private boolean fromCache;

    @NotNull
    private final String url;

    public HybridPageData(@NotNull String str, boolean z) {
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        this.url = str;
        this.fromCache = z;
    }

    public static /* synthetic */ HybridPageData copy$default(HybridPageData hybridPageData, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hybridPageData.url;
        }
        if ((i & 2) != 0) {
            z = hybridPageData.fromCache;
        }
        return hybridPageData.copy(str, z);
    }

    @NotNull
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-990519934") ? (String) iSurgeon.surgeon$dispatch("-990519934", new Object[]{this}) : this.url;
    }

    public final boolean component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "350249793") ? ((Boolean) iSurgeon.surgeon$dispatch("350249793", new Object[]{this})).booleanValue() : this.fromCache;
    }

    @NotNull
    public final HybridPageData copy(@NotNull String url, boolean fromCache) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1665450053")) {
            return (HybridPageData) iSurgeon.surgeon$dispatch("1665450053", new Object[]{this, url, Boolean.valueOf(fromCache)});
        }
        i.f(url, DialogData.ActionBtn.ACTION_URL);
        return new HybridPageData(url, fromCache);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1126645171")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1126645171", new Object[]{this, other})).booleanValue();
        }
        if (this != other) {
            if (other instanceof HybridPageData) {
                HybridPageData hybridPageData = (HybridPageData) other;
                if (!i.a(this.url, hybridPageData.url) || this.fromCache != hybridPageData.fromCache) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean getFromCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2114427788") ? ((Boolean) iSurgeon.surgeon$dispatch("-2114427788", new Object[]{this})).booleanValue() : this.fromCache;
    }

    @NotNull
    public final String getUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "833230311") ? (String) iSurgeon.surgeon$dispatch("833230311", new Object[]{this}) : this.url;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-648874134")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-648874134", new Object[]{this})).intValue();
        }
        String str = this.url;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        boolean z = this.fromCache;
        return iHashCode + (z ? 1 : z);
    }

    public final boolean isSameUrl(@Nullable String newUrl) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-165764185") ? ((Boolean) iSurgeon.surgeon$dispatch("-165764185", new Object[]{this, newUrl})).booleanValue() : i.a(this.url, newUrl);
    }

    public final void setFromCache(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1340818136")) {
            iSurgeon.surgeon$dispatch("1340818136", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.fromCache = z;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1677938138")) {
            return (String) iSurgeon.surgeon$dispatch("1677938138", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("HybridPageData(url=");
        sb.append(this.url);
        sb.append(", fromCache=");
        return z0.c(sb, ")", this.fromCache);
    }

    public /* synthetic */ HybridPageData(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z);
    }
}
