package com.alibaba.sky.auth.user.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016J>\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006$"}, d2 = {"Lcom/alibaba/sky/auth/user/pojo/RegisterValidatorCheckResult;", InitSecurityBridge.BLANK_STRING, "code", InitSecurityBridge.BLANK_STRING, "codeInfo", InitSecurityBridge.BLANK_STRING, "returnObject", "success", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getCode", "()Ljava/lang/Integer;", "setCode", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getCodeInfo", "()Ljava/lang/String;", "setCodeInfo", "(Ljava/lang/String;)V", "getReturnObject", "setReturnObject", "getSuccess", "()Ljava/lang/Boolean;", "setSuccess", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/alibaba/sky/auth/user/pojo/RegisterValidatorCheckResult;", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, "hashCode", "toString", "SkyAuth_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class RegisterValidatorCheckResult {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private Integer code;

    @Nullable
    private String codeInfo;

    @Nullable
    private String returnObject;

    @Nullable
    private Boolean success;

    public RegisterValidatorCheckResult(@Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable Boolean bool) {
        this.code = num;
        this.codeInfo = str;
        this.returnObject = str2;
        this.success = bool;
    }

    public static /* synthetic */ RegisterValidatorCheckResult copy$default(RegisterValidatorCheckResult registerValidatorCheckResult, Integer num, String str, String str2, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            num = registerValidatorCheckResult.code;
        }
        if ((i & 2) != 0) {
            str = registerValidatorCheckResult.codeInfo;
        }
        if ((i & 4) != 0) {
            str2 = registerValidatorCheckResult.returnObject;
        }
        if ((i & 8) != 0) {
            bool = registerValidatorCheckResult.success;
        }
        return registerValidatorCheckResult.copy(num, str, str2, bool);
    }

    @Nullable
    public final Integer component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1870117472") ? (Integer) iSurgeon.surgeon$dispatch("-1870117472", new Object[]{this}) : this.code;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-502198136") ? (String) iSurgeon.surgeon$dispatch("-502198136", new Object[]{this}) : this.codeInfo;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-290847223") ? (String) iSurgeon.surgeon$dispatch("-290847223", new Object[]{this}) : this.returnObject;
    }

    @Nullable
    public final Boolean component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2041636819") ? (Boolean) iSurgeon.surgeon$dispatch("2041636819", new Object[]{this}) : this.success;
    }

    @NotNull
    public final RegisterValidatorCheckResult copy(@Nullable Integer code, @Nullable String codeInfo, @Nullable String returnObject, @Nullable Boolean success) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-407525834") ? (RegisterValidatorCheckResult) iSurgeon.surgeon$dispatch("-407525834", new Object[]{this, code, codeInfo, returnObject, success}) : new RegisterValidatorCheckResult(code, codeInfo, returnObject, success);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "432043598")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("432043598", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterValidatorCheckResult)) {
            return false;
        }
        RegisterValidatorCheckResult registerValidatorCheckResult = (RegisterValidatorCheckResult) other;
        return i.a(this.code, registerValidatorCheckResult.code) && i.a(this.codeInfo, registerValidatorCheckResult.codeInfo) && i.a(this.returnObject, registerValidatorCheckResult.returnObject) && i.a(this.success, registerValidatorCheckResult.success);
    }

    @Nullable
    public final Integer getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-292278463") ? (Integer) iSurgeon.surgeon$dispatch("-292278463", new Object[]{this}) : this.code;
    }

    @Nullable
    public final String getCodeInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1958619540") ? (String) iSurgeon.surgeon$dispatch("1958619540", new Object[]{this}) : this.codeInfo;
    }

    @Nullable
    public final String getReturnObject() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2018713368") ? (String) iSurgeon.surgeon$dispatch("-2018713368", new Object[]{this}) : this.returnObject;
    }

    @Nullable
    public final Boolean getSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-806402915") ? (Boolean) iSurgeon.surgeon$dispatch("-806402915", new Object[]{this}) : this.success;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1100036603")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1100036603", new Object[]{this})).intValue();
        }
        Integer num = this.code;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.codeInfo;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.returnObject;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.success;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final void setCode(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1978022999")) {
            iSurgeon.surgeon$dispatch("-1978022999", new Object[]{this, num});
        } else {
            this.code = num;
        }
    }

    public final void setCodeInfo(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "705335754")) {
            iSurgeon.surgeon$dispatch("705335754", new Object[]{this, str});
        } else {
            this.codeInfo = str;
        }
    }

    public final void setReturnObject(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2052691210")) {
            iSurgeon.surgeon$dispatch("-2052691210", new Object[]{this, str});
        } else {
            this.returnObject = str;
        }
    }

    public final void setSuccess(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "919797409")) {
            iSurgeon.surgeon$dispatch("919797409", new Object[]{this, bool});
        } else {
            this.success = bool;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1620125855")) {
            return (String) iSurgeon.surgeon$dispatch("1620125855", new Object[]{this});
        }
        return "RegisterValidatorCheckResult(code=" + this.code + ", codeInfo=" + this.codeInfo + ", returnObject=" + this.returnObject + ", success=" + this.success + ')';
    }
}
