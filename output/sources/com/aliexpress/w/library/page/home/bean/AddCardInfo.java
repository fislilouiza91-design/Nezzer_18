package com.aliexpress.w.library.page.home.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/aliexpress/w/library/page/home/bean/AddCardInfo;", "Ljava/io/Serializable;", "()V", "cardCount", "", "getCardCount", "()I", "setCardCount", "(I)V", "enable", "", "getEnable", "()Ljava/lang/Boolean;", "setEnable", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "icon", "", "getIcon", "()Ljava/lang/String;", "setIcon", "(Ljava/lang/String;)V", "redirectUrl", "getRedirectUrl", "setRedirectUrl", "title", "getTitle", "setTitle", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AddCardInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private int cardCount;

    @Nullable
    private Boolean enable;

    @Nullable
    private String icon;

    @Nullable
    private String redirectUrl;

    @Nullable
    private String title;

    public final int getCardCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "60821476") ? ((Integer) iSurgeon.surgeon$dispatch("60821476", new Object[]{this})).intValue() : this.cardCount;
    }

    @Nullable
    public final Boolean getEnable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-908205580") ? (Boolean) iSurgeon.surgeon$dispatch("-908205580", new Object[]{this}) : this.enable;
    }

    @Nullable
    public final String getIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-869344257") ? (String) iSurgeon.surgeon$dispatch("-869344257", new Object[]{this}) : this.icon;
    }

    @Nullable
    public final String getRedirectUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "931128739") ? (String) iSurgeon.surgeon$dispatch("931128739", new Object[]{this}) : this.redirectUrl;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "466262856") ? (String) iSurgeon.surgeon$dispatch("466262856", new Object[]{this}) : this.title;
    }

    public final void setCardCount(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "54052774")) {
            iSurgeon.surgeon$dispatch("54052774", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.cardCount = i12;
        }
    }

    public final void setEnable(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "324956354")) {
            iSurgeon.surgeon$dispatch("324956354", new Object[]{this, bool});
        } else {
            this.enable = bool;
        }
    }

    public final void setIcon(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1472624961")) {
            iSurgeon.surgeon$dispatch("-1472624961", new Object[]{this, str});
        } else {
            this.icon = str;
        }
    }

    public final void setRedirectUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "795235891")) {
            iSurgeon.surgeon$dispatch("795235891", new Object[]{this, str});
        } else {
            this.redirectUrl = str;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-234353106")) {
            iSurgeon.surgeon$dispatch("-234353106", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }
}
