package com.aliexpress.adc.cache.pojo;

import as.e;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/aliexpress/adc/cache/pojo/WebResourceRequestBean;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, DialogData.ActionBtn.ACTION_URL, "Las/e;", "request", "<init>", "(Ljava/lang/String;Las/e;)V", InitSecurityBridge.BLANK_STRING, "isCampaignCss", "()Z", "isSupportOfflineResource", "getSandboxNamespace", "()Ljava/lang/String;", "Ljava/lang/String;", "getUrl", "Las/e;", "getRequest", "()Las/e;", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WebResourceRequestBean {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final e request;

    @NotNull
    private final String url;

    public WebResourceRequestBean(@NotNull String str, @NotNull e eVar) {
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        i.f(eVar, "request");
        this.url = str;
        this.request = eVar;
    }

    private final boolean isCampaignCss() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1340354879") ? ((Boolean) iSurgeon.surgeon$dispatch("1340354879", new Object[]{this})).booleanValue() : w.u(this.url, "campaign.css", false);
    }

    @NotNull
    public final e getRequest() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2080923502") ? (e) iSurgeon.surgeon$dispatch("-2080923502", new Object[]{this}) : this.request;
    }

    @Nullable
    public final String getSandboxNamespace() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1655574534") ? (String) iSurgeon.surgeon$dispatch("1655574534", new Object[]{this}) : this.request.getRequestHeaders().get("KEY_SANDBOX_NAMESPACE");
    }

    @NotNull
    public final String getUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-25774989") ? (String) iSurgeon.surgeon$dispatch("-25774989", new Object[]{this}) : this.url;
    }

    public final boolean isSupportOfflineResource() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1949251106")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1949251106", new Object[]{this})).booleanValue();
        }
        try {
            return i.a(this.request.getRequestHeaders().get("KEY_ENABLE_OFFLINE_RESOURCE"), "true") || isCampaignCss();
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return false;
        }
    }
}
