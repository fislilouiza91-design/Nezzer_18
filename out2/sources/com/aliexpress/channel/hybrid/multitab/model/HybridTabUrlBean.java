package com.aliexpress.channel.hybrid.multitab.model;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\u0004R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0007\"\u0004\b\u000e\u0010\u0004R\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0007\"\u0004\b\u0011\u0010\u0004R\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0007\"\u0004\b\u0014\u0010\u0004¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/channel/hybrid/multitab/model/HybridTabUrlBean;", InitSecurityBridge.BLANK_STRING, "entranceUrl", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;)V", "code", "getCode", "()Ljava/lang/String;", "setCode", "moduleId", "getModuleId", "setModuleId", "originSelectedTabUrl", "getOriginSelectedTabUrl", "setOriginSelectedTabUrl", "selectTabUrl", "getSelectTabUrl", "setSelectTabUrl", "titile", "getTitile", "setTitile", "module-gop-channel_release"}, k = 1, mv = {1, 4, 2})
public final class HybridTabUrlBean {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private String code;
    private final String entranceUrl;

    @NotNull
    private String moduleId;

    @NotNull
    private String originSelectedTabUrl;

    @NotNull
    private String selectTabUrl;

    @NotNull
    private String titile;

    public HybridTabUrlBean(@NotNull String str) {
        i.f(str, "entranceUrl");
        this.entranceUrl = str;
        String str2 = InitSecurityBridge.BLANK_STRING;
        this.moduleId = InitSecurityBridge.BLANK_STRING;
        this.titile = InitSecurityBridge.BLANK_STRING;
        this.code = InitSecurityBridge.BLANK_STRING;
        this.originSelectedTabUrl = InitSecurityBridge.BLANK_STRING;
        this.selectTabUrl = InitSecurityBridge.BLANK_STRING;
        try {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("title");
            if (queryParameter == null) {
                queryParameter = InitSecurityBridge.BLANK_STRING;
            }
            this.titile = queryParameter;
            String queryParameter2 = uri.getQueryParameter("moduleId");
            if (queryParameter2 == null) {
                queryParameter2 = InitSecurityBridge.BLANK_STRING;
            }
            this.moduleId = queryParameter2;
            String queryParameter3 = uri.getQueryParameter("code");
            if (queryParameter3 == null) {
                queryParameter3 = InitSecurityBridge.BLANK_STRING;
            }
            this.code = queryParameter3;
            String queryParameter4 = uri.getQueryParameter(DialogData.ActionBtn.ACTION_URL);
            str2 = queryParameter4 != null ? queryParameter4 : str2;
            this.originSelectedTabUrl = str2;
            if (t.t(str2, "//", false)) {
                this.originSelectedTabUrl = "https:" + this.originSelectedTabUrl;
            } else if (t.t(this.originSelectedTabUrl, "://", false)) {
                this.originSelectedTabUrl = "https" + this.originSelectedTabUrl;
            }
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            i.e(queryParameterNames, "entranceUri.queryParameterNames");
            ArrayList<String> arrayList = new ArrayList();
            for (Object obj : queryParameterNames) {
                String str3 = (String) obj;
                if (!i.a(str3, DialogData.ActionBtn.ACTION_URL) && !i.a(str3, "title") && !i.a(str3, "moduleId") && !i.a(str3, "code")) {
                    arrayList.add(obj);
                }
            }
            Uri.Builder builderBuildUpon = Uri.parse(this.originSelectedTabUrl).buildUpon();
            for (String str4 : arrayList) {
                builderBuildUpon.appendQueryParameter(str4, uri.getQueryParameter(str4));
            }
            l lVar = l.a;
            String string = builderBuildUpon.toString();
            i.e(string, "Uri.parse(originSelected…\n            }.toString()");
            this.selectTabUrl = string;
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @NotNull
    public final String getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-155897416") ? (String) iSurgeon.surgeon$dispatch("-155897416", new Object[]{this}) : this.code;
    }

    @NotNull
    public final String getModuleId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1592026994") ? (String) iSurgeon.surgeon$dispatch("1592026994", new Object[]{this}) : this.moduleId;
    }

    @NotNull
    public final String getOriginSelectedTabUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1732580954") ? (String) iSurgeon.surgeon$dispatch("-1732580954", new Object[]{this}) : this.originSelectedTabUrl;
    }

    @NotNull
    public final String getSelectTabUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "321233665") ? (String) iSurgeon.surgeon$dispatch("321233665", new Object[]{this}) : this.selectTabUrl;
    }

    @NotNull
    public final String getTitile() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2107411310") ? (String) iSurgeon.surgeon$dispatch("2107411310", new Object[]{this}) : this.titile;
    }

    public final void setCode(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-830609370")) {
            iSurgeon.surgeon$dispatch("-830609370", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.code = str;
        }
    }

    public final void setModuleId(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2069098580")) {
            iSurgeon.surgeon$dispatch("-2069098580", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.moduleId = str;
        }
    }

    public final void setOriginSelectedTabUrl(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1182254584")) {
            iSurgeon.surgeon$dispatch("1182254584", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.originSelectedTabUrl = str;
        }
    }

    public final void setSelectTabUrl(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1766190077")) {
            iSurgeon.surgeon$dispatch("1766190077", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.selectTabUrl = str;
        }
    }

    public final void setTitile(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-489850832")) {
            iSurgeon.surgeon$dispatch("-489850832", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.titile = str;
        }
    }
}
