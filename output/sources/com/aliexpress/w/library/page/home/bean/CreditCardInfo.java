package com.aliexpress.w.library.page.home.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010\u000fR\u001c\u0010%\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\r\"\u0004\b'\u0010\u000fR\u001a\u0010(\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001f\"\u0004\b)\u0010!¨\u0006*"}, d2 = {"Lcom/aliexpress/w/library/page/home/bean/CreditCardInfo;", "Ljava/io/Serializable;", "()V", "buttons", "", "Lcom/aliexpress/w/library/page/home/bean/CreditCardOperations;", "getButtons", "()Ljava/util/List;", "setButtons", "(Ljava/util/List;)V", "cardBrand", "", "getCardBrand", "()Ljava/lang/String;", "setCardBrand", "(Ljava/lang/String;)V", "cardNumber", "getCardNumber", "setCardNumber", "cardToken", "getCardToken", "setCardToken", "cardType", "getCardType", "setCardType", "desc", "getDesc", "setDesc", "enable", "", "getEnable", "()Z", "setEnable", "(Z)V", "expireDate", "getExpireDate", "setExpireDate", "extraParams", "getExtraParams", "setExtraParams", "isExpired", "setExpired", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CreditCardInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private List<CreditCardOperations> buttons;

    @Nullable
    private String cardBrand;

    @Nullable
    private String cardNumber;

    @Nullable
    private String cardToken;

    @Nullable
    private String cardType;

    @Nullable
    private String desc;
    private boolean enable = true;

    @Nullable
    private String expireDate;

    @Nullable
    private String extraParams;
    private boolean isExpired;

    @Nullable
    public final List<CreditCardOperations> getButtons() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1105644934") ? (List) iSurgeon.surgeon$dispatch("-1105644934", new Object[]{this}) : this.buttons;
    }

    @Nullable
    public final String getCardBrand() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1606722089") ? (String) iSurgeon.surgeon$dispatch("1606722089", new Object[]{this}) : this.cardBrand;
    }

    @Nullable
    public final String getCardNumber() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "565111581") ? (String) iSurgeon.surgeon$dispatch("565111581", new Object[]{this}) : this.cardNumber;
    }

    @Nullable
    public final String getCardToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1616602011") ? (String) iSurgeon.surgeon$dispatch("1616602011", new Object[]{this}) : this.cardToken;
    }

    @Nullable
    public final String getCardType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-578041138") ? (String) iSurgeon.surgeon$dispatch("-578041138", new Object[]{this}) : this.cardType;
    }

    @Nullable
    public final String getDesc() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "247033333") ? (String) iSurgeon.surgeon$dispatch("247033333", new Object[]{this}) : this.desc;
    }

    public final boolean getEnable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-805534691") ? ((Boolean) iSurgeon.surgeon$dispatch("-805534691", new Object[]{this})).booleanValue() : this.enable;
    }

    @Nullable
    public final String getExpireDate() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1387009007") ? (String) iSurgeon.surgeon$dispatch("-1387009007", new Object[]{this}) : this.expireDate;
    }

    @Nullable
    public final String getExtraParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1559143864") ? (String) iSurgeon.surgeon$dispatch("-1559143864", new Object[]{this}) : this.extraParams;
    }

    public final boolean isExpired() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1172738747") ? ((Boolean) iSurgeon.surgeon$dispatch("1172738747", new Object[]{this})).booleanValue() : this.isExpired;
    }

    public final void setButtons(@Nullable List<CreditCardOperations> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-813307606")) {
            iSurgeon.surgeon$dispatch("-813307606", new Object[]{this, list});
        } else {
            this.buttons = list;
        }
    }

    public final void setCardBrand(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "598539629")) {
            iSurgeon.surgeon$dispatch("598539629", new Object[]{this, str});
        } else {
            this.cardBrand = str;
        }
    }

    public final void setCardNumber(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1771293599")) {
            iSurgeon.surgeon$dispatch("-1771293599", new Object[]{this, str});
        } else {
            this.cardNumber = str;
        }
    }

    public final void setCardToken(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "904817211")) {
            iSurgeon.surgeon$dispatch("904817211", new Object[]{this, str});
        } else {
            this.cardToken = str;
        }
    }

    public final void setCardType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-621733936")) {
            iSurgeon.surgeon$dispatch("-621733936", new Object[]{this, str});
        } else {
            this.cardType = str;
        }
    }

    public final void setDesc(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1224658039")) {
            iSurgeon.surgeon$dispatch("-1224658039", new Object[]{this, str});
        } else {
            this.desc = str;
        }
    }

    public final void setEnable(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1572405223")) {
            iSurgeon.surgeon$dispatch("1572405223", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.enable = z12;
        }
    }

    public final void setExpireDate(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2137477613")) {
            iSurgeon.surgeon$dispatch("2137477613", new Object[]{this, str});
        } else {
            this.expireDate = str;
        }
    }

    public final void setExpired(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1408433825")) {
            iSurgeon.surgeon$dispatch("-1408433825", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isExpired = z12;
        }
    }

    public final void setExtraParams(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "906196526")) {
            iSurgeon.surgeon$dispatch("906196526", new Object[]{this, str});
        } else {
            this.extraParams = str;
        }
    }
}
