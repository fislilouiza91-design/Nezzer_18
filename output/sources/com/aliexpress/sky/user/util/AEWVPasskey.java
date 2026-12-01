package com.aliexpress.sky.user.util;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.sky.auth.user.pojo.PasskeyVerifyAndLoginResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.taobao.message.msgboxtree.engine.FullExecuteInfo;
import java.util.HashMap;
import kotlin.Metadata;
import o61.g0;
import o61.h0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ)\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\f\u0010\rJG\u0010\u0014\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/sky/user/util/AEWVPasskey;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "<init>", "()V", "", "params", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "callback", "", "checkIsUnValid", "(Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Z", "action", FullExecuteInfo.OperationRecorder.OP_EXECUTE, "(Ljava/lang/String;Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Z", "isCreate", "ivToken", "identityScene", DictionaryKeys.V2_UMID, "isNeedLogin", "Lkotlin/l;", "verify", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLandroid/taobao/windvane/jsbridge/WVCallBackContext;)V", "Companion", "a", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AEWVPasskey extends WVApiPlugin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int ERROR_CODE_CHALLENGE_RESULT_NOT_EXPECTED = 405;
    public static final int ERROR_CODE_EXCEPTION = 9996;
    public static final int ERROR_CODE_IS_NOT_PASSKEY = 9989;
    public static final int ERROR_CODE_NOT_SUPPORT = 404;
    public static final int ERROR_CODE_REQUEST_JSON_FAILED = 9998;
    public static final int ERROR_CODE_SYSTEM_CALL_BACK_EMPTY = 9997;
    public static final int ERROR_CODE_SYSTEM_CALL_BACK_ERROR = 10001;
    public static final int ERROR_CODE_SYSTEM_CALL_BACK_NO_LOGIN_STATUS = 9995;
    public static final int ERROR_CODE_SYSTEM_GET_PASSKEY_ACCOUNT_RESULT_ERROR = 9991;
    public static final int ERROR_CODE_SYSTEM_GET_PASSKEY_ACCOUNT_RESULT_EXCEPTION = 9990;
    public static final int ERROR_CODE_SYSTEM_GET_PASSKEY_ACCOUNT_RESULT_FAILED = 9992;
    public static final int ERROR_CODE_VERIFY_RESULT_EMPTY = 9994;
    public static final int ERROR_CODE_VERIFY_USER_INFO_EMPTY = 9993;

    @NotNull
    public static final String ERROR_TYPE_CHALLENGE_REQUEST = "passkeyCheckChallengeMtopFail";

    @NotNull
    public static final String ERROR_TYPE_SYSTEM_CALLBACK = "passkeyCheckSystemCallbackFail";

    @NotNull
    public static final String ERROR_TYPE_VERIFY_MTOP_FAIL = "passkeyCheckSystemCallbackSuccessAndMtopFail";

    @NotNull
    public static final String ERROR_TYPE_VERIFY_PARAM_OR_SYSTEM_FAIL = "passkeyCheckVerifyFail";

    @NotNull
    public static final String TAG = "AEWVPasskey";

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVCallBackContext f40169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Boolean f40170b;

        public b(WVCallBackContext wVCallBackContext, Boolean bool) {
            this.f40169a = wVCallBackContext;
            this.f40170b = bool;
        }

        public final void a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "500659980")) {
                iSurgeon.surgeon$dispatch("500659980", new Object[]{this, str, str2, str3, str4});
                return;
            }
            try {
                a.a(str3, str4, this.f40170b, str2, str, this.f40169a);
            } catch (Exception e12) {
                dm.j.a("AEWVPasskeyVerifyAndLoginFailed", e12);
            }
        }

        public final void b(@Nullable PasskeyVerifyAndLoginResult passkeyVerifyAndLoginResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1869353378")) {
                iSurgeon.surgeon$dispatch("-1869353378", new Object[]{this, passkeyVerifyAndLoginResult});
            } else {
                a.b(passkeyVerifyAndLoginResult, this.f40169a, this.f40170b);
            }
        }
    }

    private final boolean checkIsUnValid(String params, WVCallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-708505800")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-708505800", new Object[]{this, params, callback})).booleanValue();
        }
        if (!h0.f64002a.c()) {
            WVResult wVResult = new WVResult();
            wVResult.addData("result", Boolean.FALSE);
            wVResult.addData("msgCode", (Object) 404);
            if (callback != null) {
                callback.error(wVResult);
            }
            HashMap map = new HashMap();
            map.put("errorType", "osVersionInvalid");
            c0.f(ERROR_TYPE_VERIFY_PARAM_OR_SYSTEM_FAIL, map);
            return true;
        }
        JSONObject object = JSON.parseObject(params);
        if (object == null) {
            WVResult wVResult2 = new WVResult();
            wVResult2.addData("result", Boolean.FALSE);
            wVResult2.addData("msgCode", Integer.valueOf(ERROR_CODE_REQUEST_JSON_FAILED));
            if (callback != null) {
                callback.error(wVResult2);
            }
            HashMap map2 = new HashMap();
            map2.put("errorType", "paramError");
            c0.f(ERROR_TYPE_VERIFY_PARAM_OR_SYSTEM_FAIL, map2);
            return true;
        }
        if (object.containsKey("isCreate") && object.containsKey("ivToken") && object.containsKey("identityScene") && object.containsKey(DictionaryKeys.V2_UMID)) {
            return false;
        }
        WVResult wVResult3 = new WVResult();
        wVResult3.addData("result", Boolean.FALSE);
        wVResult3.addData("msgCode", Integer.valueOf(ERROR_CODE_SYSTEM_CALL_BACK_EMPTY));
        HashMap map3 = new HashMap();
        map3.put("errorType", "paramError");
        c0.f(ERROR_TYPE_VERIFY_PARAM_OR_SYSTEM_FAIL, map3);
        if (callback != null) {
            callback.error(wVResult3);
        }
        return true;
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@NotNull String action, @NotNull String params, @Nullable WVCallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1778049548")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1778049548", new Object[]{this, action, params, callback})).booleanValue();
        }
        kotlin.jvm.internal.i.f(action, "action");
        kotlin.jvm.internal.i.f(params, "params");
        if (action.equals("verifyAndLogin")) {
            c0.f("passkeyCheckVerifyAndLoginCall", null);
            if (checkIsUnValid(params, callback)) {
                return true;
            }
            JSONObject object = JSON.parseObject(params);
            verify(object.getBoolean("isCreate"), object.getString("ivToken"), object.getString("identityScene"), object.getString(DictionaryKeys.V2_UMID), true, callback);
            return true;
        }
        if (!action.equals("verify")) {
            return false;
        }
        c0.f("passkeyCheckVerifyCall", null);
        if (checkIsUnValid(params, callback)) {
            return true;
        }
        JSONObject object2 = JSON.parseObject(params);
        verify(object2.getBoolean("isCreate"), object2.getString("ivToken"), object2.getString("identityScene"), object2.getString(DictionaryKeys.V2_UMID), false, callback);
        return true;
    }

    public final void verify(@Nullable Boolean isCreate, @Nullable String ivToken, @Nullable String identityScene, @Nullable String umidToken, boolean isNeedLogin, @Nullable WVCallBackContext callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-852803221")) {
            iSurgeon.surgeon$dispatch("-852803221", new Object[]{this, isCreate, ivToken, identityScene, umidToken, Boolean.valueOf(isNeedLogin), callback});
            return;
        }
        try {
            g0.f64000a.e0(new b(callback, isCreate), Boolean.valueOf(kotlin.jvm.internal.i.a(isCreate, Boolean.TRUE)), ivToken, identityScene, umidToken, isNeedLogin);
        } catch (Exception e12) {
            dm.j.a("AEWVPasskeyVerifyAndLoginFailed", e12);
        }
    }
}
