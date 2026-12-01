package com.alibaba.aliexpress.android.search.util.ahe;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.r0;
import com.ahe.jscore.jni.JSExport;
import com.ahe.jscore.sdk.api.AHECallBackContext;
import com.ahe.jscore.sdk.api.AHEModule;
import com.ahe.jscore.sdk.api.ModuleType;
import com.ahe.jscore.sdk.context.AHEJSContext;
import com.ahe.jscore.sdk.module.BaseProperty;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qb.a;
import rb.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\r\u0010\fJ+\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/alibaba/aliexpress/android/search/util/ahe/AHESearchFilterProperty;", "Lcom/ahe/jscore/sdk/module/BaseProperty;", "<init>", "()V", "Lcom/ahe/jscore/sdk/context/AHEJSContext;", "jsContext", "Lcom/alibaba/fastjson/JSONObject;", "params", "Lcom/ahe/jscore/sdk/api/AHECallBackContext;", "callback", "Lkotlin/l;", SearchEventType.CATEGORY_FILTER_REFRESH, "(Lcom/ahe/jscore/sdk/context/AHEJSContext;Lcom/alibaba/fastjson/JSONObject;Lcom/ahe/jscore/sdk/api/AHECallBackContext;)V", SearchEventType.CATEGORY_FILTER_CLOSE_WINDOW, SearchEventType.CATEGORY_FILTER_JUMP_AND_REFRESH, "module-search-util_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@AHEModule(moduleType = ModuleType.AHE_CALL, name = "FilterSearchRapid")
public final class AHESearchFilterProperty extends BaseProperty {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JSExport
    public final void aheFilterCloseWindow(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        l<d, kotlin.l> lVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1508439586")) {
            iSurgeon.surgeon$dispatch("-1508439586", new Object[]{this, jsContext, params, callback});
            return;
        }
        i.f(jsContext, "jsContext");
        Object attachEngineRuntimeContext = jsContext.getAttachEngineRuntimeContext();
        AHERuntimeContext aHERuntimeContext = attachEngineRuntimeContext instanceof AHERuntimeContext ? (AHERuntimeContext) attachEngineRuntimeContext : null;
        r0 r0VarA0 = aHERuntimeContext != null ? aHERuntimeContext.a0() : null;
        a aVar = r0VarA0 instanceof a ? (a) r0VarA0 : null;
        if (aVar == null || (lVarB = aVar.b()) == null) {
            return;
        }
        lVarB.invoke(new d(SearchEventType.CLOSE_FILTER_WINDOW, null, null, new Object[0], 6));
    }

    @JSExport
    public final void aheFilterRefreshWhenNextPageAppearAndJumpLink(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        l<d, kotlin.l> lVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1815471505")) {
            iSurgeon.surgeon$dispatch("1815471505", new Object[]{this, jsContext, params, callback});
            return;
        }
        i.f(jsContext, "jsContext");
        if ((params != null ? params.getString("url") : null) == null) {
            return;
        }
        Object attachEngineRuntimeContext = jsContext.getAttachEngineRuntimeContext();
        AHERuntimeContext aHERuntimeContext = attachEngineRuntimeContext instanceof AHERuntimeContext ? (AHERuntimeContext) attachEngineRuntimeContext : null;
        r0 r0VarA0 = aHERuntimeContext != null ? aHERuntimeContext.a0() : null;
        a aVar = r0VarA0 instanceof a ? (a) r0VarA0 : null;
        if (aVar == null || (lVarB = aVar.b()) == null) {
            return;
        }
        lVarB.invoke(new d(SearchEventType.CAR_CLICK_TO_REFRESH_PAGE, params.getString("url"), null, new Object[0], 4));
    }

    @JSExport
    public final void aheRegisterFilterRefresh(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        l<d, kotlin.l> lVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-540660530")) {
            iSurgeon.surgeon$dispatch("-540660530", new Object[]{this, jsContext, params, callback});
            return;
        }
        i.f(jsContext, "jsContext");
        Object attachEngineRuntimeContext = jsContext.getAttachEngineRuntimeContext();
        AHERuntimeContext aHERuntimeContext = attachEngineRuntimeContext instanceof AHERuntimeContext ? (AHERuntimeContext) attachEngineRuntimeContext : null;
        r0 r0VarA0 = aHERuntimeContext != null ? aHERuntimeContext.a0() : null;
        a aVar = r0VarA0 instanceof a ? (a) r0VarA0 : null;
        if (aVar == null || (lVarB = aVar.b()) == null) {
            return;
        }
        lVarB.invoke(new d(SearchEventType.BUS_CARD_REFRESH_REQUEST_FOR_JSON, params, null, new Object[0], 4));
    }
}
