package com.aliexpress.android.aesearch.srp.module.buildin;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.r0;
import com.ahe.jscore.jni.JSExport;
import com.ahe.jscore.sdk.api.AHECallBackContext;
import com.ahe.jscore.sdk.api.AHEModule;
import com.ahe.jscore.sdk.api.ModuleType;
import com.ahe.jscore.sdk.context.AHEJSContext;
import com.ahe.jscore.sdk.module.BaseProperty;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import kotlin.Metadata;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0012J+\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0014\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/buildin/FilterSearchRapidProperty;", "Lcom/ahe/jscore/sdk/module/BaseProperty;", "<init>", "()V", "Lcom/ahe/jscore/sdk/context/AHEJSContext;", "jsContext", "Lcom/aliexpress/android/aesearch/srp/module/buildin/j;", "getUserContext", "(Lcom/ahe/jscore/sdk/context/AHEJSContext;)Lcom/aliexpress/android/aesearch/srp/module/buildin/j;", "Lcom/aliexpress/android/aesearch/common/ahe/handler/e;", "getSearchUserContext", "(Lcom/ahe/jscore/sdk/context/AHEJSContext;)Lcom/aliexpress/android/aesearch/common/ahe/handler/e;", "Lcom/alibaba/fastjson/JSONObject;", "params", "Lcom/ahe/jscore/sdk/api/AHECallBackContext;", "callback", "Lkotlin/l;", FilterSearchRapidProperty.ACTION_REFRESH, "(Lcom/ahe/jscore/sdk/context/AHEJSContext;Lcom/alibaba/fastjson/JSONObject;Lcom/ahe/jscore/sdk/api/AHECallBackContext;)V", FilterSearchRapidProperty.ACTION_CLOSE, FilterSearchRapidProperty.ACTION_JUMP_LINK, "Companion", "a", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@AHEModule(moduleType = ModuleType.AHE_CALL, name = FilterSearchRapidProperty.MODULE_NAME)
public final class FilterSearchRapidProperty extends BaseProperty {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String ACTION_CLOSE = "aheFilterCloseWindow";

    @NotNull
    public static final String ACTION_JUMP_LINK = "aheFilterRefreshWhenNextPageAppearAndJumpLink";

    @NotNull
    public static final String ACTION_REFRESH = "aheRegisterFilterRefresh";

    @NotNull
    public static final String MODULE_NAME = "FilterSearchRapid";

    private final com.aliexpress.android.aesearch.common.ahe.handler.e getSearchUserContext(AHEJSContext jsContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "801178064")) {
            return (com.aliexpress.android.aesearch.common.ahe.handler.e) iSurgeon.surgeon$dispatch("801178064", new Object[]{this, jsContext});
        }
        Object attachEngineRuntimeContext = jsContext.getAttachEngineRuntimeContext();
        AHERuntimeContext aHERuntimeContext = attachEngineRuntimeContext instanceof AHERuntimeContext ? (AHERuntimeContext) attachEngineRuntimeContext : null;
        r0 r0VarA0 = aHERuntimeContext != null ? aHERuntimeContext.a0() : null;
        if (r0VarA0 instanceof com.aliexpress.android.aesearch.common.ahe.handler.e) {
            return (com.aliexpress.android.aesearch.common.ahe.handler.e) r0VarA0;
        }
        return null;
    }

    private final j getUserContext(AHEJSContext jsContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "509629457")) {
            return (j) iSurgeon.surgeon$dispatch("509629457", new Object[]{this, jsContext});
        }
        Object attachEngineRuntimeContext = jsContext.getAttachEngineRuntimeContext();
        AHERuntimeContext aHERuntimeContext = attachEngineRuntimeContext instanceof AHERuntimeContext ? (AHERuntimeContext) attachEngineRuntimeContext : null;
        r0 r0VarA0 = aHERuntimeContext != null ? aHERuntimeContext.a0() : null;
        if (r0VarA0 instanceof j) {
            return (j) r0VarA0;
        }
        return null;
    }

    @JSExport
    public final void aheFilterCloseWindow(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-353342974")) {
            iSurgeon.surgeon$dispatch("-353342974", new Object[]{this, jsContext, params, callback});
            return;
        }
        kotlin.jvm.internal.i.f(jsContext, "jsContext");
        j userContext = getUserContext(jsContext);
        if (userContext != null) {
            userContext.T(null, ACTION_CLOSE);
        }
    }

    @JSExport
    public final void aheFilterRefreshWhenNextPageAppearAndJumpLink(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        j userContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-549964307")) {
            iSurgeon.surgeon$dispatch("-549964307", new Object[]{this, jsContext, params, callback});
            return;
        }
        kotlin.jvm.internal.i.f(jsContext, "jsContext");
        String string = params != null ? params.getString(DialogData.ActionBtn.ACTION_URL) : null;
        if (string == null || w.E(string) || (userContext = getUserContext(jsContext)) == null) {
            return;
        }
        userContext.T(params, ACTION_JUMP_LINK);
    }

    @JSExport
    public final void aheRegisterFilterRefresh(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        l<JSONObject, kotlin.l> lVarH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1525340914")) {
            iSurgeon.surgeon$dispatch("1525340914", new Object[]{this, jsContext, params, callback});
            return;
        }
        kotlin.jvm.internal.i.f(jsContext, "jsContext");
        j userContext = getUserContext(jsContext);
        if (userContext != null) {
            userContext.T(params, ACTION_REFRESH);
            return;
        }
        com.aliexpress.android.aesearch.common.ahe.handler.e searchUserContext = getSearchUserContext(jsContext);
        if (searchUserContext == null || (lVarH = searchUserContext.h()) == null) {
            return;
        }
        lVarH.invoke(params);
    }
}
