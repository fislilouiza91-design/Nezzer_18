package com.aliexpress.adc.bridge.error;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.sdk.monitor.ErrorInfo;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 \u001f2\u00020\u0001:\u0001 B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0019\b\u0012\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u000bB)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\u000eB!\b\u0012\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\b\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u001e\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\n\u0010\u0015\u0012\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0019R\u0016\u0010\u001a\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0011¨\u0006!"}, d2 = {"Lcom/aliexpress/adc/bridge/error/ADCError;", "Ljava/io/Serializable;", "Lcom/aliexpress/adc/bridge/error/ADCErrorType;", "type", InitSecurityBridge.BLANK_STRING, "message", InitSecurityBridge.BLANK_STRING, "newCode", "<init>", "(Lcom/aliexpress/adc/bridge/error/ADCErrorType;Ljava/lang/String;I)V", "name", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/alibaba/fastjson/JSONObject;", "args", "(Lcom/aliexpress/adc/bridge/error/ADCErrorType;Ljava/lang/String;Lcom/alibaba/fastjson/JSONObject;I)V", "(Ljava/lang/String;Ljava/lang/String;Lcom/alibaba/fastjson/JSONObject;)V", "toString", "()Ljava/lang/String;", "Lcom/aliexpress/adc/sdk/monitor/ErrorInfo;", "geErrorInfo", "()Lcom/aliexpress/adc/sdk/monitor/ErrorInfo;", "Ljava/lang/String;", "getName$annotations", "()V", "code", "Lcom/alibaba/fastjson/JSONObject;", "subCode", "I", "codeV2", "getSimpleMessage", "simpleMessage", "Companion", "a", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ADCError implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String ERR_MSG_DATA_PREFETCH_FAILED = "DataPrefetch failed";
    public static final int MAX_LENGTH = 100;

    @JvmField
    @Nullable
    public JSONObject args;

    @JvmField
    @Nullable
    public String code;

    @JvmField
    public int codeV2;

    @JvmField
    @Nullable
    public String message;

    @JvmField
    @Nullable
    public String name;

    @JvmField
    public int subCode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ADCError(@NotNull ADCErrorType aDCErrorType, @NotNull String str, int i) {
        this(aDCErrorType.toString(), str);
        i.f(aDCErrorType, "type");
        i.f(str, "message");
        this.code = aDCErrorType.getErrorCode();
        this.codeV2 = i;
    }

    @Deprecated(message = "Deprecated")
    public static /* synthetic */ void getName$annotations() {
    }

    @NotNull
    public final ErrorInfo geErrorInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1257015629")) {
            return (ErrorInfo) iSurgeon.surgeon$dispatch("-1257015629", new Object[]{this});
        }
        int i = this.codeV2;
        String simpleMessage = getSimpleMessage();
        if (simpleMessage == null) {
            simpleMessage = InitSecurityBridge.BLANK_STRING;
        }
        return new ErrorInfo(i, simpleMessage);
    }

    @Nullable
    public final String getSimpleMessage() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "784999793")) {
            return (String) iSurgeon.surgeon$dispatch("784999793", new Object[]{this});
        }
        String str = this.message;
        if (str != null) {
            i.c(str);
            if (str.length() > 100) {
                String str2 = this.message;
                i.c(str2);
                String strSubstring = str2.substring(0, 100);
                i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                return strSubstring;
            }
        }
        return this.message;
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1471987682")) {
            return (String) iSurgeon.surgeon$dispatch("-1471987682", new Object[]{this});
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", this.name);
        jSONObject.put("message", this.message);
        JSONObject jSONObject2 = this.args;
        if (jSONObject2 != null && (!jSONObject2.isEmpty())) {
            jSONObject.put("args", this.args);
        }
        String jSONString = jSONObject.toJSONString();
        i.e(jSONString, "json.toJSONString()");
        return jSONString;
    }

    private ADCError(String str, String str2) {
        this.name = str;
        this.message = str2;
        this.args = new JSONObject();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ADCError(@NotNull ADCErrorType aDCErrorType, @NotNull String str, @NotNull JSONObject jSONObject, int i) {
        this(aDCErrorType.toString(), str, jSONObject);
        i.f(aDCErrorType, "type");
        i.f(str, "message");
        i.f(jSONObject, "args");
        this.code = aDCErrorType.getErrorCode();
        this.codeV2 = i;
    }

    private ADCError(String str, String str2, JSONObject jSONObject) {
        this.name = str;
        this.message = str2;
        this.args = jSONObject;
    }
}
