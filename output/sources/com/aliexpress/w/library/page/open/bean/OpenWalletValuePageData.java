package com.aliexpress.w.library.page.open.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.common.UnifiedFailureActivity;
import java.io.Serializable;
import java.util.List;
import kg0.a;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/aliexpress/w/library/page/open/bean/OpenWalletValuePageData;", "Ljava/io/Serializable;", "()V", UnifiedFailureActivity.BUTTON_TEXT, "", "getButtonText", "()Ljava/lang/String;", "setButtonText", "(Ljava/lang/String;)V", "promotionIconUrl", "getPromotionIconUrl", "setPromotionIconUrl", a.PARA_FROM_PROMOTION_ID, "getPromotionId", "setPromotionId", "promotionText", "getPromotionText", "setPromotionText", "welcomeItemList", "", "Lcom/aliexpress/w/library/page/open/bean/OpenWalletAds;", "getWelcomeItemList", "()Ljava/util/List;", "setWelcomeItemList", "(Ljava/util/List;)V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OpenWalletValuePageData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String buttonText;

    @Nullable
    private String promotionIconUrl;

    @Nullable
    private String promotionId;

    @Nullable
    private String promotionText;

    @Nullable
    private List<OpenWalletAds> welcomeItemList;

    @Nullable
    public final String getButtonText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1284303624") ? (String) iSurgeon.surgeon$dispatch("1284303624", new Object[]{this}) : this.buttonText;
    }

    @Nullable
    public final String getPromotionIconUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1653458148") ? (String) iSurgeon.surgeon$dispatch("-1653458148", new Object[]{this}) : this.promotionIconUrl;
    }

    @Nullable
    public final String getPromotionId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1716383637") ? (String) iSurgeon.surgeon$dispatch("-1716383637", new Object[]{this}) : this.promotionId;
    }

    @Nullable
    public final String getPromotionText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1892786627") ? (String) iSurgeon.surgeon$dispatch("-1892786627", new Object[]{this}) : this.promotionText;
    }

    @Nullable
    public final List<OpenWalletAds> getWelcomeItemList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "12821319") ? (List) iSurgeon.surgeon$dispatch("12821319", new Object[]{this}) : this.welcomeItemList;
    }

    public final void setButtonText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-951176746")) {
            iSurgeon.surgeon$dispatch("-951176746", new Object[]{this, str});
        } else {
            this.buttonText = str;
        }
    }

    public final void setPromotionIconUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-889389758")) {
            iSurgeon.surgeon$dispatch("-889389758", new Object[]{this, str});
        } else {
            this.promotionIconUrl = str;
        }
    }

    public final void setPromotionId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "326730859")) {
            iSurgeon.surgeon$dispatch("326730859", new Object[]{this, str});
        } else {
            this.promotionId = str;
        }
    }

    public final void setPromotionText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-415506983")) {
            iSurgeon.surgeon$dispatch("-415506983", new Object[]{this, str});
        } else {
            this.promotionText = str;
        }
    }

    public final void setWelcomeItemList(@Nullable List<OpenWalletAds> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-565656067")) {
            iSurgeon.surgeon$dispatch("-565656067", new Object[]{this, list});
        } else {
            this.welcomeItemList = list;
        }
    }
}
