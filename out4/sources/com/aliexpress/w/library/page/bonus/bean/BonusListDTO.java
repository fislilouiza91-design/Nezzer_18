package com.aliexpress.w.library.page.bonus.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.bean.BonusBalanceResp;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u001e\u0010\u0015R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0015R\u001c\u0010\"\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0013\"\u0004\b$\u0010\u0015R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001c\u0010+\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0013\"\u0004\b-\u0010\u0015R\u001c\u0010.\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0013\"\u0004\b0\u0010\u0015¨\u00061"}, d2 = {"Lcom/aliexpress/w/library/page/bonus/bean/BonusListDTO;", "Ljava/io/Serializable;", "()V", "bonusBalanceResp", "Lcom/aliexpress/w/library/page/bean/BonusBalanceResp;", "getBonusBalanceResp", "()Lcom/aliexpress/w/library/page/bean/BonusBalanceResp;", "setBonusBalanceResp", "(Lcom/aliexpress/w/library/page/bean/BonusBalanceResp;)V", "bonusItems", "", "Lcom/aliexpress/w/library/page/bonus/bean/BonusItemDTO;", "getBonusItems", "()Ljava/util/List;", "setBonusItems", "(Ljava/util/List;)V", "bottomLabel", "", "getBottomLabel", "()Ljava/lang/String;", "setBottomLabel", "(Ljava/lang/String;)V", "currentSelectType", "getCurrentSelectType", "setCurrentSelectType", "exchangeRateTips", "getExchangeRateTips", "setExchangeRateTips", "exchangeRateTipsUrl", "getExchangeRateTipsUrl", "setExchangeRateTipsUrl", "headTitle", "getHeadTitle", "setHeadTitle", "noRecord", "getNoRecord", "setNoRecord", "pageResp", "Lcom/aliexpress/w/library/page/bonus/bean/PageResp;", "getPageResp", "()Lcom/aliexpress/w/library/page/bonus/bean/PageResp;", "setPageResp", "(Lcom/aliexpress/w/library/page/bonus/bean/PageResp;)V", "statisticsInCurrentTab", "getStatisticsInCurrentTab", "setStatisticsInCurrentTab", "topLabel", "getTopLabel", "setTopLabel", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BonusListDTO implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private BonusBalanceResp bonusBalanceResp;

    @Nullable
    private List<BonusItemDTO> bonusItems;

    @Nullable
    private String bottomLabel;

    @Nullable
    private String currentSelectType;

    @Nullable
    private String exchangeRateTips;

    @Nullable
    private String exchangeRateTipsUrl;

    @Nullable
    private String headTitle;

    @Nullable
    private String noRecord;

    @Nullable
    private PageResp pageResp;

    @Nullable
    private String statisticsInCurrentTab;

    @Nullable
    private String topLabel;

    @Nullable
    public final BonusBalanceResp getBonusBalanceResp() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "792442104") ? (BonusBalanceResp) iSurgeon.surgeon$dispatch("792442104", new Object[]{this}) : this.bonusBalanceResp;
    }

    @Nullable
    public final List<BonusItemDTO> getBonusItems() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1219364557") ? (List) iSurgeon.surgeon$dispatch("1219364557", new Object[]{this}) : this.bonusItems;
    }

    @Nullable
    public final String getBottomLabel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "475399322") ? (String) iSurgeon.surgeon$dispatch("475399322", new Object[]{this}) : this.bottomLabel;
    }

    @Nullable
    public final String getCurrentSelectType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1710120384") ? (String) iSurgeon.surgeon$dispatch("-1710120384", new Object[]{this}) : this.currentSelectType;
    }

    @Nullable
    public final String getExchangeRateTips() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-914359360") ? (String) iSurgeon.surgeon$dispatch("-914359360", new Object[]{this}) : this.exchangeRateTips;
    }

    @Nullable
    public final String getExchangeRateTipsUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1157986181") ? (String) iSurgeon.surgeon$dispatch("1157986181", new Object[]{this}) : this.exchangeRateTipsUrl;
    }

    @Nullable
    public final String getHeadTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-95504023") ? (String) iSurgeon.surgeon$dispatch("-95504023", new Object[]{this}) : this.headTitle;
    }

    @Nullable
    public final String getNoRecord() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "203850295") ? (String) iSurgeon.surgeon$dispatch("203850295", new Object[]{this}) : this.noRecord;
    }

    @Nullable
    public final PageResp getPageResp() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1823740") ? (PageResp) iSurgeon.surgeon$dispatch("-1823740", new Object[]{this}) : this.pageResp;
    }

    @Nullable
    public final String getStatisticsInCurrentTab() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "12073321") ? (String) iSurgeon.surgeon$dispatch("12073321", new Object[]{this}) : this.statisticsInCurrentTab;
    }

    @Nullable
    public final String getTopLabel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-750636316") ? (String) iSurgeon.surgeon$dispatch("-750636316", new Object[]{this}) : this.topLabel;
    }

    public final void setBonusBalanceResp(@Nullable BonusBalanceResp bonusBalanceResp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1605836728")) {
            iSurgeon.surgeon$dispatch("1605836728", new Object[]{this, bonusBalanceResp});
        } else {
            this.bonusBalanceResp = bonusBalanceResp;
        }
    }

    public final void setBonusItems(@Nullable List<BonusItemDTO> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "168814495")) {
            iSurgeon.surgeon$dispatch("168814495", new Object[]{this, list});
        } else {
            this.bonusItems = list;
        }
    }

    public final void setBottomLabel(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-447474148")) {
            iSurgeon.surgeon$dispatch("-447474148", new Object[]{this, str});
        } else {
            this.bottomLabel = str;
        }
    }

    public final void setCurrentSelectType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-463129546")) {
            iSurgeon.surgeon$dispatch("-463129546", new Object[]{this, str});
        } else {
            this.currentSelectType = str;
        }
    }

    public final void setExchangeRateTips(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "547836190")) {
            iSurgeon.surgeon$dispatch("547836190", new Object[]{this, str});
        } else {
            this.exchangeRateTips = str;
        }
    }

    public final void setExchangeRateTipsUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1082444655")) {
            iSurgeon.surgeon$dispatch("-1082444655", new Object[]{this, str});
        } else {
            this.exchangeRateTipsUrl = str;
        }
    }

    public final void setHeadTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-630862291")) {
            iSurgeon.surgeon$dispatch("-630862291", new Object[]{this, str});
        } else {
            this.headTitle = str;
        }
    }

    public final void setNoRecord(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2142064007")) {
            iSurgeon.surgeon$dispatch("2142064007", new Object[]{this, str});
        } else {
            this.noRecord = str;
        }
    }

    public final void setPageResp(@Nullable PageResp pageResp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1197719272")) {
            iSurgeon.surgeon$dispatch("1197719272", new Object[]{this, pageResp});
        } else {
            this.pageResp = pageResp;
        }
    }

    public final void setStatisticsInCurrentTab(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1823089045")) {
            iSurgeon.surgeon$dispatch("1823089045", new Object[]{this, str});
        } else {
            this.statisticsInCurrentTab = str;
        }
    }

    public final void setTopLabel(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1677217158")) {
            iSurgeon.surgeon$dispatch("-1677217158", new Object[]{this, str});
        } else {
            this.topLabel = str;
        }
    }
}
