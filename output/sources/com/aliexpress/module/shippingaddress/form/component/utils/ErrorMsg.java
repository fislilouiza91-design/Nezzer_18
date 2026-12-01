package com.aliexpress.module.shippingaddress.form.component.utils;

import android.text.TextUtils;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0004H\u0007J\b\u0010\u0010\u001a\u00020\u0011H\u0007R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR \u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/module/shippingaddress/form/component/utils/ErrorMsg;", "Ljava/io/Serializable;", "()V", "errorCode", "", "getErrorCode", "()Ljava/lang/String;", "setErrorCode", "(Ljava/lang/String;)V", "errorMessage", "getErrorMessage", "setErrorMessage", "name", "getName", "setName", "getExistErrorCode", "isValid", "", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public final class ErrorMsg implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JSONField(name = "errorCode")
    @Nullable
    private String errorCode;

    @JSONField(name = "errorMessage")
    @Nullable
    private String errorMessage;

    @JSONField(name = "name")
    @Nullable
    private String name;

    @Nullable
    public final String getErrorCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1655576463") ? (String) iSurgeon.surgeon$dispatch("-1655576463", new Object[]{this}) : this.errorCode;
    }

    @Nullable
    public final String getErrorMessage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "187281529") ? (String) iSurgeon.surgeon$dispatch("187281529", new Object[]{this}) : this.errorMessage;
    }

    @JSONField(deserialize = false, serialize = false)
    @NotNull
    public final String getExistErrorCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1908408008")) {
            return (String) iSurgeon.surgeon$dispatch("-1908408008", new Object[]{this});
        }
        String str = this.errorCode;
        return str != null ? str : "unknownCode";
    }

    @Nullable
    public final String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1644597467") ? (String) iSurgeon.surgeon$dispatch("-1644597467", new Object[]{this}) : this.name;
    }

    @JSONField(deserialize = false, serialize = false)
    public final boolean isValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1237300402") ? ((Boolean) iSurgeon.surgeon$dispatch("-1237300402", new Object[]{this})).booleanValue() : true ^ TextUtils.isEmpty(this.errorMessage);
    }

    public final void setErrorCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1748467675")) {
            iSurgeon.surgeon$dispatch("-1748467675", new Object[]{this, str});
        } else {
            this.errorCode = str;
        }
    }

    public final void setErrorMessage(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1908641157")) {
            iSurgeon.surgeon$dispatch("1908641157", new Object[]{this, str});
        } else {
            this.errorMessage = str;
        }
    }

    public final void setName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "264329305")) {
            iSurgeon.surgeon$dispatch("264329305", new Object[]{this, str});
        } else {
            this.name = str;
        }
    }
}
