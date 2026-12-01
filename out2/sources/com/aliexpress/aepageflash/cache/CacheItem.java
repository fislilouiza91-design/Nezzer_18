package com.aliexpress.aepageflash.cache;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/aliexpress/aepageflash/cache/CacheItem;", "Ljava/io/Serializable;", InitSecurityBridge.BLANK_STRING, AHEWrapperView.DATA, InitSecurityBridge.BLANK_STRING, "updatedTime", "<init>", "(Ljava/lang/Object;J)V", "component1", "()Ljava/lang/Object;", "component2", "()J", "copy", "(Ljava/lang/Object;J)Lcom/aliexpress/aepageflash/cache/CacheItem;", InitSecurityBridge.BLANK_STRING, "toString", "()Ljava/lang/String;", InitSecurityBridge.BLANK_STRING, "hashCode", "()I", CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "getData", "J", "getUpdatedTime", "Companion", "a", "ae_page_flash_release"}, k = 1, mv = {1, 4, 1})
public final /* data */ class CacheItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long serialVersionUID = 5842294776823092756L;

    @Nullable
    private final Object data;
    private final long updatedTime;

    public CacheItem(@Nullable Object obj, long j) {
        this.data = obj;
        this.updatedTime = j;
    }

    public static /* synthetic */ CacheItem copy$default(CacheItem cacheItem, Object obj, long j, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = cacheItem.data;
        }
        if ((i & 2) != 0) {
            j = cacheItem.updatedTime;
        }
        return cacheItem.copy(obj, j);
    }

    @Nullable
    public final Object component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1380124245") ? iSurgeon.surgeon$dispatch("-1380124245", new Object[]{this}) : this.data;
    }

    public final long component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-629175110") ? ((Long) iSurgeon.surgeon$dispatch("-629175110", new Object[]{this})).longValue() : this.updatedTime;
    }

    @NotNull
    public final CacheItem copy(@Nullable Object data, long updatedTime) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "657461756") ? (CacheItem) iSurgeon.surgeon$dispatch("657461756", new Object[]{this, data, Long.valueOf(updatedTime)}) : new CacheItem(data, updatedTime);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2131328132")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2131328132", new Object[]{this, other})).booleanValue();
        }
        if (this != other) {
            if (other instanceof CacheItem) {
                CacheItem cacheItem = (CacheItem) other;
                if (!i.a(this.data, cacheItem.data) || this.updatedTime != cacheItem.updatedTime) {
                }
            }
            return false;
        }
        return true;
    }

    @Nullable
    public final Object getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "220080707") ? iSurgeon.surgeon$dispatch("220080707", new Object[]{this}) : this.data;
    }

    public final long getUpdatedTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2143563139") ? ((Long) iSurgeon.surgeon$dispatch("-2143563139", new Object[]{this})).longValue() : this.updatedTime;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-158273741")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-158273741", new Object[]{this})).intValue();
        }
        Object obj = this.data;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        long j = this.updatedTime;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-534986447")) {
            return (String) iSurgeon.surgeon$dispatch("-534986447", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CacheItem(data=");
        sb.append(this.data);
        sb.append(", updatedTime=");
        return a50.a.d(sb, this.updatedTime, ")");
    }
}
