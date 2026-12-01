package com.aliexpress.module.shippingaddress.form.component.utils;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\f\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\u0006\"\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\u000bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\b\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\u000bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\u000bR\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001b¨\u0006!"}, d2 = {"Lcom/aliexpress/module/shippingaddress/form/component/utils/ValueReg;", "Ljava/io/Serializable;", "<init>", "()V", "", "getExistErrorCode", "()Ljava/lang/String;", "errorMsg", "Ljava/lang/String;", "getErrorMsg", "setErrorMsg", "(Ljava/lang/String;)V", "type", "getType", "setType", "errorCode", "getErrorCode", "setErrorCode", "pattern", "getPattern", "setPattern", "", "maxLength", "I", "getMaxLength", "()I", "setMaxLength", "(I)V", "minLength", "getMinLength", "setMinLength", "Companion", "a", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public final class ValueReg implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String RULE_TYPE_INTERACTIVE_REGEXP = "interactive_regexp";

    @NotNull
    public static final String RULE_TYPE_LENGTH = "length";

    @NotNull
    public static final String RULE_TYPE_REGEXP = "regexp";

    @NotNull
    public static final String RULE_TYPE_REQUIRE = "required";

    @JSONField(name = "errorCode")
    @Nullable
    private String errorCode;

    @JSONField(name = "errorMsg")
    @Nullable
    private String errorMsg;

    @JSONField(name = "maxLength")
    private int maxLength;

    @JSONField(name = "minLength")
    private int minLength;

    @JSONField(name = "pattern")
    @Nullable
    private String pattern;

    @JSONField(name = "type")
    @Nullable
    private String type;

    @Nullable
    public final String getErrorCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2057710853") ? (String) iSurgeon.surgeon$dispatch("-2057710853", new Object[]{this}) : this.errorCode;
    }

    @Nullable
    public final String getErrorMsg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-179855703") ? (String) iSurgeon.surgeon$dispatch("-179855703", new Object[]{this}) : this.errorMsg;
    }

    @JSONField(deserialize = false, serialize = false)
    @NotNull
    public final String getExistErrorCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-870900498")) {
            return (String) iSurgeon.surgeon$dispatch("-870900498", new Object[]{this});
        }
        String str = this.errorCode;
        return str != null ? str : "unknownCode";
    }

    public final int getMaxLength() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "966792899") ? ((Integer) iSurgeon.surgeon$dispatch("966792899", new Object[]{this})).intValue() : this.maxLength;
    }

    public final int getMinLength() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1441218965") ? ((Integer) iSurgeon.surgeon$dispatch("1441218965", new Object[]{this})).intValue() : this.minLength;
    }

    @Nullable
    public final String getPattern() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "401419702") ? (String) iSurgeon.surgeon$dispatch("401419702", new Object[]{this}) : this.pattern;
    }

    @Nullable
    public final String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-904364662") ? (String) iSurgeon.surgeon$dispatch("-904364662", new Object[]{this}) : this.type;
    }

    public final void setErrorCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1329731877")) {
            iSurgeon.surgeon$dispatch("-1329731877", new Object[]{this, str});
        } else {
            this.errorCode = str;
        }
    }

    public final void setErrorMsg(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1162887339")) {
            iSurgeon.surgeon$dispatch("-1162887339", new Object[]{this, str});
        } else {
            this.errorMsg = str;
        }
    }

    public final void setMaxLength(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1925604185")) {
            iSurgeon.surgeon$dispatch("-1925604185", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.maxLength = i12;
        }
    }

    public final void setMinLength(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-103298027")) {
            iSurgeon.surgeon$dispatch("-103298027", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.minLength = i12;
        }
    }

    public final void setPattern(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2057144704")) {
            iSurgeon.surgeon$dispatch("-2057144704", new Object[]{this, str});
        } else {
            this.pattern = str;
        }
    }

    public final void setType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1736709780")) {
            iSurgeon.surgeon$dispatch("1736709780", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }
}
