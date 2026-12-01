package com.alibaba.aliexpress.android.search.core.plugin;

import android.app.Activity;
import android.content.Context;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.widget.Toast;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpress.android.search.core.pop.feedback.a;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/plugin/AEWVSearchFeedback;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "<init>", "()V", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "callback", "Lkotlin/l;", "getFeedbackTypeMap", "(Landroid/taobao/windvane/jsbridge/WVCallBackContext;)V", CodeInputView.EMPTY_TEXT, "action", "params", CodeInputView.EMPTY_TEXT, "execute", "(Ljava/lang/String;Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Z", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AEWVSearchFeedback extends WVApiPlugin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    private final void getFeedbackTypeMap(WVCallBackContext callback) throws JSONException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1068389748")) {
            iSurgeon.surgeon$dispatch("1068389748", new Object[]{this, callback});
            return;
        }
        WVResult wVResult = new WVResult();
        JSONObject jSONObject = new JSONObject();
        a aVar = a.f7122a;
        jSONObject.put("startTime", aVar.d());
        jSONObject.put("extInfo", aVar.b());
        jSONObject.put("itemFeedBack", aVar.c());
        wVResult.setData(jSONObject);
        callback.success(wVResult);
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@NotNull String action, @NotNull String params, @NotNull WVCallBackContext callback) throws JSONException {
        String strE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1697577748")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1697577748", new Object[]{this, action, params, callback})).booleanValue();
        }
        i.f(action, "action");
        i.f(params, "params");
        i.f(callback, "callback");
        if (action.equals("getFeedbackTypeMap")) {
            getFeedbackTypeMap(callback);
            return true;
        }
        if (!action.equals("close")) {
            return false;
        }
        try {
            if (new JSONObject(params).getString(AHEScrollableLayout.MSG_PROPERTY_status).equals("true") && (strE = a.f7122a.e()) != null) {
                Toast.makeText(this.mWebView.getContext(), strE, 0).show();
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
        Context context = this.mWebView.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            activity.finish();
        }
        return true;
    }
}
