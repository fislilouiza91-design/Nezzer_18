package com.aliexpress.component.ahe.jscore.uniapi.util;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.core.app.z;
import bt.d;
import c1.i;
import com.ahe.jscore.jni.JSExport;
import com.ahe.jscore.sdk.api.AHECallBackContext;
import com.ahe.jscore.sdk.api.AHEModule;
import com.ahe.jscore.sdk.api.ModuleType;
import com.ahe.jscore.sdk.context.AHEJSContext;
import com.ahe.jscore.sdk.module.BaseProperty;
import com.ahe.jscore.sdk.util.UIThreadUtil;
import com.alibaba.aliexpresshd.home.splash.k;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.order.ui.l;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.jscore.uniapi.util.AHEUniAPIUtil;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import mtopsdk.mtop.domain.MtopResponse;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ts.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J&\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J&\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J&\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J&\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J&\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/component/ahe/jscore/uniapi/util/AHEUniAPIUtil;", "Lcom/ahe/jscore/sdk/module/BaseProperty;", "()V", "getSystemPushStatus", InitSecurityBridge.BLANK_STRING, "jsContext", "Lcom/ahe/jscore/sdk/context/AHEJSContext;", "params", "Lcom/alibaba/fastjson/JSONObject;", "callback", "Lcom/ahe/jscore/sdk/api/AHECallBackContext;", "getTimeStamp", "gotoPermissionSetting", "saveImageToLocal", "sendMtop", "subscribePush", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@AHEModule(moduleType = ModuleType.AHE_CALL, name = "util", priority = 99)
public final class AHEUniAPIUtil extends BaseProperty {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a implements i.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AHECallBackContext a;

        public a(AHECallBackContext aHECallBackContext) {
            this.a = aHECallBackContext;
        }

