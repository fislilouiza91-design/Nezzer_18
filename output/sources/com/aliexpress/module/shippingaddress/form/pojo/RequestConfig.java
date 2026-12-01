package com.aliexpress.module.shippingaddress.form.pojo;

import android.text.TextUtils;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0004H\u0007J\b\u0010\u0010\u001a\u00020\u0011H\u0007R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR \u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/aliexpress/module/shippingaddress/form/pojo/RequestConfig;", "Ljava/io/Serializable;", "()V", "api", "", "getApi", "()Ljava/lang/String;", "setApi", "(Ljava/lang/String;)V", "type", "getType", "setType", "version", "getVersion", "setVersion", "getNetworkType", "isValid", "", "Companion", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public final class RequestConfig implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String DEFAULT_TYPE = "POST";

    @JSONField(name = "api")
    @Nullable
    private String api;

    @JSONField(name = "type")
    @Nullable
    private String type;

    @JSONField(name = MtopJSBridge.MtopJSParam.V)
    @Nullable
    private String version;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/module/shippingaddress/form/pojo/RequestConfig$Companion;", "", "()V", "DEFAULT_TYPE", "", "getDEFAULT_TYPE", "()Ljava/lang/String;", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        private Companion() {
        }

        @NotNull
        public final String getDEFAULT_TYPE() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "911125002") ? (String) iSurgeon.surgeon$dispatch("911125002", new Object[]{this}) : RequestConfig.DEFAULT_TYPE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Nullable
    public final String getApi() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "123536758") ? (String) iSurgeon.surgeon$dispatch("123536758", new Object[]{this}) : this.api;
    }

    @JSONField(deserialize = false, serialize = false)
    @NotNull
    public final String getNetworkType() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1801223652")) {
            return (String) iSurgeon.surgeon$dispatch("1801223652", new Object[]{this});
        }
        return (!TextUtils.isEmpty(this.type) || "GET".equalsIgnoreCase(this.type)) ? "GET" : "POST";
    }

    @Nullable
    public final String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1205634964") ? (String) iSurgeon.surgeon$dispatch("1205634964", new Object[]{this}) : this.type;
    }

    @Nullable
    public final String getVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2007487308") ? (String) iSurgeon.surgeon$dispatch("-2007487308", new Object[]{this}) : this.version;
    }

    @JSONField(deserialize = false, serialize = false)
    public final boolean isValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "211317262")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("211317262", new Object[]{this})).booleanValue();
        }
        return (TextUtils.isEmpty(this.api) || TextUtils.isEmpty(this.version)) ? false : true;
    }

    public final void setApi(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "953220288")) {
            iSurgeon.surgeon$dispatch("953220288", new Object[]{this, str});
        } else {
            this.api = str;
        }
    }

    public final void setType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1572778550")) {
            iSurgeon.surgeon$dispatch("-1572778550", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }

    public final void setVersion(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "576149314")) {
            iSurgeon.surgeon$dispatch("576149314", new Object[]{this, str});
        } else {
            this.version = str;
        }
    }
}
