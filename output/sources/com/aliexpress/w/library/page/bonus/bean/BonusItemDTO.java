package com.aliexpress.w.library.page.bonus.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR$\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR\u001a\u0010!\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010'\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010\b¨\u0006*"}, d2 = {"Lcom/aliexpress/w/library/page/bonus/bean/BonusItemDTO;", "Ljava/io/Serializable;", "()V", "amountString", "", "getAmountString", "()Ljava/lang/String;", "setAmountString", "(Ljava/lang/String;)V", "btnText", "getBtnText", "setBtnText", "btnUrl", "getBtnUrl", "setBtnUrl", "eventTimeString", "getEventTimeString", "setEventTimeString", "infos", "", "getInfos", "()Ljava/util/List;", "setInfos", "(Ljava/util/List;)V", "itemRefundAmountString", "getItemRefundAmountString", "setItemRefundAmountString", "itemRefundTitle", "getItemRefundTitle", "setItemRefundTitle", "itemTitle", "getItemTitle", "setItemTitle", "showArrow", "", "getShowArrow", "()Z", "setShowArrow", "(Z)V", "timeGroupFlag", "getTimeGroupFlag", "setTimeGroupFlag", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BonusItemDTO implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String amountString;

    @Nullable
    private String btnText;

    @Nullable
    private String btnUrl;

    @Nullable
    private String eventTimeString;

    @Nullable
    private List<String> infos;

    @Nullable
    private String itemRefundAmountString;

    @Nullable
    private String itemRefundTitle;

    @Nullable
    private String itemTitle;
    private boolean showArrow = true;

    @Nullable
    private String timeGroupFlag;

    @Nullable
    public final String getAmountString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "630758979") ? (String) iSurgeon.surgeon$dispatch("630758979", new Object[]{this}) : this.amountString;
    }

    @Nullable
    public final String getBtnText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1847874341") ? (String) iSurgeon.surgeon$dispatch("1847874341", new Object[]{this}) : this.btnText;
    }

    @Nullable
    public final String getBtnUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2114278547") ? (String) iSurgeon.surgeon$dispatch("-2114278547", new Object[]{this}) : this.btnUrl;
    }

    @Nullable
    public final String getEventTimeString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1724437108") ? (String) iSurgeon.surgeon$dispatch("1724437108", new Object[]{this}) : this.eventTimeString;
    }

    @Nullable
    public final List<String> getInfos() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2056240936") ? (List) iSurgeon.surgeon$dispatch("2056240936", new Object[]{this}) : this.infos;
    }

    @Nullable
    public final String getItemRefundAmountString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2098846706") ? (String) iSurgeon.surgeon$dispatch("-2098846706", new Object[]{this}) : this.itemRefundAmountString;
    }

    @Nullable
    public final String getItemRefundTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "435556137") ? (String) iSurgeon.surgeon$dispatch("435556137", new Object[]{this}) : this.itemRefundTitle;
    }

    @Nullable
    public final String getItemTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1495316927") ? (String) iSurgeon.surgeon$dispatch("-1495316927", new Object[]{this}) : this.itemTitle;
    }

    public final boolean getShowArrow() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2127638236") ? ((Boolean) iSurgeon.surgeon$dispatch("2127638236", new Object[]{this})).booleanValue() : this.showArrow;
    }

    @Nullable
    public final String getTimeGroupFlag() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-265020806") ? (String) iSurgeon.surgeon$dispatch("-265020806", new Object[]{this}) : this.timeGroupFlag;
    }

    public final void setAmountString(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1523427077")) {
            iSurgeon.surgeon$dispatch("-1523427077", new Object[]{this, str});
        } else {
            this.amountString = str;
        }
    }

    public final void setBtnText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-166723855")) {
            iSurgeon.surgeon$dispatch("-166723855", new Object[]{this, str});
        } else {
            this.btnText = str;
        }
    }

    public final void setBtnUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1781749777")) {
            iSurgeon.surgeon$dispatch("1781749777", new Object[]{this, str});
        } else {
            this.btnUrl = str;
        }
    }

    public final void setEventTimeString(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2095211134")) {
            iSurgeon.surgeon$dispatch("-2095211134", new Object[]{this, str});
        } else {
            this.eventTimeString = str;
        }
    }

    public final void setInfos(@Nullable List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1643054396")) {
            iSurgeon.surgeon$dispatch("1643054396", new Object[]{this, list});
        } else {
            this.infos = list;
        }
    }

    public final void setItemRefundAmountString(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "809077648")) {
            iSurgeon.surgeon$dispatch("809077648", new Object[]{this, str});
        } else {
            this.itemRefundAmountString = str;
        }
    }

    public final void setItemRefundTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "899151725")) {
            iSurgeon.surgeon$dispatch("899151725", new Object[]{this, str});
        } else {
            this.itemRefundTitle = str;
        }
    }

    public final void setItemTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1075389355")) {
            iSurgeon.surgeon$dispatch("-1075389355", new Object[]{this, str});
        } else {
            this.itemTitle = str;
        }
    }

    public final void setShowArrow(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-299121296")) {
            iSurgeon.surgeon$dispatch("-299121296", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.showArrow = z12;
        }
    }

    public final void setTimeGroupFlag(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1494374084")) {
            iSurgeon.surgeon$dispatch("-1494374084", new Object[]{this, str});
        } else {
            this.timeGroupFlag = str;
        }
    }
}
