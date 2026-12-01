package com.aliexpress.adc.monitor.printer.model;

import anet.channel.session.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0005J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/aliexpress/adc/monitor/printer/model/ItemInfo;", InitSecurityBridge.BLANK_STRING, "key", InitSecurityBridge.BLANK_STRING, AHEWrapperView.DATA, "(Ljava/lang/String;Ljava/lang/Object;)V", "getData", "()Ljava/lang/Object;", "getKey", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ItemInfo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final Object data;

    @NotNull
    private final String key;

    public ItemInfo(@NotNull String str, @Nullable Object obj) {
        i.f(str, "key");
        this.key = str;
        this.data = obj;
    }

    public static /* synthetic */ ItemInfo copy$default(ItemInfo itemInfo, String str, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = itemInfo.key;
        }
        if ((i & 2) != 0) {
            obj = itemInfo.data;
        }
        return itemInfo.copy(str, obj);
    }

    @NotNull
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-14415781") ? (String) iSurgeon.surgeon$dispatch("-14415781", new Object[]{this}) : this.key;
    }

    @Nullable
    public final Object component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "419045486") ? iSurgeon.surgeon$dispatch("419045486", new Object[]{this}) : this.data;
    }

    @NotNull
    public final ItemInfo copy(@NotNull String key, @Nullable Object data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1551843564")) {
            return (ItemInfo) iSurgeon.surgeon$dispatch("1551843564", new Object[]{this, key, data});
        }
        i.f(key, "key");
        return new ItemInfo(key, data);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1207413114")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1207413114", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemInfo)) {
            return false;
        }
        ItemInfo itemInfo = (ItemInfo) other;
        return i.a(this.key, itemInfo.key) && i.a(this.data, itemInfo.data);
    }

    @Nullable
    public final Object getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-736145343") ? iSurgeon.surgeon$dispatch("-736145343", new Object[]{this}) : this.data;
    }

    @NotNull
    public final String getKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-103573968") ? (String) iSurgeon.surgeon$dispatch("-103573968", new Object[]{this}) : this.key;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "417976625")) {
            return ((Integer) iSurgeon.surgeon$dispatch("417976625", new Object[]{this})).intValue();
        }
        int iHashCode = this.key.hashCode() * 31;
        Object obj = this.data;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-113222925")) {
            return (String) iSurgeon.surgeon$dispatch("-113222925", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("ItemInfo(key=");
        sb.append(this.key);
        sb.append(", data=");
        return h.c(sb, this.data, ')');
    }
}
