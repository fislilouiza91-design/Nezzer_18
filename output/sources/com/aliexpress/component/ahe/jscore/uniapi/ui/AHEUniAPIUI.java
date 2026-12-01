package com.aliexpress.component.ahe.jscore.uniapi.ui;

import android.content.Context;
import com.ahe.jscore.jni.JSExport;
import com.ahe.jscore.sdk.api.AHECallBackContext;
import com.ahe.jscore.sdk.api.AHEModule;
import com.ahe.jscore.sdk.api.ModuleType;
import com.ahe.jscore.sdk.context.AHEJSContext;
import com.ahe.jscore.sdk.module.BaseProperty;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.push.service.subscribe.NotificationStatusCallback;
import com.aliexpress.module.share.service.interf.GetShortUrlCallback;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zs.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J&\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J&\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J&\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007¨\u0006\u000e"}, d2 = {"Lcom/aliexpress/component/ahe/jscore/uniapi/ui/AHEUniAPIUI;", "Lcom/ahe/jscore/sdk/module/BaseProperty;", "()V", "confirmDialog", "", "jsContext", "Lcom/ahe/jscore/sdk/context/AHEJSContext;", "params", "Lcom/alibaba/fastjson/JSONObject;", "callback", "Lcom/ahe/jscore/sdk/api/AHECallBackContext;", "showPushReminderAlert", "showSharePanel", "showToast", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@AHEModule(moduleType = ModuleType.AHE_CALL, name = "ui", priority = GetShortUrlCallback.OTHER_ERROR)
public final class AHEUniAPIUI extends BaseProperty {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AHECallBackContext f25399a;

        public a(AHECallBackContext aHECallBackContext) {
            this.f25399a = aHECallBackContext;
        }

        public final void a(@Nullable Serializable serializable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2037460847")) {
                iSurgeon.surgeon$dispatch("-2037460847", new Object[]{this, serializable});
                return;
            }
            AHECallBackContext aHECallBackContext = this.f25399a;
            if (aHECallBackContext == null) {
                return;
            }
            AHECallBackContext.onResult$default(aHECallBackContext, Boolean.FALSE, null, null, 6, null);
        }

        public final void b(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "905011792")) {
                iSurgeon.surgeon$dispatch("905011792", new Object[]{this, obj});
                return;
            }
            AHECallBackContext aHECallBackContext = this.f25399a;
            if (aHECallBackContext == null) {
                return;
            }
            AHECallBackContext.onResult$default(aHECallBackContext, Boolean.TRUE, null, null, 6, null);
        }
    }

    public static final class b implements NotificationStatusCallback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AHECallBackContext f25400a;

        public b(AHECallBackContext aHECallBackContext) {
            this.f25400a = aHECallBackContext;
        }

        @Override // com.aliexpress.module.push.service.subscribe.NotificationStatusCallback
        public final void onStatusGet(boolean z12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "629826538")) {
                iSurgeon.surgeon$dispatch("629826538", new Object[]{this, Boolean.valueOf(z12)});
                return;
            }
            AHECallBackContext aHECallBackContext = this.f25400a;
            if (aHECallBackContext == null) {
                return;
            }
            AHECallBackContext.onResult$default(aHECallBackContext, Boolean.valueOf(z12), null, null, 6, null);
        }
    }

    @JSExport
    @Nullable
    public final Object confirmDialog(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-562786735")) {
            return iSurgeon.surgeon$dispatch("-562786735", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        if (params == null) {
            if (callback == null) {
                return null;
            }
            AHECallBackContext.onResult$default(callback, null, 10000, "params is null", 1, null);
            return null;
        }
        a aVar = new a(callback);
        e eVar = e.f75659a;
        Context context = jsContext.getContext();
        i.e(context, "jsContext.context");
        eVar.a(context, params, aVar);
        return null;
    }

    @JSExport
    @Nullable
    public final Object showPushReminderAlert(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1785746362")) {
            return iSurgeon.surgeon$dispatch("-1785746362", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        xs.b.f73333a.c(jsContext.getContext(), new b(callback));
        return null;
    }

    @JSExport
    @Nullable
    public final Object showSharePanel(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1787974869")) {
            return iSurgeon.surgeon$dispatch("1787974869", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        if (params != null) {
            zs.a.a(jsContext.getContext(), params);
        }
        return null;
    }

    @JSExport
    @Nullable
    public final Object showToast(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "227354639")) {
            return iSurgeon.surgeon$dispatch("227354639", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        String string = params == null ? null : params.getString("content");
        Integer numValueOf = params == null ? null : Integer.valueOf(params.getIntValue("duration"));
        if (numValueOf == null || numValueOf.intValue() <= 0) {
            numValueOf = 2;
        }
        if (string != null) {
            e.f75659a.b(numValueOf.intValue(), string);
        }
        return null;
    }
}
