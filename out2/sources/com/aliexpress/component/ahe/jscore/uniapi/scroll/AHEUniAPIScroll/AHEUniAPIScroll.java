package com.aliexpress.component.ahe.jscore.uniapi.scroll.AHEUniAPIScroll;

import android.content.Context;
import android.view.View;
import android.widget.ScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.view.AHENativeRecyclerView;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.jscore.jni.JSExport;
import com.ahe.jscore.sdk.api.AHECallBackContext;
import com.ahe.jscore.sdk.api.AHEModule;
import com.ahe.jscore.sdk.api.ModuleType;
import com.ahe.jscore.sdk.context.AHEJSContext;
import com.ahe.jscore.sdk.module.BaseProperty;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.s;
import o6.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J&\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007¨\u0006\f"}, d2 = {"Lcom/aliexpress/component/ahe/jscore/uniapi/scroll/AHEUniAPIScroll/AHEUniAPIScroll;", "Lcom/ahe/jscore/sdk/module/BaseProperty;", "()V", "getScrollStatus", InitSecurityBridge.BLANK_STRING, "jsContext", "Lcom/ahe/jscore/sdk/context/AHEJSContext;", "params", "Lcom/alibaba/fastjson/JSONObject;", "callback", "Lcom/ahe/jscore/sdk/api/AHECallBackContext;", "smoothScrollBy", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@AHEModule(moduleType = ModuleType.AHE_CALL, name = "scroll", priority = 99)
public final class AHEUniAPIScroll extends BaseProperty {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JSExport
    @Nullable
    public final Object getScrollStatus(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        AHEWidgetNode expandWidgetNode;
        WeakReference wRView;
        AHEWidgetNode referenceNode;
        WeakReference wRView2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1721218621")) {
            return iSurgeon.surgeon$dispatch("1721218621", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        String string = params == null ? null : params.getString(InitSecurityBridge.ARGS_USER_ID);
        if (string != null && string.length() != 0) {
            Object attachEngineRuntimeContext = jsContext.getAttachEngineRuntimeContext();
            if (attachEngineRuntimeContext instanceof AHERuntimeContext) {
                AHERootView aHERootViewT = ((AHERuntimeContext) attachEngineRuntimeContext).T();
                AHEWidgetNode aHEWidgetNodeQueryWidgetNodeByUserId = (aHERootViewT == null || (expandWidgetNode = aHERootViewT.getExpandWidgetNode()) == null) ? null : expandWidgetNode.queryWidgetNodeByUserId(string);
                View view = (aHEWidgetNodeQueryWidgetNodeByUserId == null || (wRView = aHEWidgetNodeQueryWidgetNodeByUserId.getWRView()) == null) ? null : (View) wRView.get();
                if (view == null) {
                    view = (aHEWidgetNodeQueryWidgetNodeByUserId == null || (referenceNode = aHEWidgetNodeQueryWidgetNodeByUserId.getReferenceNode()) == null || (wRView2 = referenceNode.getWRView()) == null) ? null : (View) wRView2.get();
                }
                if (view == null) {
                    return null;
                }
                boolean z = view instanceof AHENativeRecyclerView;
                int scrolledX = z ? ((AHENativeRecyclerView) view).getScrolledX() : view.getScrollX();
                int scrolledY = z ? ((AHENativeRecyclerView) view).getScrolledY() : view.getScrollY();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("scrollX", Integer.valueOf(d.m(scrolledX, AHEngine.p())));
                jSONObject.put("scrollY", Integer.valueOf(d.m(scrolledY, AHEngine.p())));
                if (callback != null) {
                    AHECallBackContext.onResult$default(callback, jSONObject, (Integer) null, (String) null, 6, (Object) null);
                }
            }
        }
        return null;
    }

    @JSExport
    @Nullable
    public final Object smoothScrollBy(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        String string;
        Float fG;
        AHEWidgetNode expandWidgetNode;
        WeakReference wRView;
        AHEWidgetNode referenceNode;
        WeakReference wRView2;
        String string2;
        Float fG2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1471919316")) {
            return iSurgeon.surgeon$dispatch("-1471919316", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        String string3 = params == null ? null : params.getString(InitSecurityBridge.ARGS_USER_ID);
        Context contextP = AHEngine.p();
        float fFloatValue = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        int iB = d.b((params == null || (string = params.getString("scrollY")) == null || (fG = s.g(string)) == null) ? CommonSearchBar.STYLE_ALPHA_TRANSPARENT : fG.floatValue(), contextP);
        Context contextP2 = AHEngine.p();
        if (params != null && (string2 = params.getString("scrollX")) != null && (fG2 = s.g(string2)) != null) {
            fFloatValue = fG2.floatValue();
        }
        int iB2 = d.b(fFloatValue, contextP2);
        if (string3 != null && string3.length() != 0 && (iB2 != iB || iB2 != 0)) {
            Object attachEngineRuntimeContext = jsContext.getAttachEngineRuntimeContext();
            if (attachEngineRuntimeContext instanceof AHERuntimeContext) {
                AHERootView aHERootViewT = ((AHERuntimeContext) attachEngineRuntimeContext).T();
                AHEWidgetNode aHEWidgetNodeQueryWidgetNodeByUserId = (aHERootViewT == null || (expandWidgetNode = aHERootViewT.getExpandWidgetNode()) == null) ? null : expandWidgetNode.queryWidgetNodeByUserId(string3);
                View view = (aHEWidgetNodeQueryWidgetNodeByUserId == null || (wRView = aHEWidgetNodeQueryWidgetNodeByUserId.getWRView()) == null) ? null : (View) wRView.get();
                if (view == null) {
                    view = (aHEWidgetNodeQueryWidgetNodeByUserId == null || (referenceNode = aHEWidgetNodeQueryWidgetNodeByUserId.getReferenceNode()) == null || (wRView2 = referenceNode.getWRView()) == null) ? null : (View) wRView2.get();
                }
                if (view instanceof RecyclerView) {
                    ((RecyclerView) view).smoothScrollBy(iB2, iB);
                }
                if (view instanceof ScrollView) {
                    ((ScrollView) view).smoothScrollBy(iB2, iB);
                }
            }
        }
        return null;
    }
}
