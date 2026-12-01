package com.taobao.android.abilitykit.utils;

import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityGlobalCenter;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p7.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000fR\u0014\u0010\u0015\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0016\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u000fR\u0014\u0010\u0017\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u000fR\u0014\u0010\u0018\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u000fR\u0014\u0010\u0019\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/taobao/android/abilitykit/utils/AppMonitorUtils;", "", "<init>", "()V", "Lcom/taobao/android/abilitykit/AKAbilityRuntimeContext;", "akCtx", "Lcom/taobao/android/abilitykit/AKBaseAbilityData;", "akData", "Lcom/taobao/android/abilitykit/AKAbilityErrorResult;", "akErrorRet", "Lkotlin/l;", "alarmFail", "(Lcom/taobao/android/abilitykit/AKAbilityRuntimeContext;Lcom/taobao/android/abilitykit/AKBaseAbilityData;Lcom/taobao/android/abilitykit/AKAbilityErrorResult;)V", "", "TYPE_SUCCESS", "Ljava/lang/String;", "TYPE_FAIL", "TYPE_COUNTER", "P_KEY_POINT", "P_KEY_MODULE", "P_KEY_ERROR_CODE", "P_KEY_ERROR_MSG", "P_KEY_DATA", "P_KEY_ARG", "P_KEY_VALUE", "P_KEY_THIS", "ability_kit_release"}, k = 1, mv = {1, 4, 0})
public final class AppMonitorUtils {
    public static final AppMonitorUtils INSTANCE = new AppMonitorUtils();

    @NotNull
    public static final String P_KEY_ARG = "arg";

    @NotNull
    public static final String P_KEY_DATA = "data";

    @NotNull
    public static final String P_KEY_ERROR_CODE = "errorCode";

    @NotNull
    public static final String P_KEY_ERROR_MSG = "errorMsg";

    @NotNull
    public static final String P_KEY_MODULE = "module";

    @NotNull
    public static final String P_KEY_POINT = "point";
    private static final String P_KEY_THIS = "__callFromThisAlarm__";

    @NotNull
    public static final String P_KEY_VALUE = "value";

    @NotNull
    public static final String TYPE_COUNTER = "appMonitorCounter";

    @NotNull
    public static final String TYPE_FAIL = "appMonitorFail";

    @NotNull
    public static final String TYPE_SUCCESS = "appMonitorSuccess";

    private AppMonitorUtils() {
    }

    @JvmStatic
    public static final void alarmFail(@NotNull AKAbilityRuntimeContext akCtx, @Nullable AKBaseAbilityData akData, @NotNull AKAbilityErrorResult akErrorRet) {
        b megaEnv;
        i.g(akCtx, "akCtx");
        i.g(akErrorRet, "akErrorRet");
        if (JsonUtil.getBoolean(akData != null ? akData.getParams() : null, P_KEY_THIS, false)) {
            return;
        }
        Pair pair = new Pair(P_KEY_THIS, Boolean.TRUE);
        Pair pair2 = new Pair("module", "AbilityKit");
        Pair pair3 = new Pair(P_KEY_POINT, "ExecuteException");
        AKAbilityError result = akErrorRet.getResult();
        Pair pair4 = new Pair("errorCode", result != null ? Integer.valueOf(result.getErrorId()) : null);
        AKAbilityError result2 = akErrorRet.getResult();
        Pair pair5 = new Pair("errorMsg", result2 != null ? result2.getErrorMsg() : null);
        Context context = akCtx.getContext();
        Pair pair6 = new Pair("app", context != null ? context.getPackageName() : null);
        AKAbilityEngine abilityEngine = akCtx.getAbilityEngine();
        JSONObject jSONObject = new JSONObject(i0.k(new Pair[]{pair, pair2, pair3, new Pair("data", new JSONObject(i0.k(new Pair[]{pair4, pair5, new Pair(P_KEY_ARG, new JSONObject(i0.k(new Pair[]{pair6, new Pair("bizId", (abilityEngine == null || (megaEnv = abilityEngine.getMegaEnv()) == null) ? null : megaEnv.b), new Pair("namespace", AKAbilityGlobalCenter.getToolInterface().adjustedBizID(akCtx.getAbilityEngine())), new Pair("abilityType", akData != null ? akData.getAbilityType() : null), new Pair("params", akData != null ? akData.getParams() : null)})).toJSONString())})))}));
        AbilityUtils.exeAbility$default(TYPE_FAIL, jSONObject, akCtx, null, false, 8, null);
        AKAbilityGlobalCenter.getRemoteLog().loge("AbilityKitErr", jSONObject.toJSONString());
    }
}
