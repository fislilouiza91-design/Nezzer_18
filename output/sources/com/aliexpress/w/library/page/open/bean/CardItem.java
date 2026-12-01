package com.aliexpress.w.library.page.open.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/w/library/page/open/bean/CardItem;", "Ljava/io/Serializable;", "()V", "cardBrand", "", "getCardBrand", "()Ljava/lang/String;", "setCardBrand", "(Ljava/lang/String;)V", "cardToken", "getCardToken", "setCardToken", "desc", "getDesc", "setDesc", "hashCode", "getHashCode", "setHashCode", "icon", "getIcon", "setIcon", "maskedCardNo", "getMaskedCardNo", "setMaskedCardNo", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CardItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String cardBrand;

    @Nullable
    private String cardToken;

    @Nullable
    private String desc;

    @Nullable
    private String hashCode;

    @Nullable
    private String icon;

    @Nullable
    private String maskedCardNo;

    @Nullable
    public final String getCardBrand() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2135747936") ? (String) iSurgeon.surgeon$dispatch("-2135747936", new Object[]{this}) : this.cardBrand;
    }

    @Nullable
    public final String getCardToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2125868014") ? (String) iSurgeon.surgeon$dispatch("-2125868014", new Object[]{this}) : this.cardToken;
    }

    @Nullable
    public final String getDesc() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "430329630") ? (String) iSurgeon.surgeon$dispatch("430329630", new Object[]{this}) : this.desc;
    }

    @Nullable
    public final String getHashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-842898776") ? (String) iSurgeon.surgeon$dispatch("-842898776", new Object[]{this}) : this.hashCode;
    }

    @Nullable
    public final String getIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-507082490") ? (String) iSurgeon.surgeon$dispatch("-507082490", new Object[]{this}) : this.icon;
    }

    @Nullable
    public final String getMaskedCardNo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "323665001") ? (String) iSurgeon.surgeon$dispatch("323665001", new Object[]{this}) : this.maskedCardNo;
    }

    public final void setCardBrand(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "546085846")) {
            iSurgeon.surgeon$dispatch("546085846", new Object[]{this, str});
        } else {
            this.cardBrand = str;
        }
    }

    public final void setCardToken(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "852363428")) {
            iSurgeon.surgeon$dispatch("852363428", new Object[]{this, str});
        } else {
            this.cardToken = str;
        }
    }

    public final void setDesc(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "162559872")) {
            iSurgeon.surgeon$dispatch("162559872", new Object[]{this, str});
        } else {
            this.desc = str;
        }
    }

    public final void setHashCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-242386122")) {
            iSurgeon.surgeon$dispatch("-242386122", new Object[]{this, str});
        } else {
            this.hashCode = str;
        }
    }

    public final void setIcon(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1167555224")) {
            iSurgeon.surgeon$dispatch("1167555224", new Object[]{this, str});
        } else {
            this.icon = str;
        }
    }

    public final void setMaskedCardNo(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1841561493")) {
            iSurgeon.surgeon$dispatch("1841561493", new Object[]{this, str});
        } else {
            this.maskedCardNo = str;
        }
    }
}
