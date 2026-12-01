package com.alibaba.sky.auth.user.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011J>\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/alibaba/sky/auth/user/pojo/PhoneSendValidateCodeResult;", "Ljava/io/Serializable;", "code", InitSecurityBridge.BLANK_STRING, "codeInfo", InitSecurityBridge.BLANK_STRING, "returnObject", "success", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCodeInfo", "()Ljava/lang/String;", "getReturnObject", "getSuccess", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/alibaba/sky/auth/user/pojo/PhoneSendValidateCodeResult;", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", "toString", "SkyAuth_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class PhoneSendValidateCodeResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final Integer code;

    @Nullable
    private final String codeInfo;

    @Nullable
    private final String returnObject;

    @Nullable
    private final Boolean success;

    public PhoneSendValidateCodeResult(@Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable Boolean bool) {
        this.code = num;
        this.codeInfo = str;
        this.returnObject = str2;
        this.success = bool;
    }

    public static /* synthetic */ PhoneSendValidateCodeResult copy$default(PhoneSendValidateCodeResult phoneSendValidateCodeResult, Integer num, String str, String str2, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            num = phoneSendValidateCodeResult.code;
        }
        if ((i & 2) != 0) {
            str = phoneSendValidateCodeResult.codeInfo;
        }
        if ((i & 4) != 0) {
            str2 = phoneSendValidateCodeResult.returnObject;
        }
        if ((i & 8) != 0) {
            bool = phoneSendValidateCodeResult.success;
        }
        return phoneSendValidateCodeResult.copy(num, str, str2, bool);
    }

    @Nullable
    public final Integer component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-491972670") ? (Integer) iSurgeon.surgeon$dispatch("-491972670", new Object[]{this}) : this.code;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1759015462") ? (String) iSurgeon.surgeon$dispatch("1759015462", new Object[]{this}) : this.codeInfo;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1970366375") ? (String) iSurgeon.surgeon$dispatch("1970366375", new Object[]{this}) : this.returnObject;
    }

    @Nullable
    public final Boolean component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-875185675") ? (Boolean) iSurgeon.surgeon$dispatch("-875185675", new Object[]{this}) : this.success;
    }

    @NotNull
    public final PhoneSendValidateCodeResult copy(@Nullable Integer code, @Nullable String codeInfo, @Nullable String returnObject, @Nullable Boolean success) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-253333486") ? (PhoneSendValidateCodeResult) iSurgeon.surgeon$dispatch("-253333486", new Object[]{this, code, codeInfo, returnObject, success}) : new PhoneSendValidateCodeResult(code, codeInfo, returnObject, success);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-19420816")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-19420816", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhoneSendValidateCodeResult)) {
            return false;
        }
        PhoneSendValidateCodeResult phoneSendValidateCodeResult = (PhoneSendValidateCodeResult) other;
        return i.a(this.code, phoneSendValidateCodeResult.code) && i.a(this.codeInfo, phoneSendValidateCodeResult.codeInfo) && i.a(this.returnObject, phoneSendValidateCodeResult.returnObject) && i.a(this.success, phoneSendValidateCodeResult.success);
    }

    @Nullable
    public final Integer getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1402773409") ? (Integer) iSurgeon.surgeon$dispatch("-1402773409", new Object[]{this}) : this.code;
    }

    @Nullable
    public final String getCodeInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-958202954") ? (String) iSurgeon.surgeon$dispatch("-958202954", new Object[]{this}) : this.codeInfo;
    }

    @Nullable
    public final String getReturnObject() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1191718390") ? (String) iSurgeon.surgeon$dispatch("-1191718390", new Object[]{this}) : this.returnObject;
    }

    @Nullable
    public final Boolean getSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "571741887") ? (Boolean) iSurgeon.surgeon$dispatch("571741887", new Object[]{this}) : this.success;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-918258393")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-918258393", new Object[]{this})).intValue();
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

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "509630909")) {
            return (String) iSurgeon.surgeon$dispatch("509630909", new Object[]{this});
        }
        return "PhoneSendValidateCodeResult(code=" + this.code + ", codeInfo=" + this.codeInfo + ", returnObject=" + this.returnObject + ", success=" + this.success + ')';
    }
}
