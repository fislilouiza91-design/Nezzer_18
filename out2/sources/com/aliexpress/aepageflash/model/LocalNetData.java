package com.aliexpress.aepageflash.model;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR*\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\n\"\u0004\b\u0016\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/aepageflash/model/LocalNetData;", InitSecurityBridge.BLANK_STRING, "apiName", InitSecurityBridge.BLANK_STRING, "requestParamString", "customData", InitSecurityBridge.BLANK_STRING, "gopSceneId", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "getApiName", "()Ljava/lang/String;", "getCustomData", "()Ljava/util/Map;", "setCustomData", "(Ljava/util/Map;)V", "getGopSceneId", "setGopSceneId", "(Ljava/lang/String;)V", "parseParam", InitSecurityBridge.BLANK_STRING, "requestParamMap", "getRequestParamString", "setRequestParamString", "getRequestDataMap", "ae_page_flash_release"}, k = 1, mv = {1, 4, 1})
public final class LocalNetData {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final String apiName;

    @Nullable
    private Map<String, ? extends Object> customData;

    @Nullable
    private String gopSceneId;
    private boolean parseParam;
    private Map<String, String> requestParamMap;

    @Nullable
    private String requestParamString;

    public LocalNetData(@NotNull String str, @Nullable String str2, @Nullable Map<String, ? extends Object> map, @Nullable String str3) {
        i.f(str, "apiName");
        this.apiName = str;
        this.requestParamString = str2;
        this.customData = map;
        this.gopSceneId = str3;
    }

    @NotNull
    public final String getApiName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "836513068") ? (String) iSurgeon.surgeon$dispatch("836513068", new Object[]{this}) : this.apiName;
    }

    @Nullable
    public final Map<String, Object> getCustomData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "203882411") ? (Map) iSurgeon.surgeon$dispatch("203882411", new Object[]{this}) : this.customData;
    }

    @Nullable
    public final String getGopSceneId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-976310322") ? (String) iSurgeon.surgeon$dispatch("-976310322", new Object[]{this}) : this.gopSceneId;
    }

    @Nullable
    public final Map<String, String> getRequestDataMap() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "940668323")) {
            return (Map) iSurgeon.surgeon$dispatch("940668323", new Object[]{this});
        }
        String str = this.requestParamString;
        if (str == null || str.length() == 0) {
            return null;
        }
        if (this.requestParamMap == null && !this.parseParam) {
            try {
                JSONObject object = JSON.parseObject(this.requestParamString);
                i.e(object, "JSONObject.parseObject(requestParamString)");
                Map innerMap = object.getInnerMap();
                if (!(innerMap instanceof Map)) {
                    innerMap = null;
                }
                obj = Result.constructor-impl(innerMap);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            this.requestParamMap = (Map) (Result.isFailure-impl(obj) ? null : obj);
            this.parseParam = true;
        }
        return this.requestParamMap;
    }

    @Nullable
    public final String getRequestParamString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1411132514") ? (String) iSurgeon.surgeon$dispatch("-1411132514", new Object[]{this}) : this.requestParamString;
    }

    public final void setCustomData(@Nullable Map<String, ? extends Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1801715675")) {
            iSurgeon.surgeon$dispatch("1801715675", new Object[]{this, map});
        } else {
            this.customData = map;
        }
    }

    public final void setGopSceneId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1984234960")) {
            iSurgeon.surgeon$dispatch("1984234960", new Object[]{this, str});
        } else {
            this.gopSceneId = str;
        }
    }

    public final void setRequestParamString(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-837441536")) {
            iSurgeon.surgeon$dispatch("-837441536", new Object[]{this, str});
        } else {
            this.requestParamString = str;
        }
    }

    public /* synthetic */ LocalNetData(String str, String str2, Map map, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : map, (i & 8) != 0 ? null : str3);
    }
}
