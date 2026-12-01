package com.aliexpress.w.library.page.home.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/w/library/page/home/bean/HomeHeaderBean;", "Ljava/io/Serializable;", "()V", "bonusTabText", "", "getBonusTabText", "()Ljava/lang/String;", "setBonusTabText", "(Ljava/lang/String;)V", "cardTabText", "getCardTabText", "setCardTabText", "padTabText", "getPadTabText", "setPadTabText", "pageHeadText", "getPageHeadText", "setPageHeadText", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class HomeHeaderBean implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String bonusTabText;

    @Nullable
    private String cardTabText;

    @Nullable
    private String padTabText;

    @Nullable
    private String pageHeadText;

    @Nullable
    public final String getBonusTabText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1118529118") ? (String) iSurgeon.surgeon$dispatch("-1118529118", new Object[]{this}) : this.bonusTabText;
    }

    @Nullable
    public final String getCardTabText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1950029463") ? (String) iSurgeon.surgeon$dispatch("-1950029463", new Object[]{this}) : this.cardTabText;
    }

    @Nullable
    public final String getPadTabText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1106826670") ? (String) iSurgeon.surgeon$dispatch("1106826670", new Object[]{this}) : this.padTabText;
    }

    @Nullable
    public final String getPageHeadText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-718494533") ? (String) iSurgeon.surgeon$dispatch("-718494533", new Object[]{this}) : this.pageHeadText;
    }

    public final void setBonusTabText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "83216764")) {
            iSurgeon.surgeon$dispatch("83216764", new Object[]{this, str});
        } else {
            this.bonusTabText = str;
        }
    }

    public final void setCardTabText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1673644845")) {
            iSurgeon.surgeon$dispatch("1673644845", new Object[]{this, str});
        } else {
            this.cardTabText = str;
        }
    }

    public final void setPadTabText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2136972272")) {
            iSurgeon.surgeon$dispatch("2136972272", new Object[]{this, str});
        } else {
            this.padTabText = str;
        }
    }

    public final void setPageHeadText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-400612989")) {
            iSurgeon.surgeon$dispatch("-400612989", new Object[]{this, str});
        } else {
            this.pageHeadText = str;
        }
    }
}
