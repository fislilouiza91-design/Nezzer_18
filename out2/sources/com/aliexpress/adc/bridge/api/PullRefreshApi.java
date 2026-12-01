package com.aliexpress.adc.bridge.api;

import android.text.TextUtils;
import androidx.lifecycle.e0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.AdcApi;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.adc.bridge.handlers.AbstractBridgeHandler;
import com.aliexpress.adc.bridge.handlers.b;
import com.aliexpress.adc.ui.model.mvvm.AdcPageViewModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0012\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0013\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0014\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0015\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/adc/bridge/api/PullRefreshApi;", "Lcom/aliexpress/adc/bridge/handlers/AbstractBridgeHandler;", "<init>", "()V", "Lcom/aliexpress/adc/ui/model/mvvm/AdcPageViewModel;", "getPageViewModel", "()Lcom/aliexpress/adc/ui/model/mvvm/AdcPageViewModel;", InitSecurityBridge.BLANK_STRING, "runMainThread", "()Z", "Lcom/alibaba/fastjson/JSONObject;", "options", "Lcom/aliexpress/adc/bridge/handlers/b$a;", "callback", "Lkotlin/l;", "start", "(Lcom/alibaba/fastjson/JSONObject;Lcom/aliexpress/adc/bridge/handlers/b$a;)V", "stop", "setBackgroundColor", "setColorScheme", "enable", "disable", "Companion", "a", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PullRefreshApi extends AbstractBridgeHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String NAME = "pullRefresh";

    private final AdcPageViewModel getPageViewModel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-699509835") ? (AdcPageViewModel) iSurgeon.surgeon$dispatch("-699509835", new Object[]{this}) : getAppController().j().d();
    }

    @AdcApi(mainThread = true, name = "disable")
    public final void disable(@NotNull JSONObject options, @NotNull b.a callback) {
        e0<Boolean> enableRefreshLiveData;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-434868631")) {
            iSurgeon.surgeon$dispatch("-434868631", new Object[]{this, options, callback});
            return;
        }
        i.f(options, "options");
        i.f(callback, "callback");
        if (getPageViewModel() == null) {
            callback.a(ADCErrorType.CLIENT_ERROR, "Cannot disablePullRefresh");
            return;
        }
        AdcPageViewModel pageViewModel = getPageViewModel();
        if (pageViewModel != null && (enableRefreshLiveData = pageViewModel.getEnableRefreshLiveData()) != null) {
            enableRefreshLiveData.j(Boolean.FALSE);
        }
        callback.onSuccess(null);
    }

    @AdcApi(mainThread = true, name = "enable")
    public final void enable(@NotNull JSONObject options, @NotNull b.a callback) {
        e0<Boolean> enableRefreshLiveData;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1783272134")) {
            iSurgeon.surgeon$dispatch("1783272134", new Object[]{this, options, callback});
            return;
        }
        i.f(options, "options");
        i.f(callback, "callback");
        if (getPageViewModel() == null) {
            callback.a(ADCErrorType.CLIENT_ERROR, "Cannot enablePullRefresh");
            return;
        }
        AdcPageViewModel pageViewModel = getPageViewModel();
        if (pageViewModel != null && (enableRefreshLiveData = pageViewModel.getEnableRefreshLiveData()) != null) {
            enableRefreshLiveData.j(Boolean.TRUE);
        }
        callback.onSuccess(null);
    }

    @Override // com.aliexpress.adc.bridge.handlers.AbstractBridgeHandler
    public boolean runMainThread() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1627544100")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1627544100", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @AdcApi(mainThread = true, name = "setBackgroundColor")
    public final void setBackgroundColor(@NotNull JSONObject options, @NotNull b.a callback) {
        Integer numN;
        e0<Integer> refreshBackgroundColor;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-840114730")) {
            iSurgeon.surgeon$dispatch("-840114730", new Object[]{this, options, callback});
            return;
        }
        i.f(options, "options");
        i.f(callback, "callback");
        try {
            numN = com.aliexpress.adc.utils.i.n(options.getString("background_color"));
        } catch (Exception e) {
            e.printStackTrace();
            numN = null;
        }
        if (numN == null) {
            callback.a(ADCErrorType.TYPE_ERROR, "Params background_color invalid.");
            return;
        }
        if (getPageViewModel() == null) {
            callback.a(ADCErrorType.CLIENT_ERROR, "Set color failed.");
            return;
        }
        AdcPageViewModel pageViewModel = getPageViewModel();
        if (pageViewModel != null && (refreshBackgroundColor = pageViewModel.getRefreshBackgroundColor()) != null) {
            refreshBackgroundColor.j(numN);
        }
        callback.onSuccess(null);
    }

    @AdcApi(mainThread = true, name = "setColorScheme")
    public final void setColorScheme(@NotNull JSONObject options, @NotNull b.a callback) {
        e0<String> refreshColorScheme;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "520612457")) {
            iSurgeon.surgeon$dispatch("520612457", new Object[]{this, options, callback});
            return;
        }
        i.f(options, "options");
        i.f(callback, "callback");
        String string = options.getString("color_scheme");
        if (getPageViewModel() == null || TextUtils.isEmpty(string)) {
            callback.a(ADCErrorType.CLIENT_ERROR, "Set color scheme failed.");
            return;
        }
        AdcPageViewModel pageViewModel = getPageViewModel();
        if (pageViewModel != null && (refreshColorScheme = pageViewModel.getRefreshColorScheme()) != null) {
            refreshColorScheme.j(string);
        }
        callback.onSuccess(null);
    }

    @AdcApi(mainThread = true, name = "start")
    public final void start(@NotNull JSONObject options, @NotNull b.a callback) {
        e0<Boolean> refreshLiveData;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-541745757")) {
            iSurgeon.surgeon$dispatch("-541745757", new Object[]{this, options, callback});
            return;
        }
        i.f(options, "options");
        i.f(callback, "callback");
        if (getPageViewModel() == null) {
            callback.a(ADCErrorType.CLIENT_ERROR, "PullRefresh start failed.");
            return;
        }
        AdcPageViewModel pageViewModel = getPageViewModel();
        if (pageViewModel != null && (refreshLiveData = pageViewModel.getRefreshLiveData()) != null) {
            refreshLiveData.j(Boolean.TRUE);
        }
        callback.onSuccess(null);
    }

    @AdcApi(mainThread = true, name = "stop")
    public final void stop(@NotNull JSONObject options, @NotNull b.a callback) {
        e0<Boolean> refreshLiveData;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1972209019")) {
            iSurgeon.surgeon$dispatch("-1972209019", new Object[]{this, options, callback});
            return;
        }
        i.f(options, "options");
        i.f(callback, "callback");
        if (getPageViewModel() == null) {
            callback.a(ADCErrorType.CLIENT_ERROR, "PullRefresh stop failed.");
            return;
        }
        AdcPageViewModel pageViewModel = getPageViewModel();
        if (pageViewModel != null && (refreshLiveData = pageViewModel.getRefreshLiveData()) != null) {
            refreshLiveData.j(Boolean.FALSE);
        }
        callback.onSuccess(null);
    }
}
