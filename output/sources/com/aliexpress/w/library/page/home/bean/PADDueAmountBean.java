package com.aliexpress.w.library.page.home.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.Map;
import kg0.a;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0003\u0018\u0019\u001aB\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR*\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/aliexpress/w/library/page/home/bean/PADDueAmountBean;", "Ljava/io/Serializable;", "()V", "creditAssetResp", "Lcom/aliexpress/w/library/page/home/bean/PADDueAmountBean$CreditAssetResp;", "getCreditAssetResp", "()Lcom/aliexpress/w/library/page/home/bean/PADDueAmountBean$CreditAssetResp;", "setCreditAssetResp", "(Lcom/aliexpress/w/library/page/home/bean/PADDueAmountBean$CreditAssetResp;)V", a.PARA_FROM_PROMOTION_ID, "", "getPromotionId", "()Ljava/lang/String;", "setPromotionId", "(Ljava/lang/String;)V", "promotionText", "getPromotionText", "setPromotionText", "utParams", "", "getUtParams", "()Ljava/util/Map;", "setUtParams", "(Ljava/util/Map;)V", "CreditAssetResp", "Hints", "HistoryLink", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PADDueAmountBean implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private CreditAssetResp creditAssetResp;

    @Nullable
    private String promotionId;

    @Nullable
    private String promotionText;

    @Nullable
    private Map<String, String> utParams;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\b¨\u0006!"}, d2 = {"Lcom/aliexpress/w/library/page/home/bean/PADDueAmountBean$CreditAssetResp;", "Ljava/io/Serializable;", "()V", "amountString", "", "getAmountString", "()Ljava/lang/String;", "setAmountString", "(Ljava/lang/String;)V", "amountTitle", "getAmountTitle", "setAmountTitle", "helpImageUrl", "getHelpImageUrl", "setHelpImageUrl", "helpLink", "getHelpLink", "setHelpLink", "hints", "Lcom/aliexpress/w/library/page/home/bean/PADDueAmountBean$Hints;", "getHints", "()Lcom/aliexpress/w/library/page/home/bean/PADDueAmountBean$Hints;", "setHints", "(Lcom/aliexpress/w/library/page/home/bean/PADDueAmountBean$Hints;)V", "historyLink", "Lcom/aliexpress/w/library/page/home/bean/PADDueAmountBean$HistoryLink;", "getHistoryLink", "()Lcom/aliexpress/w/library/page/home/bean/PADDueAmountBean$HistoryLink;", "setHistoryLink", "(Lcom/aliexpress/w/library/page/home/bean/PADDueAmountBean$HistoryLink;)V", "title", "getTitle", "setTitle", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class CreditAssetResp implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private String amountString;

        @Nullable
        private String amountTitle;

        @Nullable
        private String helpImageUrl;

        @Nullable
        private String helpLink;

        @Nullable
        private Hints hints;

        @Nullable
        private HistoryLink historyLink;

        @Nullable
        private String title;

        @Nullable
        public final String getAmountString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-581455176") ? (String) iSurgeon.surgeon$dispatch("-581455176", new Object[]{this}) : this.amountString;
        }

        @Nullable
        public final String getAmountTitle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1912457543") ? (String) iSurgeon.surgeon$dispatch("1912457543", new Object[]{this}) : this.amountTitle;
        }

        @Nullable
        public final String getHelpImageUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-470921564") ? (String) iSurgeon.surgeon$dispatch("-470921564", new Object[]{this}) : this.helpImageUrl;
        }

        @Nullable
        public final String getHelpLink() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-711403510") ? (String) iSurgeon.surgeon$dispatch("-711403510", new Object[]{this}) : this.helpLink;
        }

        @Nullable
        public final Hints getHints() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1600716365") ? (Hints) iSurgeon.surgeon$dispatch("-1600716365", new Object[]{this}) : this.hints;
        }

        @Nullable
        public final HistoryLink getHistoryLink() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1916249075") ? (HistoryLink) iSurgeon.surgeon$dispatch("1916249075", new Object[]{this}) : this.historyLink;
        }

        @Nullable
        public final String getTitle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1989757887") ? (String) iSurgeon.surgeon$dispatch("1989757887", new Object[]{this}) : this.title;
        }

        public final void setAmountString(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-447360218")) {
                iSurgeon.surgeon$dispatch("-447360218", new Object[]{this, str});
            } else {
                this.amountString = str;
            }
        }

        public final void setAmountTitle(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1151657743")) {
                iSurgeon.surgeon$dispatch("1151657743", new Object[]{this, str});
            } else {
                this.amountTitle = str;
            }
        }

        public final void setHelpImageUrl(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1315785542")) {
                iSurgeon.surgeon$dispatch("-1315785542", new Object[]{this, str});
            } else {
                this.helpImageUrl = str;
            }
        }

        public final void setHelpLink(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-461000172")) {
                iSurgeon.surgeon$dispatch("-461000172", new Object[]{this, str});
            } else {
                this.helpLink = str;
            }
        }

        public final void setHints(@Nullable Hints hints) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1038622435")) {
                iSurgeon.surgeon$dispatch("1038622435", new Object[]{this, hints});
            } else {
                this.hints = hints;
            }
        }

        public final void setHistoryLink(@Nullable HistoryLink historyLink) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "315102431")) {
                iSurgeon.surgeon$dispatch("315102431", new Object[]{this, historyLink});
            } else {
                this.historyLink = historyLink;
            }
        }

        public final void setTitle(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-250647401")) {
                iSurgeon.surgeon$dispatch("-250647401", new Object[]{this, str});
            } else {
                this.title = str;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/aliexpress/w/library/page/home/bean/PADDueAmountBean$Hints;", "Ljava/io/Serializable;", "()V", "color", "", "getColor", "()Ljava/lang/String;", "setColor", "(Ljava/lang/String;)V", "text", "getText", "setText", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Hints implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private String color;

        @Nullable
        private String text;

        @Nullable
        public final String getColor() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-895391249") ? (String) iSurgeon.surgeon$dispatch("-895391249", new Object[]{this}) : this.color;
        }

        @Nullable
        public final String getText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1079622167") ? (String) iSurgeon.surgeon$dispatch("1079622167", new Object[]{this}) : this.text;
        }

        public final void setColor(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "504042599")) {
                iSurgeon.surgeon$dispatch("504042599", new Object[]{this, str});
            } else {
                this.color = str;
            }
        }

        public final void setText(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1184207961")) {
                iSurgeon.surgeon$dispatch("-1184207961", new Object[]{this, str});
            } else {
                this.text = str;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/w/library/page/home/bean/PADDueAmountBean$HistoryLink;", "Ljava/io/Serializable;", "()V", "color", "", "getColor", "()Ljava/lang/String;", "setColor", "(Ljava/lang/String;)V", "link", "getLink", "setLink", "text", "getText", "setText", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class HistoryLink implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private String color;

        @Nullable
        private String link;

        @Nullable
        private String text;

        @Nullable
        public final String getColor() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1580074287") ? (String) iSurgeon.surgeon$dispatch("-1580074287", new Object[]{this}) : this.color;
        }

        @Nullable
        public final String getLink() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1134393534") ? (String) iSurgeon.surgeon$dispatch("-1134393534", new Object[]{this}) : this.link;
        }

        @Nullable
        public final String getText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "641893621") ? (String) iSurgeon.surgeon$dispatch("641893621", new Object[]{this}) : this.text;
        }

        public final void setColor(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "753704901")) {
                iSurgeon.surgeon$dispatch("753704901", new Object[]{this, str});
            } else {
                this.color = str;
            }
        }

        public final void setLink(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1099217956")) {
                iSurgeon.surgeon$dispatch("-1099217956", new Object[]{this, str});
            } else {
                this.link = str;
            }
        }

        public final void setText(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1868890999")) {
                iSurgeon.surgeon$dispatch("-1868890999", new Object[]{this, str});
            } else {
                this.text = str;
            }
        }
    }

    @Nullable
    public final CreditAssetResp getCreditAssetResp() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1168983696") ? (CreditAssetResp) iSurgeon.surgeon$dispatch("-1168983696", new Object[]{this}) : this.creditAssetResp;
    }

    @Nullable
    public final String getPromotionId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1644710686") ? (String) iSurgeon.surgeon$dispatch("-1644710686", new Object[]{this}) : this.promotionId;
    }

    @Nullable
    public final String getPromotionText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1734557452") ? (String) iSurgeon.surgeon$dispatch("-1734557452", new Object[]{this}) : this.promotionText;
    }

    @Nullable
    public final Map<String, String> getUtParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-583685570") ? (Map) iSurgeon.surgeon$dispatch("-583685570", new Object[]{this}) : this.utParams;
    }

    public final void setCreditAssetResp(@Nullable CreditAssetResp creditAssetResp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-978940752")) {
            iSurgeon.surgeon$dispatch("-978940752", new Object[]{this, creditAssetResp});
        } else {
            this.creditAssetResp = creditAssetResp;
        }
    }

    public final void setPromotionId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1746374956")) {
            iSurgeon.surgeon$dispatch("-1746374956", new Object[]{this, str});
        } else {
            this.promotionId = str;
        }
    }

    public final void setPromotionText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "194630146")) {
            iSurgeon.surgeon$dispatch("194630146", new Object[]{this, str});
        } else {
            this.promotionText = str;
        }
    }

    public final void setUtParams(@Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1325401432")) {
            iSurgeon.surgeon$dispatch("-1325401432", new Object[]{this, map});
        } else {
            this.utParams = map;
        }
    }
}
