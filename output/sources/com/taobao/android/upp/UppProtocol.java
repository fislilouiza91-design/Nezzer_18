package com.taobao.android.upp;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ucp.UcpResponse;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface UppProtocol {
    public static final String KEY_FIND_SOLUTION_STEP = "find_solution";
    public static final String KEY_SOLUTION_FINISHED_STEP = "solution_finish";
    public static final String KEY_SOLUTION_GET_INPUT_STEP = "solution_get_input";
    public static final String KEY_SOLUTION_MODEL_STEP = "solution_model";
    public static final String KEY_SOLUTION_PREPARE_STEP = "solution_prepare";
    public static final String KEY_SOLUTION_RUNNABLE_STEP = "solution_runnable";
    public static final String KEY_UPP_SCHEME_PARAMS_ALGORITHM = "bizParamsForAlg";
    public static final String KEY_UPP_SCHEME_PARAMS_BIZ_DATA = "candidates";
    public static final String KEY_UPP_SCHEME_PARAMS_UPP_INFO = "upp";
    public static final String UPP_DOWNGRADE = "UPPInnerDowngradeCode";

    @Deprecated
    public interface Callback {
        void onResult(JSONObject jSONObject);
    }

    public interface Callback2 {
        void onResult(UcpResponse ucpResponse);
    }

    public interface SceneCallback extends UCPCallBack<Map<String, UcpResponse>> {
        void onResult(Map<String, UcpResponse> map);
    }

    public interface UCPCallBack<T> {
        void onResult(T t7);
    }

    void addBizFeatures(Map<String, Object> map, String str);

    boolean isDisableWithSchemeIdAndBizIdString(String str);

    boolean isUppEnabled();

    @Deprecated
    String registerResourceScheme(@Nullable String str, @Nullable Object obj, @NonNull String str2, JSONObject jSONObject, @NonNull Callback2 callback2);

    @Deprecated
    String registerResourceSpace(@Nullable String str, @Nullable Activity activity, @NonNull String str2);

    @Deprecated
    String registerResourceSpace(@Nullable String str, @Nullable Activity activity, @NonNull String str2, JSONObject jSONObject, @NonNull Callback callback);

    @Deprecated
    String registerResourceSpace(@NonNull String str, JSONObject jSONObject, @NonNull Callback callback);

    @Deprecated
    String registerResourceSpace(@Nullable String str, @Nullable Object obj, @NonNull String str2, JSONObject jSONObject, @NonNull Callback callback);

    void registerUCPPlans(JSONObject jSONObject, JSONObject jSONObject2, String str, Activity activity, Callback2 callback2, Callback callback);

    String registerUCPResourceScheme(@NonNull String str, JSONObject jSONObject, @Nullable String str2, @Nullable Object obj);

    String registerUCPResourceScheme(@NonNull String str, JSONObject jSONObject, @Nullable String str2, @Nullable Object obj, @NonNull Callback2 callback2);

    @Deprecated
    void registerUPPCallbackWithScene(@Nullable String str, @Nullable Activity activity, @NonNull Callback callback);

    void registerUPPCallbackWithScene(@Nullable String str, @Nullable Object obj, @NonNull Callback callback);

    void registerUPPCallbackWithScene(@Nullable String str, @Nullable Object obj, @NonNull SceneCallback sceneCallback);

    void sendUCPEventWithScene(String str, String str2, JSONObject jSONObject);

    void unRegisterUPPCallbackWithScene(@Nullable String str, @Nullable Activity activity);

    void unregisterResourceSpace(@NonNull String str);
}
