package com.aliexpress.w.library.page.home.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \"2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R$\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R$\u0010\u0018\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0011R$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/aliexpress/w/library/page/home/bean/WalletDTO;", "Ljava/io/Serializable;", "<init>", "()V", "", "walletStatus", "I", "getWalletStatus", "()I", "setWalletStatus", "(I)V", "", "bonusHelpCenterLink", "Ljava/lang/String;", "getBonusHelpCenterLink", "()Ljava/lang/String;", "setBonusHelpCenterLink", "(Ljava/lang/String;)V", "padHelpCenterLink", "getPadHelpCenterLink", "setPadHelpCenterLink", "cardHelpCenterLink", "getCardHelpCenterLink", "setCardHelpCenterLink", "registerLink", "getRegisterLink", "setRegisterLink", "Lcom/aliexpress/w/library/page/home/bean/HomeHeaderBean;", "homePageHeaderDTO", "Lcom/aliexpress/w/library/page/home/bean/HomeHeaderBean;", "getHomePageHeaderDTO", "()Lcom/aliexpress/w/library/page/home/bean/HomeHeaderBean;", "setHomePageHeaderDTO", "(Lcom/aliexpress/w/library/page/home/bean/HomeHeaderBean;)V", "Companion", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WalletDTO implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int ACTIVATED = 1;
    public static final int NO_ALLOW = 3;
    public static final int SERVER_FAILED = 0;
    public static final int WAITING_ACTIVATE = 2;

    @Nullable
    private String bonusHelpCenterLink;

    @Nullable
    private String cardHelpCenterLink;

    @Nullable
    private HomeHeaderBean homePageHeaderDTO;

    @Nullable
    private String padHelpCenterLink;

    @Nullable
    private String registerLink;
    private int walletStatus;

    @Nullable
    public final String getBonusHelpCenterLink() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1200402298") ? (String) iSurgeon.surgeon$dispatch("-1200402298", new Object[]{this}) : this.bonusHelpCenterLink;
    }

    @Nullable
    public final String getCardHelpCenterLink() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1892602529") ? (String) iSurgeon.surgeon$dispatch("-1892602529", new Object[]{this}) : this.cardHelpCenterLink;
    }

    @Nullable
    public final HomeHeaderBean getHomePageHeaderDTO() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "189538320") ? (HomeHeaderBean) iSurgeon.surgeon$dispatch("189538320", new Object[]{this}) : this.homePageHeaderDTO;
    }

    @Nullable
    public final String getPadHelpCenterLink() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-451780870") ? (String) iSurgeon.surgeon$dispatch("-451780870", new Object[]{this}) : this.padHelpCenterLink;
    }

    @Nullable
    public final String getRegisterLink() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1774562780") ? (String) iSurgeon.surgeon$dispatch("1774562780", new Object[]{this}) : this.registerLink;
    }

    public final int getWalletStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1591635049") ? ((Integer) iSurgeon.surgeon$dispatch("1591635049", new Object[]{this})).intValue() : this.walletStatus;
    }

    public final void setBonusHelpCenterLink(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1178043472")) {
            iSurgeon.surgeon$dispatch("-1178043472", new Object[]{this, str});
        } else {
            this.bonusHelpCenterLink = str;
        }
    }

    public final void setCardHelpCenterLink(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1416857183")) {
            iSurgeon.surgeon$dispatch("1416857183", new Object[]{this, str});
        } else {
            this.cardHelpCenterLink = str;
        }
    }

    public final void setHomePageHeaderDTO(@Nullable HomeHeaderBean homeHeaderBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-826930896")) {
            iSurgeon.surgeon$dispatch("-826930896", new Object[]{this, homeHeaderBean});
        } else {
            this.homePageHeaderDTO = homeHeaderBean;
        }
    }

    public final void setPadHelpCenterLink(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-109310276")) {
            iSurgeon.surgeon$dispatch("-109310276", new Object[]{this, str});
        } else {
            this.padHelpCenterLink = str;
        }
    }

    public final void setRegisterLink(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-425247614")) {
            iSurgeon.surgeon$dispatch("-425247614", new Object[]{this, str});
        } else {
            this.registerLink = str;
        }
    }

    public final void setWalletStatus(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "552348249")) {
            iSurgeon.surgeon$dispatch("552348249", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.walletStatus = i12;
        }
    }
}
