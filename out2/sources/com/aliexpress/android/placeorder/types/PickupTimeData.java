package com.aliexpress.android.placeorder.types;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\b¨\u0006\u001b"}, d2 = {"Lcom/aliexpress/android/placeorder/types/PickupTimeData;", "Ljava/io/Serializable;", "()V", "addTimeTip", InitSecurityBridge.BLANK_STRING, "getAddTimeTip", "()Ljava/lang/String;", "setAddTimeTip", "(Ljava/lang/String;)V", "endTime", "getEndTime", "setEndTime", "pickupTime", "getPickupTime", "setPickupTime", "selectTimeUrl", "getSelectTimeUrl", "setSelectTimeUrl", "sellerId", "getSellerId", "setSellerId", "startTime", "getStartTime", "setStartTime", "title", "getTitle", "setTitle", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PickupTimeData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String addTimeTip;

    @Nullable
    private String endTime;

    @Nullable
    private String pickupTime;

    @Nullable
    private String selectTimeUrl;

    @Nullable
    private String sellerId;

    @Nullable
    private String startTime;

    @Nullable
    private String title;

    @Nullable
    public final String getAddTimeTip() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1019302844") ? (String) iSurgeon.surgeon$dispatch("1019302844", new Object[]{this}) : this.addTimeTip;
    }

    @Nullable
    public final String getEndTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1876778289") ? (String) iSurgeon.surgeon$dispatch("-1876778289", new Object[]{this}) : this.endTime;
    }

    @Nullable
    public final String getPickupTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-685600136") ? (String) iSurgeon.surgeon$dispatch("-685600136", new Object[]{this}) : this.pickupTime;
    }

    @Nullable
    public final String getSelectTimeUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-315225267") ? (String) iSurgeon.surgeon$dispatch("-315225267", new Object[]{this}) : this.selectTimeUrl;
    }

    @Nullable
    public final String getSellerId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "887456393") ? (String) iSurgeon.surgeon$dispatch("887456393", new Object[]{this}) : this.sellerId;
    }

    @Nullable
    public final String getStartTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1236813226") ? (String) iSurgeon.surgeon$dispatch("-1236813226", new Object[]{this}) : this.startTime;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1325806047") ? (String) iSurgeon.surgeon$dispatch("1325806047", new Object[]{this}) : this.title;
    }

    public final void setAddTimeTip(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-576266334")) {
            iSurgeon.surgeon$dispatch("-576266334", new Object[]{this, str});
        } else {
            this.addTimeTip = str;
        }
    }

    public final void setEndTime(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "333161607")) {
            iSurgeon.surgeon$dispatch("333161607", new Object[]{this, str});
        } else {
            this.endTime = str;
        }
    }

    public final void setPickupTime(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1888651162")) {
            iSurgeon.surgeon$dispatch("-1888651162", new Object[]{this, str});
        } else {
            this.pickupTime = str;
        }
    }

    public final void setSelectTimeUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1244254921")) {
            iSurgeon.surgeon$dispatch("1244254921", new Object[]{this, str});
        } else {
            this.selectTimeUrl = str;
        }
    }

    public final void setSellerId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1859016565")) {
            iSurgeon.surgeon$dispatch("1859016565", new Object[]{this, str});
        } else {
            this.sellerId = str;
        }
    }

    public final void setStartTime(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1651709216")) {
            iSurgeon.surgeon$dispatch("-1651709216", new Object[]{this, str});
        } else {
            this.startTime = str;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "641682039")) {
            iSurgeon.surgeon$dispatch("641682039", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }
}
