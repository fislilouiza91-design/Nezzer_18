package com.aliexpress.w.library.page.home.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.bean.BonusBalanceResp;
import com.aliexpress.w.library.page.common.UnifiedFailureActivity;
import java.io.Serializable;
import kg0.a;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/aliexpress/w/library/page/home/bean/HomeBonusBean;", "Ljava/io/Serializable;", "()V", "bonusBalanceResp", "Lcom/aliexpress/w/library/page/bean/BonusBalanceResp;", "getBonusBalanceResp", "()Lcom/aliexpress/w/library/page/bean/BonusBalanceResp;", "setBonusBalanceResp", "(Lcom/aliexpress/w/library/page/bean/BonusBalanceResp;)V", UnifiedFailureActivity.BUTTON_TEXT, "", "getButtonText", "()Ljava/lang/String;", "setButtonText", "(Ljava/lang/String;)V", "homeHeaderBean", "Lcom/aliexpress/w/library/page/home/bean/HomeHeaderBean;", "getHomeHeaderBean", "()Lcom/aliexpress/w/library/page/home/bean/HomeHeaderBean;", "setHomeHeaderBean", "(Lcom/aliexpress/w/library/page/home/bean/HomeHeaderBean;)V", a.PARA_FROM_PROMOTION_ID, "getPromotionId", "setPromotionId", "promotionText", "getPromotionText", "setPromotionText", "registerLink", "getRegisterLink", "setRegisterLink", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class HomeBonusBean implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private BonusBalanceResp bonusBalanceResp;

    @Nullable
    private String buttonText;

    @Nullable
    private HomeHeaderBean homeHeaderBean;

    @Nullable
    private String promotionId;

    @Nullable
    private String promotionText;

    @Nullable
    private String registerLink;

    @Nullable
    public final BonusBalanceResp getBonusBalanceResp() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "281567752") ? (BonusBalanceResp) iSurgeon.surgeon$dispatch("281567752", new Object[]{this}) : this.bonusBalanceResp;
    }

    @Nullable
    public final String getButtonText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "393259572") ? (String) iSurgeon.surgeon$dispatch("393259572", new Object[]{this}) : this.buttonText;
    }

    @Nullable
    public final HomeHeaderBean getHomeHeaderBean() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1018577478") ? (HomeHeaderBean) iSurgeon.surgeon$dispatch("1018577478", new Object[]{this}) : this.homeHeaderBean;
    }

    @Nullable
    public final String getPromotionId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "726021823") ? (String) iSurgeon.surgeon$dispatch("726021823", new Object[]{this}) : this.promotionId;
    }

    @Nullable
    public final String getPromotionText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "206716817") ? (String) iSurgeon.surgeon$dispatch("206716817", new Object[]{this}) : this.promotionText;
    }

    @Nullable
    public final String getRegisterLink() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1665417614") ? (String) iSurgeon.surgeon$dispatch("-1665417614", new Object[]{this}) : this.registerLink;
    }

    public final void setBonusBalanceResp(@Nullable BonusBalanceResp bonusBalanceResp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1346366296")) {
            iSurgeon.surgeon$dispatch("-1346366296", new Object[]{this, bonusBalanceResp});
        } else {
            this.bonusBalanceResp = bonusBalanceResp;
        }
    }

    public final void setButtonText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1491228714")) {
            iSurgeon.surgeon$dispatch("1491228714", new Object[]{this, str});
        } else {
            this.buttonText = str;
        }
    }

    public final void setHomeHeaderBean(@Nullable HomeHeaderBean homeHeaderBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1917078750")) {
            iSurgeon.surgeon$dispatch("-1917078750", new Object[]{this, homeHeaderBean});
        } else {
            this.homeHeaderBean = homeHeaderBean;
        }
    }

    public final void setPromotionId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1268111209")) {
            iSurgeon.surgeon$dispatch("-1268111209", new Object[]{this, str});
        } else {
            this.promotionId = str;
        }
    }

    public final void setPromotionText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "244590341")) {
            iSurgeon.surgeon$dispatch("244590341", new Object[]{this, str});
        } else {
            this.promotionText = str;
        }
    }

    public final void setRegisterLink(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "309542572")) {
            iSurgeon.surgeon$dispatch("309542572", new Object[]{this, str});
        } else {
            this.registerLink = str;
        }
    }
}
