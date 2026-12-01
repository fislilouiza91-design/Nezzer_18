package com.taobao.android.abilitykit.utils;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.taobao.accs.common.Constants;
import com.taobao.analysis.v3.FalcoBusinessSpan;
import com.taobao.analysis.v3.FalcoGlobalTracer;
import com.taobao.analysis.v3.FalcoSpan;
import com.taobao.analysis.v3.FalcoStage;
import com.taobao.analysis.v3.FalcoTracer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AKFullTraceUtil {
    private static final String ACTION = "action";
    private static final String SCENE = "scene";
    private static final String STAGE = "stage";

    @Nullable
    public static FalcoBusinessSpan buildSpanWithBizType(String str, JSONObject jSONObject) {
        FalcoTracer falcoTracer;
        String string = JsonUtil.getString(jSONObject, SCENE, null);
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(str) || !isStartWithFTData(jSONObject) || (falcoTracer = FalcoGlobalTracer.get()) == null) {
            return null;
        }
        return falcoTracer.buildSpan(str, string).startBusinessSpan();
    }

    @Nullable
    public static FalcoStage buildStageWithSpan(FalcoSpan falcoSpan, @Nullable JSONObject jSONObject) {
        if (falcoSpan == null || !isStartStageWithFTData(jSONObject)) {
            return null;
        }
        return falcoSpan.customStage(JsonUtil.getString(jSONObject, STAGE, null));
    }

    public static boolean isFinishSpanWithFTData(JSONObject jSONObject) {
        return isFinishWithFTData(jSONObject);
    }

    @Deprecated
    public static boolean isFinishWithFTData(JSONObject jSONObject) {
        return "finish".equals(JsonUtil.getString(jSONObject, "action", null));
    }

    public static boolean isStartSpanWithFTData(JSONObject jSONObject) {
        return isStartWithFTData(jSONObject) && !TextUtils.isEmpty(JsonUtil.getString(jSONObject, SCENE, null));
    }

    public static boolean isStartStageWithFTData(@Nullable JSONObject jSONObject) {
        return !TextUtils.isEmpty(JsonUtil.getString(jSONObject, STAGE, null));
    }

    @Deprecated
    public static boolean isStartWithFTData(JSONObject jSONObject) {
        return Constants.KEY_START.equals(JsonUtil.getString(jSONObject, "action", null));
    }
}
