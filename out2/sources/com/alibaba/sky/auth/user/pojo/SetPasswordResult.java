package com.alibaba.sky.auth.user.pojo;

import androidx.credentials.d1;
import androidx.recyclerview.widget.c;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J.\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/alibaba/sky/auth/user/pojo/SetPasswordResult;", "Ljava/io/Serializable;", "code", InitSecurityBridge.BLANK_STRING, "codeInfo", InitSecurityBridge.BLANK_STRING, "success", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/Integer;Ljava/lang/String;Z)V", "getCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCodeInfo", "()Ljava/lang/String;", "getSuccess", "()Z", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Z)Lcom/alibaba/sky/auth/user/pojo/SetPasswordResult;", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", "toString", "SkyAuth_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class SetPasswordResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final Integer code;

    @NotNull
    private final String codeInfo;
    private final boolean success;

    public SetPasswordResult(@Nullable Integer num, @NotNull String str, boolean z) {
        i.f(str, "codeInfo");
        this.code = num;
        this.codeInfo = str;
        this.success = z;
    }

    public static /* synthetic */ SetPasswordResult copy$default(SetPasswordResult setPasswordResult, Integer num, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            num = setPasswordResult.code;
        }
        if ((i & 2) != 0) {
            str = setPasswordResult.codeInfo;
        }
        if ((i & 4) != 0) {
            z = setPasswordResult.success;
        }
        return setPasswordResult.copy(num, str, z);
    }

    @Nullable
    public final Integer component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1406522178") ? (Integer) iSurgeon.surgeon$dispatch("-1406522178", new Object[]{this}) : this.code;
    }

    @NotNull
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1457074774") ? (String) iSurgeon.surgeon$dispatch("-1457074774", new Object[]{this}) : this.codeInfo;
    }

    public final boolean component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1717403161") ? ((Boolean) iSurgeon.surgeon$dispatch("1717403161", new Object[]{this})).booleanValue() : this.success;
    }

    @NotNull
    public final SetPasswordResult copy(@Nullable Integer code, @NotNull String codeInfo, boolean success) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "301578657")) {
            return (SetPasswordResult) iSurgeon.surgeon$dispatch("301578657", new Object[]{this, code, codeInfo, Boolean.valueOf(success)});
        }
        i.f(codeInfo, "codeInfo");
        return new SetPasswordResult(code, codeInfo, success);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "188652652")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("188652652", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof SetPasswordResult)) {
            return false;
        }
        SetPasswordResult setPasswordResult = (SetPasswordResult) other;
        return i.a(this.code, setPasswordResult.code) && i.a(this.codeInfo, setPasswordResult.codeInfo) && this.success == setPasswordResult.success;
    }

    @Nullable
    public final Integer getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "752536803") ? (Integer) iSurgeon.surgeon$dispatch("752536803", new Object[]{this}) : this.code;
    }

    @NotNull
    public final String getCodeInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1872752462") ? (String) iSurgeon.surgeon$dispatch("-1872752462", new Object[]{this}) : this.codeInfo;
    }

    public final boolean getSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1019425342") ? ((Boolean) iSurgeon.surgeon$dispatch("-1019425342", new Object[]{this})).booleanValue() : this.success;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "545843235")) {
            return ((Integer) iSurgeon.surgeon$dispatch("545843235", new Object[]{this})).intValue();
        }
        Integer num = this.code;
        int iA = d1.a((num != null ? num.hashCode() : 0) * 31, 31, this.codeInfo);
        boolean z = this.success;
        return iA + (z ? 1 : z);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1630026175")) {
            return (String) iSurgeon.surgeon$dispatch("-1630026175", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SetPasswordResult(code=");
        sb.append(this.code);
        sb.append(", codeInfo=");
        sb.append(this.codeInfo);
        sb.append(", success=");
        return c.c(sb, this.success, ')');
    }
}
