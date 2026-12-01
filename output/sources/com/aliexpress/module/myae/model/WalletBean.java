package com.aliexpress.module.myae.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.common.UnifiedFailureActivity;
import com.aliexpress.w.library.page.open.bean.OpenSourceData;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kg0.a;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010$\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010\bR\u001c\u0010%\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0006\"\u0004\b'\u0010\bR\u001c\u0010(\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0006\"\u0004\b*\u0010\bR\u001c\u0010+\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0006\"\u0004\b-\u0010\bR\u001c\u0010.\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0006\"\u0004\b0\u0010\bR\u001c\u00101\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0006\"\u0004\b3\u0010\bR*\u00104\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u000105X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001a\u0010:\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u001f\"\u0004\b<\u0010!¨\u0006="}, d2 = {"Lcom/aliexpress/module/myae/model/WalletBean;", "Ljava/io/Serializable;", "()V", "activityBannerImg", "", "getActivityBannerImg", "()Ljava/lang/String;", "setActivityBannerImg", "(Ljava/lang/String;)V", "activityBannerUrl", "getActivityBannerUrl", "setActivityBannerUrl", UnifiedFailureActivity.BUTTON_TEXT, "getButtonText", "setButtonText", "degrade", "", "getDegrade", "()Z", "setDegrade", "(Z)V", "list", "", "Lcom/aliexpress/module/myae/model/WalletItemBean;", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "padStatus", "", "getPadStatus", "()I", "setPadStatus", "(I)V", a.PARA_FROM_PROMOTION_ID, "getPromotionId", "setPromotionId", "promotionImage", "getPromotionImage", "setPromotionImage", "promotionText", "getPromotionText", "setPromotionText", "promotionUrl", "getPromotionUrl", "setPromotionUrl", OpenSourceData.BIZ_SCENE_URL, "getRegisterBizScene", "setRegisterBizScene", "title", "getTitle", "setTitle", "utParams", "", "getUtParams", "()Ljava/util/Map;", "setUtParams", "(Ljava/util/Map;)V", "walletStatus", "getWalletStatus", "setWalletStatus", "module-account_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WalletBean implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String activityBannerImg;

    @Nullable
    private String activityBannerUrl;

    @Nullable
    private String buttonText;
    private boolean degrade;

    @Nullable
    private List<WalletItemBean> list;
    private int padStatus;

    @Nullable
    private String promotionId;

    @Nullable
    private String promotionImage;

    @Nullable
    private String promotionText;

    @Nullable
    private String promotionUrl;

    @Nullable
    private String registerBizScene;

    @Nullable
    private String title;

    @Nullable
    private Map<String, String> utParams;
    private int walletStatus;

    @Nullable
    public final String getActivityBannerImg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1016241721") ? (String) iSurgeon.surgeon$dispatch("-1016241721", new Object[]{this}) : this.activityBannerImg;
    }

    @Nullable
    public final String getActivityBannerUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "492437875") ? (String) iSurgeon.surgeon$dispatch("492437875", new Object[]{this}) : this.activityBannerUrl;
    }

    @Nullable
    public final String getButtonText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-790289162") ? (String) iSurgeon.surgeon$dispatch("-790289162", new Object[]{this}) : this.buttonText;
    }

    public final boolean getDegrade() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-67677457") ? ((Boolean) iSurgeon.surgeon$dispatch("-67677457", new Object[]{this})).booleanValue() : this.degrade;
    }

    @Nullable
    public final List<WalletItemBean> getList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-539623300") ? (List) iSurgeon.surgeon$dispatch("-539623300", new Object[]{this}) : this.list;
    }

    public final int getPadStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1208211215") ? ((Integer) iSurgeon.surgeon$dispatch("1208211215", new Object[]{this})).intValue() : this.padStatus;
    }

    @Nullable
    public final String getPromotionId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1604250563") ? (String) iSurgeon.surgeon$dispatch("-1604250563", new Object[]{this}) : this.promotionId;
    }

    @Nullable
    public final String getPromotionImage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "941206383") ? (String) iSurgeon.surgeon$dispatch("941206383", new Object[]{this}) : this.promotionImage;
    }

    @Nullable
    public final String getPromotionText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1507084913") ? (String) iSurgeon.surgeon$dispatch("-1507084913", new Object[]{this}) : this.promotionText;
    }

    @Nullable
    public final String getPromotionUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-5745725") ? (String) iSurgeon.surgeon$dispatch("-5745725", new Object[]{this}) : this.promotionUrl;
    }

    @Nullable
    public final String getRegisterBizScene() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "844765939") ? (String) iSurgeon.surgeon$dispatch("844765939", new Object[]{this}) : this.registerBizScene;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-279921801") ? (String) iSurgeon.surgeon$dispatch("-279921801", new Object[]{this}) : this.title;
    }

    @Nullable
    public final Map<String, String> getUtParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1149528537") ? (Map) iSurgeon.surgeon$dispatch("1149528537", new Object[]{this}) : this.utParams;
    }

    public final int getWalletStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-781377903") ? ((Integer) iSurgeon.surgeon$dispatch("-781377903", new Object[]{this})).intValue() : this.walletStatus;
    }

    public final void setActivityBannerImg(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-427727473")) {
            iSurgeon.surgeon$dispatch("-427727473", new Object[]{this, str});
        } else {
            this.activityBannerImg = str;
        }
    }

    public final void setActivityBannerUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-903300253")) {
            iSurgeon.surgeon$dispatch("-903300253", new Object[]{this, str});
        } else {
            this.activityBannerUrl = str;
        }
    }

    public final void setButtonText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-839043672")) {
            iSurgeon.surgeon$dispatch("-839043672", new Object[]{this, str});
        } else {
            this.buttonText = str;
        }
    }

    public final void setDegrade(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "425275581")) {
            iSurgeon.surgeon$dispatch("425275581", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.degrade = z12;
        }
    }

    public final void setList(@Nullable List<WalletItemBean> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "198445776")) {
            iSurgeon.surgeon$dispatch("198445776", new Object[]{this, list});
        } else {
            this.list = list;
        }
    }

    public final void setPadStatus(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1263396315")) {
            iSurgeon.surgeon$dispatch("1263396315", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.padStatus = i12;
        }
    }

    public final void setPromotionId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-492111143")) {
            iSurgeon.surgeon$dispatch("-492111143", new Object[]{this, str});
        } else {
            this.promotionId = str;
        }
    }

    public final void setPromotionImage(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-4479921")) {
            iSurgeon.surgeon$dispatch("-4479921", new Object[]{this, str});
        } else {
            this.promotionImage = str;
        }
    }

    public final void setPromotionText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1343655737")) {
            iSurgeon.surgeon$dispatch("-1343655737", new Object[]{this, str});
        } else {
            this.promotionText = str;
        }
    }

    public final void setPromotionUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "219763579")) {
            iSurgeon.surgeon$dispatch("219763579", new Object[]{this, str});
        } else {
            this.promotionUrl = str;
        }
    }

    public final void setRegisterBizScene(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-753854389")) {
            iSurgeon.surgeon$dispatch("-753854389", new Object[]{this, str});
        } else {
            this.registerBizScene = str;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1891240993")) {
            iSurgeon.surgeon$dispatch("-1891240993", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }

    public final void setUtParams(@Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "864628333")) {
            iSurgeon.surgeon$dispatch("864628333", new Object[]{this, map});
        } else {
            this.utParams = map;
        }
    }

    public final void setWalletStatus(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "3390769")) {
            iSurgeon.surgeon$dispatch("3390769", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.walletStatus = i12;
        }
    }
}
