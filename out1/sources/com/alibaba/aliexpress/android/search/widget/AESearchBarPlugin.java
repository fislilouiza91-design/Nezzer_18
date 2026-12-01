package com.alibaba.aliexpress.android.search.widget;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.AeSearchBarActionPointDTO;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/alibaba/aliexpress/android/search/widget/AESearchBarPlugin;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "<init>", "()V", CodeInputView.EMPTY_TEXT, "params", "Lkotlin/l;", "updateShading", "(Ljava/lang/String;)V", "action", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "callback", CodeInputView.EMPTY_TEXT, "execute", "(Ljava/lang/String;Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Z", "module-search-entrance_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AESearchBarPlugin extends WVApiPlugin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    private final void updateShading(String params) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1797783")) {
            iSurgeon.surgeon$dispatch("-1797783", new Object[]{this, params});
            return;
        }
        try {
            oa.c.a().e((AeSearchBarActionPointDTO) JSON.parseObject(params, AeSearchBarActionPointDTO.class));
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            th3.printStackTrace();
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@NotNull String action, @NotNull String params, @NotNull WVCallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1180034464")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1180034464", new Object[]{this, action, params, callback})).booleanValue();
        }
        kotlin.jvm.internal.i.f(action, "action");
        kotlin.jvm.internal.i.f(params, "params");
        kotlin.jvm.internal.i.f(callback, "callback");
        if (!action.equals("updateShading")) {
            return false;
        }
        updateShading(params);
        return true;
    }
}
