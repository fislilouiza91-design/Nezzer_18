package com.aliexpress.android.aesearch.srp.module.appbar.banner.preload;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\f\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0013\u0010\b\"\u0004\b\u0014\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/appbar/banner/preload/BannerTemplateInfo;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "templateName", "Ljava/lang/String;", "getTemplateName", "()Ljava/lang/String;", "setTemplateName", "(Ljava/lang/String;)V", InitSecurityBridge.BLANK_STRING, "version", "J", "getVersion", "()J", "setVersion", "(J)V", "templateUrl", "getTemplateUrl", "setTemplateUrl", "Companion", "a", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class BannerTemplateInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1;

    @NotNull
    private String templateName = InitSecurityBridge.BLANK_STRING;

    @NotNull
    private String templateUrl = InitSecurityBridge.BLANK_STRING;
    private long version;

    @NotNull
    public final String getTemplateName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1830666683") ? (String) iSurgeon.surgeon$dispatch("-1830666683", new Object[]{this}) : this.templateName;
    }

    @NotNull
    public final String getTemplateUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-628000149") ? (String) iSurgeon.surgeon$dispatch("-628000149", new Object[]{this}) : this.templateUrl;
    }

    public final long getVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "421511206") ? ((Long) iSurgeon.surgeon$dispatch("421511206", new Object[]{this})).longValue() : this.version;
    }

    public final void setTemplateName(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-518211271")) {
            iSurgeon.surgeon$dispatch("-518211271", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.templateName = str;
        }
    }

    public final void setTemplateUrl(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-293119381")) {
            iSurgeon.surgeon$dispatch("-293119381", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.templateUrl = str;
        }
    }

    public final void setVersion(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1589759930")) {
            iSurgeon.surgeon$dispatch("-1589759930", new Object[]{this, Long.valueOf(j)});
        } else {
            this.version = j;
        }
    }
}
