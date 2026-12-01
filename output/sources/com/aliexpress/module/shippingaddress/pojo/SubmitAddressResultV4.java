package com.aliexpress.module.shippingaddress.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.pojo.MailingAddress;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/aliexpress/module/shippingaddress/pojo/SubmitAddressResultV4;", "Ljava/io/Serializable;", "()V", "dialogData", "Lcom/aliexpress/module/shippingaddress/pojo/DialogData;", "getDialogData", "()Lcom/aliexpress/module/shippingaddress/pojo/DialogData;", "setDialogData", "(Lcom/aliexpress/module/shippingaddress/pojo/DialogData;)V", "errorMessage", "", "getErrorMessage", "()Ljava/lang/String;", "setErrorMessage", "(Ljava/lang/String;)V", "newAddress", "Lcom/aliexpress/framework/pojo/MailingAddress;", "getNewAddress", "()Lcom/aliexpress/framework/pojo/MailingAddress;", "setNewAddress", "(Lcom/aliexpress/framework/pojo/MailingAddress;)V", "success", "", "getSuccess", "()Ljava/lang/Boolean;", "setSuccess", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "ultronProtocol", "getUltronProtocol", "setUltronProtocol", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public final class SubmitAddressResultV4 implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private DialogData dialogData;

    @Nullable
    private String errorMessage;

    @Nullable
    private MailingAddress newAddress;

    @Nullable
    private Boolean success = Boolean.FALSE;

    @Nullable
    private String ultronProtocol;

    @Nullable
    public final DialogData getDialogData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "930591799") ? (DialogData) iSurgeon.surgeon$dispatch("930591799", new Object[]{this}) : this.dialogData;
    }

    @Nullable
    public final String getErrorMessage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2091347609") ? (String) iSurgeon.surgeon$dispatch("-2091347609", new Object[]{this}) : this.errorMessage;
    }

    @Nullable
    public final MailingAddress getNewAddress() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1441942867") ? (MailingAddress) iSurgeon.surgeon$dispatch("-1441942867", new Object[]{this}) : this.newAddress;
    }

    @Nullable
    public final Boolean getSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1384441932") ? (Boolean) iSurgeon.surgeon$dispatch("1384441932", new Object[]{this}) : this.success;
    }

    @Nullable
    public final String getUltronProtocol() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "70041460") ? (String) iSurgeon.surgeon$dispatch("70041460", new Object[]{this}) : this.ultronProtocol;
    }

    public final void setDialogData(@Nullable DialogData dialogData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1157255239")) {
            iSurgeon.surgeon$dispatch("1157255239", new Object[]{this, dialogData});
        } else {
            this.dialogData = dialogData;
        }
    }

    public final void setErrorMessage(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-9385385")) {
            iSurgeon.surgeon$dispatch("-9385385", new Object[]{this, str});
        } else {
            this.errorMessage = str;
        }
    }

    public final void setNewAddress(@Nullable MailingAddress mailingAddress) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1623501997")) {
            iSurgeon.surgeon$dispatch("-1623501997", new Object[]{this, mailingAddress});
        } else {
            this.newAddress = mailingAddress;
        }
    }

    public final void setSuccess(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "116510930")) {
            iSurgeon.surgeon$dispatch("116510930", new Object[]{this, bool});
        } else {
            this.success = bool;
        }
    }

    public final void setUltronProtocol(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1240788758")) {
            iSurgeon.surgeon$dispatch("-1240788758", new Object[]{this, str});
        } else {
            this.ultronProtocol = str;
        }
    }
}
