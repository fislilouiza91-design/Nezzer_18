package com.aliexpress.module.shippingaddress.form.component.utils;

import android.text.TextUtils;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0012\u001a\u00020\u0013R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR \u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR \u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/module/shippingaddress/form/component/utils/ServerReg;", "Ljava/io/Serializable;", "()V", "reg", "", "getReg", "()Ljava/lang/String;", "setReg", "(Ljava/lang/String;)V", "regOpts", "getRegOpts", "setRegOpts", "result", "getResult", "setResult", "textTransform", "getTextTransform", "setTextTransform", "isValid", "", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public final class ServerReg implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JSONField(name = "reg")
    @Nullable
    private String reg;

    @JSONField(name = "regOpts")
    @Nullable
    private String regOpts;

    @JSONField(name = "result")
    @Nullable
    private String result;

    @JSONField(name = "result")
    @Nullable
    private String textTransform;

    @Nullable
    public final String getReg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1995117646") ? (String) iSurgeon.surgeon$dispatch("1995117646", new Object[]{this}) : this.reg;
    }

    @Nullable
    public final String getRegOpts() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2083711218") ? (String) iSurgeon.surgeon$dispatch("-2083711218", new Object[]{this}) : this.regOpts;
    }

    @Nullable
    public final String getResult() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2060391193") ? (String) iSurgeon.surgeon$dispatch("2060391193", new Object[]{this}) : this.result;
    }

    @Nullable
    public final String getTextTransform() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1956676153") ? (String) iSurgeon.surgeon$dispatch("1956676153", new Object[]{this}) : this.textTransform;
    }

    public final boolean isValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1784234132") ? ((Boolean) iSurgeon.surgeon$dispatch("-1784234132", new Object[]{this})).booleanValue() : true ^ TextUtils.isEmpty(this.reg);
    }

    public final void setReg(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1157314328")) {
            iSurgeon.surgeon$dispatch("-1157314328", new Object[]{this, str});
        } else {
            this.reg = str;
        }
    }

    public final void setRegOpts(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1786791896")) {
            iSurgeon.surgeon$dispatch("-1786791896", new Object[]{this, str});
        } else {
            this.regOpts = str;
        }
    }

    public final void setResult(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1947474459")) {
            iSurgeon.surgeon$dispatch("-1947474459", new Object[]{this, str});
        } else {
            this.result = str;
        }
    }

    public final void setTextTransform(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1341245091")) {
            iSurgeon.surgeon$dispatch("-1341245091", new Object[]{this, str});
        } else {
            this.textTransform = str;
        }
    }
}