        public static void a(AHECallBackContext aHECallBackContext) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1793303503")) {
                iSurgeon.surgeon$dispatch("-1793303503", new Object[]{aHECallBackContext});
            } else {
                if (aHECallBackContext == null) {
                    return;
                }
                AHECallBackContext.onResult$default(aHECallBackContext, Boolean.FALSE, (Integer) null, (String) null, 6, (Object) null);
            }
        }

        public static void b(AHECallBackContext aHECallBackContext) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1978030741")) {
                iSurgeon.surgeon$dispatch("1978030741", new Object[]{aHECallBackContext});
            } else {
                if (aHECallBackContext == null) {
                    return;
                }
                AHECallBackContext.onResult$default(aHECallBackContext, Boolean.TRUE, (Integer) null, (String) null, 6, (Object) null);
            }
        }

        public final void error(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "419304435")) {
                iSurgeon.surgeon$dispatch("419304435", new Object[]{this, str});
            } else {
                UIThreadUtil.runOnUiThread(new l(this.a, 4));
            }
        }

        public final void success() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "220483470")) {
                iSurgeon.surgeon$dispatch("220483470", new Object[]{this});
            } else {
                UIThreadUtil.runOnUiThread(new com.aliexpress.android.aehome.modules.motion.b(this.a, 3));
            }
        }
    }

    public static final class b implements ts.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AHECallBackContext a;

        public b(AHECallBackContext aHECallBackContext) {
            this.a = aHECallBackContext;
        }

        public static void b(AHECallBackContext aHECallBackContext, JSONObject jSONObject, MtopResponse mtopResponse) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-780198418")) {
                iSurgeon.surgeon$dispatch("-780198418", new Object[]{aHECallBackContext, jSONObject, mtopResponse});
            } else {
                if (aHECallBackContext == null) {
                    return;
                }
                aHECallBackContext.onResult(jSONObject, mtopResponse == null ? null : Integer.valueOf(mtopResponse.getResponseCode()), mtopResponse != null ? mtopResponse.getRetMsg() : null);
            }
        }

        public static void c(AHECallBackContext aHECallBackContext, JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1049073290")) {
                iSurgeon.surgeon$dispatch("1049073290", new Object[]{aHECallBackContext, jSONObject});
            } else {
                if (aHECallBackContext == null) {
                    return;
                }
                AHECallBackContext.onResult$default(aHECallBackContext, jSONObject, (Integer) null, (String) null, 6, (Object) null);
            }
        }

        @Override // ts.a
        public final void a(@Nullable final JSONObject jSONObject, @NotNull JSONObject jSONObject2, @Nullable final MtopResponse mtopResponse) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1950053660")) {
                iSurgeon.surgeon$dispatch("-1950053660", new Object[]{this, jSONObject, jSONObject2, mtopResponse});
                return;
            }
            Boolean bool = jSONObject.getBoolean("ok");
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            final AHECallBackContext aHECallBackContext = this.a;
            if (!zBooleanValue) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: xb0.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        AHEUniAPIUtil.b.b(aHECallBackContext, jSONObject, mtopResponse);
                    }
                });
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("result", jSONObject);
            jSONObject3.put("apmInfo", jSONObject2);
            jSONObject3.put("originResponse", mtopResponse == null ? null : mtopResponse.getDataJsonObject());
            new Handler(Looper.getMainLooper()).post(new com.aliexpress.module.home.homev3.view.manager.b(aHECallBackContext, jSONObject3, 2));
        }
    }

    public static final class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AHECallBackContext a;

        public c(AHECallBackContext aHECallBackContext) {
            this.a = aHECallBackContext;
        }

        public final void a(Serializable serializable) {
            JSONObject jSONObject = (JSONObject) serializable;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-330270292")) {
                iSurgeon.surgeon$dispatch("-330270292", new Object[]{this, jSONObject});
                return;
            }
            AHECallBackContext aHECallBackContext = this.a;
            if (aHECallBackContext == null) {
                return;
            }
            aHECallBackContext.onResult(jSONObject, Integer.valueOf(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GOOGLE_PLAY_SERVICE_IS_NOT_AVAILABLE_USER_CAN_RECOVERY), "onFail");
        }

        public final void b(Object obj) {
            JSONObject jSONObject = (JSONObject) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-618689461")) {
                iSurgeon.surgeon$dispatch("-618689461", new Object[]{this, jSONObject});
                return;
            }
            AHECallBackContext aHECallBackContext = this.a;
            if (aHECallBackContext == null) {
                return;
            }
            AHECallBackContext.onResult$default(aHECallBackContext, jSONObject, (Integer) null, (String) null, 6, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getSystemPushStatus$lambda-3, reason: not valid java name */
    public static final void m960getSystemPushStatus$lambda3(AHECallBackContext aHECallBackContext) {
        AHECallBackContext aHECallBackContext2;
        Object obj;
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1005331659")) {
            iSurgeon.surgeon$dispatch("1005331659", new Object[]{aHECallBackContext});
            return;
        }
        try {
            boolean zA = new z(com.aidc.immortal.a.a).a();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("originalStatus", Boolean.valueOf(zA));
            jSONObject.put(INoCaptchaComponent.status, Boolean.valueOf(zA));
            if (aHECallBackContext == null) {
                lVar = null;
                aHECallBackContext2 = aHECallBackContext;
            } else {
                aHECallBackContext2 = aHECallBackContext;
                try {
                    AHECallBackContext.onResult$default(aHECallBackContext2, jSONObject, (Integer) null, (String) null, 6, (Object) null);
                    lVar = kotlin.l.a;
                } catch (Throwable th) {
                    th = th;
                    obj = Result.constructor-impl(g.a(th));
                }
            }
            obj = Result.constructor-impl(lVar);
        } catch (Throwable th2) {
            th = th2;
            aHECallBackContext2 = aHECallBackContext;
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            JSONObject jSONObject2 = new JSONObject();
            if (aHECallBackContext2 == null) {
                return;
            }
            aHECallBackContext2.onResult(jSONObject2, -1, kotlin.jvm.internal.i.l(th3.getMessage(), "getSystemPushStatus error:"));
        }
    }

    @JSExport
    @Nullable
    public final Object getSystemPushStatus(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1657023452")) {
            return iSurgeon.surgeon$dispatch("-1657023452", new Object[]{this, jsContext, params, callback});
        }
        kotlin.jvm.internal.i.f(jsContext, "jsContext");
        UIThreadUtil.runOnUiThread(new k(callback, 4));
        return null;
    }

    @JSExport
    @Nullable
    public final Object getTimeStamp(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-245744421")) {
            return iSurgeon.surgeon$dispatch("-245744421", new Object[]{this, jsContext, params, callback});
        }
        kotlin.jvm.internal.i.f(jsContext, "jsContext");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (callback != null) {
            AHECallBackContext.onResult$default(callback, Long.valueOf(jCurrentTimeMillis), (Integer) null, (String) null, 6, (Object) null);
        }
        return Long.valueOf(jCurrentTimeMillis);
    }

    @JSExport
    @Nullable
    public final Object gotoPermissionSetting(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1962876969")) {
            return iSurgeon.surgeon$dispatch("-1962876969", new Object[]{this, jsContext, params, callback});
        }
        kotlin.jvm.internal.i.f(jsContext, "jsContext");
        d.a.a(jsContext.getContext());
        return Boolean.TRUE;
    }

    @JSExport
    @Nullable
    public final Object saveImageToLocal(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-27255831")) {
            return iSurgeon.surgeon$dispatch("-27255831", new Object[]{this, jsContext, params, callback});
        }
        kotlin.jvm.internal.i.f(jsContext, "jsContext");
        String string = params == null ? null : params.getString(DialogData.ActionBtn.ACTION_URL);
        if (string == null) {
            return null;
        }
        a aVar = new a(callback);
        bt.c cVar = bt.c.a;
        Context context = jsContext.getContext();
        kotlin.jvm.internal.i.e(context, "jsContext.context");
        cVar.a(context, string, aVar);
        return null;
    }

    @JSExport
    @Nullable
    public final Object sendMtop(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "431286571")) {
            return iSurgeon.surgeon$dispatch("431286571", new Object[]{this, jsContext, params, callback});
        }
        kotlin.jvm.internal.i.f(jsContext, "jsContext");
        if (params == null) {
            return null;
        }
        e.b(params, new b(callback));
        return null;
    }

    @JSExport
    @Nullable
    public final Object subscribePush(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-299800975")) {
            return iSurgeon.surgeon$dispatch("-299800975", new Object[]{this, jsContext, params, callback});
        }
        kotlin.jvm.internal.i.f(jsContext, "jsContext");
        if ((params == null ? null : params.getJSONObject("subscribeConfig")) != null) {
            xs.b.a.d(jsContext.getContext(), params.toString(), new c(callback));
            return null;
        }
        if (callback == null) {
            return null;
        }
        AHECallBackContext.onResult$default(callback, (Object) null, Integer.valueOf(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GOOGLE_PLAY_SERVICE_IS_NOT_AVAILABLE_USER_CAN_RECOVERY), "subscribeConfig is null", 1, (Object) null);
        return null;
    }
}
