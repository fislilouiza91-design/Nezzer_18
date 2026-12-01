package com.aliexpress.w.library.page.home.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/aliexpress/w/library/page/home/bean/AutoPaymentCardBean;", "Ljava/io/Serializable;", "()V", "cardImageUrl", "", "getCardImageUrl", "()Ljava/lang/String;", "setCardImageUrl", "(Ljava/lang/String;)V", "cardNumber", "getCardNumber", "setCardNumber", "changeLink", "Lcom/aliexpress/w/library/page/home/bean/AutoPaymentCardBean$ChangeLink;", "getChangeLink", "()Lcom/aliexpress/w/library/page/home/bean/AutoPaymentCardBean$ChangeLink;", "setChangeLink", "(Lcom/aliexpress/w/library/page/home/bean/AutoPaymentCardBean$ChangeLink;)V", "title", "getTitle", "setTitle", "ChangeLink", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AutoPaymentCardBean implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String cardImageUrl;

    @Nullable
    private String cardNumber;

    @Nullable
    private ChangeLink changeLink;

    @Nullable
    private String title;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/w/library/page/home/bean/AutoPaymentCardBean$ChangeLink;", "Ljava/io/Serializable;", "()V", "color", "", "getColor", "()Ljava/lang/String;", "setColor", "(Ljava/lang/String;)V", "link", "getLink", "setLink", "text", "getText", "setText", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ChangeLink implements Serializable {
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
            return InstrumentAPI.support(iSurgeon, "2044330517") ? (String) iSurgeon.surgeon$dispatch("2044330517", new Object[]{this}) : this.color;
        }

        @Nullable
        public final String getLink() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1017477250") ? (String) iSurgeon.surgeon$dispatch("-1017477250", new Object[]{this}) : this.link;
        }

        @Nullable
        public final String getText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "758809905") ? (String) iSurgeon.surgeon$dispatch("758809905", new Object[]{this}) : this.text;
        }

        public final void setColor(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1441104129")) {
                iSurgeon.surgeon$dispatch("1441104129", new Object[]{this, str});
            } else {
                this.color = str;
            }
        }

        public final void setLink(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1769780448")) {
                iSurgeon.surgeon$dispatch("-1769780448", new Object[]{this, str});
            } else {
                this.link = str;
            }
        }

        public final void setText(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1755513805")) {
                iSurgeon.surgeon$dispatch("1755513805", new Object[]{this, str});
            } else {
                this.text = str;
            }
        }
    }

    @Nullable
    public final String getCardImageUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1990719854") ? (String) iSurgeon.surgeon$dispatch("-1990719854", new Object[]{this}) : this.cardImageUrl;
    }

    @Nullable
    public final String getCardNumber() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1577673735") ? (String) iSurgeon.surgeon$dispatch("1577673735", new Object[]{this}) : this.cardNumber;
    }

    @Nullable
    public final ChangeLink getChangeLink() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1081937074") ? (ChangeLink) iSurgeon.surgeon$dispatch("1081937074", new Object[]{this}) : this.changeLink;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1585616896") ? (String) iSurgeon.surgeon$dispatch("-1585616896", new Object[]{this}) : this.title;
    }

    public final void setCardImageUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1184892276")) {
            iSurgeon.surgeon$dispatch("-1184892276", new Object[]{this, str});
        } else {
            this.cardImageUrl = str;
        }
    }

    public final void setCardNumber(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-446637897")) {
            iSurgeon.surgeon$dispatch("-446637897", new Object[]{this, str});
        } else {
            this.cardNumber = str;
        }
    }

    public final void setChangeLink(@Nullable ChangeLink changeLink) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "954191008")) {
            iSurgeon.surgeon$dispatch("954191008", new Object[]{this, changeLink});
        } else {
            this.changeLink = changeLink;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "581884022")) {
            iSurgeon.surgeon$dispatch("581884022", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }
}
