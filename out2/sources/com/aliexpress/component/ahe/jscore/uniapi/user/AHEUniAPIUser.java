package com.aliexpress.component.ahe.jscore.uniapi.user;

import android.content.Context;
import at.b;
import com.ahe.jscore.jni.JSExport;
import com.ahe.jscore.sdk.api.AHECallBackContext;
import com.ahe.jscore.sdk.api.AHEModule;
import com.ahe.jscore.sdk.api.ModuleType;
import com.ahe.jscore.sdk.context.AHEJSContext;
import com.ahe.jscore.sdk.module.BaseProperty;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.dataparser.AHEDataParserAeUserInfo;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J6\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0018\u0010\u0007\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007J&\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\r2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007J&\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\r2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/component/ahe/jscore/uniapi/user/AHEUniAPIUser;", "Lcom/ahe/jscore/sdk/module/BaseProperty;", "()V", "getUserInfo", InitSecurityBridge.BLANK_STRING, "jsContext", "Lcom/ahe/jscore/sdk/context/AHEJSContext;", "params", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "callback", "Lcom/ahe/jscore/sdk/api/AHECallBackContext;", "isLogin", "Lcom/alibaba/fastjson/JSONObject;", "login", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@AHEModule(moduleType = ModuleType.AHE_CALL, name = "user", priority = 99)
public final class AHEUniAPIUser extends BaseProperty {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AHECallBackContext a;

        public a(AHECallBackContext aHECallBackContext) {
            this.a = aHECallBackContext;
        }

        public final void a(Serializable serializable) {
            JSONObject jSONObject = (JSONObject) serializable;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "193879907")) {
                iSurgeon.surgeon$dispatch("193879907", new Object[]{this, jSONObject});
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
            if (InstrumentAPI.support(iSurgeon, "2133767988")) {
                iSurgeon.surgeon$dispatch("2133767988", new Object[]{this, jSONObject});
                return;
            }
            AHECallBackContext aHECallBackContext = this.a;
            if (aHECallBackContext == null) {
                return;
            }
            AHECallBackContext.onResult$default(aHECallBackContext, jSONObject, (Integer) null, (String) null, 6, (Object) null);
        }
    }

    @JSExport
    @Nullable
    public final Object getUserInfo(@NotNull AHEJSContext jsContext, @Nullable Map<String, String> params, @Nullable AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "839890605")) {
            return iSurgeon.surgeon$dispatch("839890605", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        JSONObject userInfo = AHEDataParserAeUserInfo.getUserInfo();
        if (callback == null) {
            return userInfo;
        }
        AHECallBackContext.onResult$default(callback, userInfo, (Integer) null, (String) null, 6, (Object) null);
        return userInfo;
    }

    @JSExport
    @Nullable
    public final Object isLogin(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1792472824")) {
            return iSurgeon.surgeon$dispatch("-1792472824", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        boolean zB = b.a.b();
        if (callback != null) {
            AHECallBackContext.onResult$default(callback, Boolean.valueOf(zB), (Integer) null, (String) null, 6, (Object) null);
        }
        return Boolean.valueOf(zB);
    }

    @JSExport
    @Nullable
    public final Object login(@NotNull AHEJSContext jsContext, @Nullable JSONObject params, @Nullable AHECallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1546227458")) {
            return iSurgeon.surgeon$dispatch("-1546227458", new Object[]{this, jsContext, params, callback});
        }
        i.f(jsContext, "jsContext");
        a aVar = new a(callback);
        b bVar = b.a;
        Context context = jsContext.getContext();
        i.e(context, "jsContext.context");
        bVar.c(context, aVar);
        l lVar = l.a;
        if (callback == null) {
            return null;
        }
        AHECallBackContext.onResult$default(callback, lVar, (Integer) null, (String) null, 6, (Object) null);
        return null;
    }
}
