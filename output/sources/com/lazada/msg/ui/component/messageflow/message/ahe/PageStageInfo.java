package com.lazada.msg.ui.component.messageflow.message.ahe;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\u0006\u0010\u0016\u001a\u00020\u0011J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/lazada/msg/ui/component/messageflow/message/ahe/PageStageInfo;", "Ljava/io/Serializable;", TLogEventConst.PARAM_UPLOAD_STAGE, "Lcom/lazada/msg/ui/component/messageflow/message/ahe/PageStage;", "occurMs", "", "(Lcom/lazada/msg/ui/component/messageflow/message/ahe/PageStage;J)V", "getOccurMs", "()J", "setOccurMs", "(J)V", "getStage", "()Lcom/lazada/msg/ui/component/messageflow/message/ahe/PageStage;", "component1", "component2", "copy", "equals", "", CyPrCtPickerV2ResultParams.TYPE_OTHER, "", "hashCode", "", "isOccurTimeValid", "toString", "", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class PageStageInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private long occurMs;

    @NotNull
    private final PageStage stage;

    public PageStageInfo(@NotNull PageStage stage, long j12) {
        kotlin.jvm.internal.i.f(stage, "stage");
        this.stage = stage;
        this.occurMs = j12;
    }

    public static /* synthetic */ PageStageInfo copy$default(PageStageInfo pageStageInfo, PageStage pageStage, long j12, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            pageStage = pageStageInfo.stage;
        }
        if ((i12 & 2) != 0) {
            j12 = pageStageInfo.occurMs;
        }
        return pageStageInfo.copy(pageStage, j12);
    }

    @NotNull
    public final PageStage component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2062339109") ? (PageStage) iSurgeon.surgeon$dispatch("2062339109", new Object[]{this}) : this.stage;
    }

    public final long component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "268878732") ? ((Long) iSurgeon.surgeon$dispatch("268878732", new Object[]{this})).longValue() : this.occurMs;
    }

    @NotNull
    public final PageStageInfo copy(@NotNull PageStage stage, long occurMs) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "928632350")) {
            return (PageStageInfo) iSurgeon.surgeon$dispatch("928632350", new Object[]{this, stage, Long.valueOf(occurMs)});
        }
        kotlin.jvm.internal.i.f(stage, "stage");
        return new PageStageInfo(stage, occurMs);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-56335666")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-56335666", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageStageInfo)) {
            return false;
        }
        PageStageInfo pageStageInfo = (PageStageInfo) other;
        return this.stage == pageStageInfo.stage && this.occurMs == pageStageInfo.occurMs;
    }

    public final long getOccurMs() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-80174459") ? ((Long) iSurgeon.surgeon$dispatch("-80174459", new Object[]{this})).longValue() : this.occurMs;
    }

    @NotNull
    public final PageStage getStage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1437317681") ? (PageStage) iSurgeon.surgeon$dispatch("1437317681", new Object[]{this}) : this.stage;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-876891515")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-876891515", new Object[]{this})).intValue();
        }
        int iHashCode = this.stage.hashCode() * 31;
        long j12 = this.occurMs;
        return iHashCode + ((int) (j12 ^ (j12 >>> 32)));
    }

    public final boolean isOccurTimeValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "81242884")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("81242884", new Object[]{this})).booleanValue();
        }
        return this.occurMs > 0;
    }

    public final void setOccurMs(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "37853639")) {
            iSurgeon.surgeon$dispatch("37853639", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.occurMs = j12;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-634729441")) {
            return (String) iSurgeon.surgeon$dispatch("-634729441", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("StageInfo(stage=");
        sb2.append(this.stage.getStage());
        sb2.append(", occurTimeMs=");
        return androidx.appcompat.view.menu.a.b(sb2, this.occurMs, ')');
    }
}
