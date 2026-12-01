package com.alibaba.sky.auth.user.pojo;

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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J<\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/alibaba/sky/auth/user/pojo/EmailVerifyResult;", "Ljava/io/Serializable;", "code", InitSecurityBridge.BLANK_STRING, "codeInfo", InitSecurityBridge.BLANK_STRING, "returnObject", "Lcom/alibaba/sky/auth/user/pojo/EmailVerifyResultReturnObject;", "success", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/Integer;Ljava/lang/String;Lcom/alibaba/sky/auth/user/pojo/EmailVerifyResultReturnObject;Z)V", "getCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCodeInfo", "()Ljava/lang/String;", "getReturnObject", "()Lcom/alibaba/sky/auth/user/pojo/EmailVerifyResultReturnObject;", "getSuccess", "()Z", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/alibaba/sky/auth/user/pojo/EmailVerifyResultReturnObject;Z)Lcom/alibaba/sky/auth/user/pojo/EmailVerifyResult;", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", "toString", "SkyAuth_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class EmailVerifyResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final Integer code;

    @Nullable
    private final String codeInfo;

    @Nullable
    private final EmailVerifyResultReturnObject returnObject;
    private final boolean success;

    public EmailVerifyResult(@Nullable Integer num, @Nullable String str, @Nullable EmailVerifyResultReturnObject emailVerifyResultReturnObject, boolean z) {
        this.code = num;
        this.codeInfo = str;
        this.returnObject = emailVerifyResultReturnObject;
        this.success = z;
    }

    public static /* synthetic */ EmailVerifyResult copy$default(EmailVerifyResult emailVerifyResult, Integer num, String str, EmailVerifyResultReturnObject emailVerifyResultReturnObject, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            num = emailVerifyResult.code;
        }
        if ((i & 2) != 0) {
            str = emailVerifyResult.codeInfo;
        }
        if ((i & 4) != 0) {
            emailVerifyResultReturnObject = emailVerifyResult.returnObject;
        }
        if ((i & 8) != 0) {
            z = emailVerifyResult.success;
        }
        return emailVerifyResult.copy(num, str, emailVerifyResultReturnObject, z);
    }

    @Nullable
    public final Integer component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1381973926") ? (Integer) iSurgeon.surgeon$dispatch("1381973926", new Object[]{this}) : this.code;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-535839294") ? (String) iSurgeon.surgeon$dispatch("-535839294", new Object[]{this}) : this.codeInfo;
    }

    @Nullable
    public final EmailVerifyResultReturnObject component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "817586630") ? (EmailVerifyResultReturnObject) iSurgeon.surgeon$dispatch("817586630", new Object[]{this}) : this.returnObject;
    }

    public final boolean component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1771138912") ? ((Boolean) iSurgeon.surgeon$dispatch("1771138912", new Object[]{this})).booleanValue() : this.success;
    }

    @NotNull
    public final EmailVerifyResult copy(@Nullable Integer code, @Nullable String codeInfo, @Nullable EmailVerifyResultReturnObject returnObject, boolean success) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1460551854") ? (EmailVerifyResult) iSurgeon.surgeon$dispatch("1460551854", new Object[]{this, code, codeInfo, returnObject, Boolean.valueOf(success)}) : new EmailVerifyResult(code, codeInfo, returnObject, success);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1350474924")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1350474924", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmailVerifyResult)) {
            return false;
        }
        EmailVerifyResult emailVerifyResult = (EmailVerifyResult) other;
        return i.a(this.code, emailVerifyResult.code) && i.a(this.codeInfo, emailVerifyResult.codeInfo) && i.a(this.returnObject, emailVerifyResult.returnObject) && this.success == emailVerifyResult.success;
    }

    @Nullable
    public final Integer getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "284222203") ? (Integer) iSurgeon.surgeon$dispatch("284222203", new Object[]{this}) : this.code;
    }

    @Nullable
    public final String getCodeInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "915743642") ? (String) iSurgeon.surgeon$dispatch("915743642", new Object[]{this}) : this.codeInfo;
    }

    @Nullable
    public final EmailVerifyResultReturnObject getReturnObject() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "486670833") ? (EmailVerifyResultReturnObject) iSurgeon.surgeon$dispatch("486670833", new Object[]{this}) : this.returnObject;
    }

    public final boolean getSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-965719382") ? ((Boolean) iSurgeon.surgeon$dispatch("-965719382", new Object[]{this})).booleanValue() : this.success;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v9, types: [int] */
    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1019641611")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1019641611", new Object[]{this})).intValue();
        }
        Integer num = this.code;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.codeInfo;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        EmailVerifyResultReturnObject emailVerifyResultReturnObject = this.returnObject;
        int iHashCode3 = (iHashCode2 + (emailVerifyResultReturnObject != null ? emailVerifyResultReturnObject.hashCode() : 0)) * 31;
        boolean z = this.success;
        return iHashCode3 + (z ? 1 : z);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2098340775")) {
            return (String) iSurgeon.surgeon$dispatch("-2098340775", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("EmailVerifyResult(code=");
        sb.append(this.code);
        sb.append(", codeInfo=");
        sb.append(this.codeInfo);
        sb.append(", returnObject=");
        sb.append(this.returnObject);
        sb.append(", success=");
        return c.c(sb, this.success, ')');
    }
}
