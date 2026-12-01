package com.taobao.monitor.adapter.init;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.DataflowMonitorModel;
import com.taobao.analysis.v3.Constants;
import com.taobao.monitor.ProcedureGlobal;
import com.taobao.monitor.adapter.common.TBAPMConstants;
import com.taobao.monitor.common.ProcedureConstants;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.common.PageVisibleAlgorithm;
import com.taobao.monitor.impl.common.config.SamplingConfig;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.performance.common.ParseUtil;
import com.taobao.monitor.storage.ProcedureStorage;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.Map;
import java.util.Random;
import m7.c;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ApmConfigChangeHelper {
    public static final String BATTERY_CANARY_SAMPLE = "battery_canary_sample";
    public static final String BLOCK_STACK_SAMPLE = "block_stack_sample";
    public static final String CUSTOM_PAGE_SAMPLE = "custom_page_sample";
    public static final String DEFAULT_ALGORITHM = "default_algorithm";
    private static final float DEFAULT_SAMPLE = 1.0f;
    public static final String END_WEEX_PROCEDURE_F2B = "end_weex_procedure_in_f2b";
    public static final String FILTERED_PAGE_TAG_SAMPLE = "filtered_page_tag_sample";
    public static final String FIX_REMOVE_SAMPLE = "fix_remove_sample";
    public static final String FRAGMENT_LIFECYCLE_SAMPLE = "fragment_lifecycle_sample";
    public static final String FRAGMENT_PAGE_LOAD_SAMPLE = "fragment_page_load_sample";
    public static final String FRAME_DATA_SAMPLE = "frame_data_sample";
    public static final String GLOBAL_PAGE_SAMPLE = "global_page_sample";
    public static final String GLOBAL_SAMPLE = "global_sample";
    public static final String HOT_LAUNCH_SAMPLE = "hot_launch_sample";
    public static final String IMAGE_PROCESSOR_SAMPLE = "image_processor_sample";
    private static final String IS_APM = "isApm";
    public static final String LAUNCHER_PROCESSOR_SAMPLE = "launcher_sample";
    public static final String LOOPER_OBSERVER_SAMPLE = "looper_observer_sample";
    public static final String MAIN_THREAD_MONITOR_SAMPLE = "main_thread_monitor_sample";
    public static final String NEED_ACTIVITY_PAGE = "need_activity_page";
    public static final String NEED_ASYNC_TO_SYNC_TIME = "need_async_to_sync_time";
    public static final String NEED_BG_2_FG_FILL_IN_PROCEDURE = "need_bg2fg_fillin_procedure";
    public static final String NEED_CANVAS_ALGORITHM = "need_canvas_algorithm";
    public static final String NEED_DISPATCH_RENDER_STANDARD = "need_dispatch_render_standard";
    public static final String NEED_DOWNGRADE_HOOK_AM_TO_28 = "need_downgrade_hook_AM_to_28";
    public static final String NEED_FINGER_SCROLL_FPS = "need_finger_scroll_fps";
    public static final String NEED_FIRST_FRAME = "need_first_frame";
    public static final String NEED_FIX_PAGE_CAST_ERROR = "need_fix_page_cast_error";
    public static final String NEED_FRAME_METRICS = "need_frame_metrics";
    public static final String NEED_FRAME_METRICS_QUEUE = "need_frame_metrics_block_queue";
    public static final String NEED_LAUNCH_VISIBLE_CALCULATE_CHANGE = "need_launch_visible_calculate_change";
    public static final String NEED_LIFECYCLE_POINT_IN_MAIN = "need_lifecycle_point_in_main";
    public static final String NEED_PAGE_PSS = "need_page_pss";
    public static final String NEED_PROCEDURE_PARAM_MAP_COPY = "need_procedure_param_map_copy";
    public static final String NEED_RUNTIME_INFO = "need_runtime_info";
    public static final String NEED_SCROLL_HITCH_RATE = "need_scroll_hitch_rate";
    public static final String NEED_SENSOR_PROXY = "need_sensor_proxy";
    public static final String NEED_SHADOW_ALGORITHM = "need_shadow_algorithm";
    public static final String NEED_SPECIFIC_VIEW_AREA_ALGORITHM = "need_specific_view_area_algorithm";
    public static final String NEED_START_ACTIVITY_TRACE_SWITCH = "need_start_activity_trace_switch";
    public static final String NEED_WEEX_PROCEDURE_PARENT = "need_weex_procedure_parent";
    public static final String NEED_WINDOW_PROXY = "need_window_proxy";
    public static final String NEED_WX_END_RUNTIME_INFO = "need_wx_runtime_info";
    public static final String NETWORK_PROCESSOR_SAMPLE = "network_processor_sample";
    public static final String NETWORK_SAMPLE = "network_sample";
    public static final String NEXT_LAUNCH_UPLOAD_SAMPLE = "next_launch_upload_sample";
    public static final String OPEN_BAD_TOKEN_HOOK = "open_bad_token_hook";
    public static final String ORANGE_NAMESPACE = "applicationmonitor";
    public static final String PAGES_SAMPLE_WHEN_OPEN = "pages_sample_when_open";
    public static final String PAGE_LOAD_SAMPLE = "page_load_sample";
    public static final String SPECIAL_PAGE_SAMPLE = "special_page_sample";
    public static final String SUBTASK_SAMPLE = "subtask_sample";
    public static final String SUPPORT_MASTER_VIEW = "support_master_view";
    private static final String TAG = "ApmConfigChaneHelper";
    public static final String UPDATE_PAGE_DATA_SAMPLE = "update_page_data_sample";
    public static final String USE_NEW_APM_SAMPLE = "use_new_apm_sample";
    public static final String UT_NETWORK_SAMPLE = "ut_network_sample";
    public static final String WEEX_PROCESSOR_SAMPLE = "weex_processor_sample";
    public static final String WINDVANE_H5_SAMPLE = "windvane_h5_sample";
    public static final String WINDVANE_UC_T2_SAMPLE = "windvane_uc_t2_sample";
    private static boolean sIsHighPriority = false;

    @Deprecated
    private static void endWeexProcedureInf2bSwitch(Map<String, String> map, boolean z12, SharedPreferences.Editor editor) {
        if (!z12) {
            DynamicConstants.endWeexProcedureInf2b = true;
            return;
        }
        if (map.containsKey(END_WEEX_PROCEDURE_F2B)) {
            String str = map.get(END_WEEX_PROCEDURE_F2B);
            if (!TextUtils.isEmpty(str)) {
                boolean zEquals = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(str);
                DynamicConstants.endWeexProcedureInf2b = zEquals;
                editor.putBoolean(END_WEEX_PROCEDURE_F2B, zEquals);
            }
        }
        DataLoggerUtils.log(TAG, END_WEEX_PROCEDURE_F2B, Boolean.valueOf(DynamicConstants.endWeexProcedureInf2b));
    }

    private static float genRandNumber() {
        float fNextFloat = new Random(System.currentTimeMillis()).nextFloat();
        DataLoggerUtils.log(TAG, "computeRandomSample", Float.valueOf(fNextFloat));
        return fNextFloat;
    }

    private static boolean getOrangeSampleSwitcher(Map<String, String> map, float f12, SharedPreferences.Editor editor, String str, boolean z12) {
        boolean z13 = f12 < ParseUtil.parseFloat(map.get(str), parseBool2Float(z12));
        editor.putBoolean(str, z13);
        return z13;
    }

    private static boolean getOrangeSampleWithPkgTag(Map<String, String> map, float f12, SharedPreferences.Editor editor, String str, boolean z12) {
        boolean z13 = true;
        if (!map.containsKey(str)) {
            if (!Global.instance().isDebug() && !Global.instance().isGreyPackage()) {
                z13 = false;
            }
            editor.putBoolean(str, z13);
            return z13;
        }
        String str2 = map.get(str);
        if ("0".equals(str2)) {
            editor.putBoolean(str, false);
            DataLoggerUtils.log(TAG, "Config shut down immediately", str, Boolean.FALSE);
            return false;
        }
        boolean z14 = f12 < ParseUtil.parseFloat(str2, parseBool2Float(false));
        editor.putBoolean(str, z14);
        DataLoggerUtils.log(TAG, "save config and next launch work", str, Boolean.valueOf(z14));
        return z12;
    }

    private static boolean getOrangeSwitcher(Map<String, String> map, SharedPreferences.Editor editor, String str, boolean z12) {
        if (map.containsKey(str)) {
            String str2 = map.get(str);
            if (!TextUtils.isEmpty(str2)) {
                boolean zEquals = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(str2);
                editor.putBoolean(str, zEquals);
                return zEquals;
            }
        }
        return z12;
    }

    @Deprecated
    private static void initActivityPageSwitch(Map<String, String> map, boolean z12, SharedPreferences.Editor editor) {
        if (map.containsKey(NEED_ACTIVITY_PAGE)) {
            boolean z13 = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(map.get(NEED_ACTIVITY_PAGE)) && z12;
            DynamicConstants.needActivityPage = z13;
            editor.putBoolean(NEED_ACTIVITY_PAGE, z13);
        }
        DataLoggerUtils.log(TAG, NEED_ACTIVITY_PAGE, Boolean.valueOf(DynamicConstants.needActivityPage));
    }

    @Deprecated
    private static void initApmAb(Map<String, String> map, boolean z12, SharedPreferences sharedPreferences, SharedPreferences.Editor editor) {
        String str = map.get(IS_APM);
        boolean z13 = TextUtils.isEmpty(str) || !str.equalsIgnoreCase(DataflowMonitorModel.METHOD_NAME_CLOSE);
        boolean z14 = sharedPreferences.getBoolean(IS_APM, true);
        if (z13 != z14) {
            editor.putBoolean(IS_APM, z13);
        }
        DataLoggerUtils.log(TAG, IS_APM, Boolean.valueOf(z14));
    }

    @Deprecated
    private static void initBadTokenSwitch(Map<String, String> map, boolean z12, SharedPreferences.Editor editor) {
        if (!z12) {
            DynamicConstants.openBadTokenHook = false;
            editor.putBoolean(OPEN_BAD_TOKEN_HOOK, false);
            return;
        }
        if (map.containsKey(OPEN_BAD_TOKEN_HOOK)) {
            String str = map.get(OPEN_BAD_TOKEN_HOOK);
            if (!TextUtils.isEmpty(str)) {
                boolean zEquals = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(str);
                DynamicConstants.openBadTokenHook = zEquals;
                editor.putBoolean(OPEN_BAD_TOKEN_HOOK, zEquals);
            }
        }
        DataLoggerUtils.log(TAG, OPEN_BAD_TOKEN_HOOK, Boolean.valueOf(DynamicConstants.openBadTokenHook));
    }

    @Deprecated
    private static void initCanvasAlgorithm(Map<String, String> map, boolean z12, SharedPreferences.Editor editor) {
        if (!z12) {
            DynamicConstants.needCanvasAlgorithm = false;
            editor.putBoolean(NEED_CANVAS_ALGORITHM, false);
        } else {
            if (map.containsKey(NEED_CANVAS_ALGORITHM)) {
                DynamicConstants.needSpecificViewAreaAlgorithm = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(map.get(NEED_CANVAS_ALGORITHM));
                editor.putBoolean(NEED_CANVAS_ALGORITHM, DynamicConstants.needCanvasAlgorithm);
            }
            DataLoggerUtils.log(TAG, NEED_CANVAS_ALGORITHM, Boolean.valueOf(DynamicConstants.needCanvasAlgorithm));
        }
    }

    @Deprecated
    private static void initCustomPageSample(Map<String, String> map, float f12, boolean z12, SharedPreferences.Editor editor) {
        boolean z13 = f12 < ParseUtil.parseFloat(map.get(CUSTOM_PAGE_SAMPLE), 1.0f) && z12;
        DynamicConstants.needCustomPage = z13;
        editor.putBoolean(CUSTOM_PAGE_SAMPLE, z13);
        DataLoggerUtils.log(TAG, CUSTOM_PAGE_SAMPLE, Boolean.valueOf(DynamicConstants.needCustomPage));
    }

    @Deprecated
    private static void initDefaultPageAlgorithm(Map<String, String> map, SharedPreferences.Editor editor) {
        if (map.containsKey(DEFAULT_ALGORITHM)) {
            PageVisibleAlgorithm pageVisibleAlgorithmValueOf = PageVisibleAlgorithm.valueOf(ParseUtil.parseInt(map.get(DEFAULT_ALGORITHM), DynamicConstants.defaultAlgorithm.getValue()));
            DynamicConstants.defaultAlgorithm = pageVisibleAlgorithmValueOf;
            editor.putInt(DEFAULT_ALGORITHM, pageVisibleAlgorithmValueOf.getValue());
        }
        DataLoggerUtils.log(TAG, DEFAULT_ALGORITHM, DynamicConstants.defaultAlgorithm);
    }

    @Deprecated
    private static void initFragmentSample(Map<String, String> map, float f12, boolean z12, SharedPreferences.Editor editor) {
        boolean z13 = f12 < ParseUtil.parseFloat(map.get(FRAGMENT_PAGE_LOAD_SAMPLE), 1.0f) && z12;
        DynamicConstants.needFragment = z13;
        editor.putBoolean(FRAGMENT_PAGE_LOAD_SAMPLE, z13);
        DataLoggerUtils.log(TAG, FRAGMENT_PAGE_LOAD_SAMPLE, Boolean.valueOf(DynamicConstants.needFragment));
    }

    private static void initHotLaunchSample(Map<String, String> map, float f12, boolean z12, SharedPreferences.Editor editor) {
        boolean z13 = f12 < ParseUtil.parseFloat(map.get(HOT_LAUNCH_SAMPLE), 1.0f) && z12;
        DynamicConstants.needUpdateHotLaunchData = z13;
        editor.putBoolean(HOT_LAUNCH_SAMPLE, z13);
        DataLoggerUtils.log(TAG, HOT_LAUNCH_SAMPLE, Boolean.valueOf(DynamicConstants.needUpdateHotLaunchData));
    }

    @Deprecated
    private static void initImageSample(Map<String, String> map, float f12, boolean z12) {
        boolean z13 = f12 < ParseUtil.parseFloat(map.get(IMAGE_PROCESSOR_SAMPLE), 1.0f) && z12;
        DynamicConstants.needImage = z13;
        DataLoggerUtils.log(TAG, IMAGE_PROCESSOR_SAMPLE, Boolean.valueOf(z13));
    }

    @Deprecated
    private static void initLaunchSample(Map<String, String> map, float f12, boolean z12, SharedPreferences.Editor editor) {
        boolean z13 = f12 < ParseUtil.parseFloat(map.get(LAUNCHER_PROCESSOR_SAMPLE), 1.0f) && z12;
        DynamicConstants.needLauncher = z13;
        editor.putBoolean(LAUNCHER_PROCESSOR_SAMPLE, z13);
        DataLoggerUtils.log(TAG, LAUNCHER_PROCESSOR_SAMPLE, Boolean.valueOf(DynamicConstants.needLauncher));
    }

    @Deprecated
    private static void initMapCopySwitch(Map<String, String> map, SharedPreferences.Editor editor) {
        if (map.containsKey(NEED_PROCEDURE_PARAM_MAP_COPY)) {
            ProcedureConstants.needCopyParamMap = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(map.get(NEED_PROCEDURE_PARAM_MAP_COPY));
            if (TBAPMConstants.needDatahub) {
                boolean zEquals = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(map.get(NEED_PROCEDURE_PARAM_MAP_COPY));
                c.f61715a = zEquals;
                editor.putBoolean(NEED_PROCEDURE_PARAM_MAP_COPY, zEquals);
            }
        }
        DataLoggerUtils.log(TAG, NEED_PROCEDURE_PARAM_MAP_COPY, Boolean.valueOf(ProcedureConstants.needCopyParamMap));
    }

    @Deprecated
    private static void initNetSample(Map<String, String> map, float f12, boolean z12) {
        boolean z13 = f12 < ParseUtil.parseFloat(map.get(NETWORK_PROCESSOR_SAMPLE), 1.0f) && z12;
        DynamicConstants.needNetwork = z13;
        DataLoggerUtils.log(TAG, NETWORK_PROCESSOR_SAMPLE, Boolean.valueOf(z13));
    }

    @Deprecated
    private static void initNewApmSwitch(Map<String, String> map, float f12, boolean z12) {
        boolean z13 = f12 < ParseUtil.parseFloat(map.get(USE_NEW_APM_SAMPLE), 1.0f) && z12;
        DynamicConstants.needNewApm = z13;
        DataLoggerUtils.log(TAG, USE_NEW_APM_SAMPLE, Boolean.valueOf(z13));
    }

    @Deprecated
    private static void initPageSample(Map<String, String> map, float f12, boolean z12, SharedPreferences.Editor editor) {
        boolean z13 = f12 < ParseUtil.parseFloat(map.get(PAGE_LOAD_SAMPLE), 1.0f) && z12;
        DynamicConstants.needPageLoad = z13;
        editor.putBoolean(PAGE_LOAD_SAMPLE, z13);
        DataLoggerUtils.log(TAG, PAGE_LOAD_SAMPLE, Boolean.valueOf(DynamicConstants.needPageLoad));
    }

    private static void initPagesSampleWhenOpen(Map<String, String> map, boolean z12, float f12, SharedPreferences sharedPreferences, SharedPreferences.Editor editor) {
        if (!z12) {
            SamplingConfig.clearSamplingWhenOpen();
            editor.putString(PAGES_SAMPLE_WHEN_OPEN, "");
            return;
        }
        String str = map.get(PAGES_SAMPLE_WHEN_OPEN);
        try {
            SamplingConfig.clearSamplingWhenOpen();
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = str.split(",");
                if (strArrSplit.length > 0) {
                    for (String str2 : strArrSplit) {
                        String[] strArrSplit2 = str2.split(Constants.Symbol.COLON);
                        if (strArrSplit2.length == 2) {
                            float f13 = Float.parseFloat(strArrSplit2[1]);
                            SamplingConfig.putSamplingWhenOpen(strArrSplit2[0], f13);
                            DataLoggerUtils.log(TAG, PAGES_SAMPLE_WHEN_OPEN, strArrSplit2[0], Float.valueOf(f13));
                        }
                    }
                }
            }
            if (str.equals(sharedPreferences.getString(PAGES_SAMPLE_WHEN_OPEN, ""))) {
                return;
            }
            editor.putString(PAGES_SAMPLE_WHEN_OPEN, str);
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    @Deprecated
    private static void initPtraceSwitch(Map<String, String> map) {
        if (MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(map.get(NEED_START_ACTIVITY_TRACE_SWITCH))) {
            DynamicConstants.needStartActivityTrace = true;
        } else {
            DynamicConstants.needStartActivityTrace = false;
        }
        DataLoggerUtils.log(TAG, NEED_START_ACTIVITY_TRACE_SWITCH, Boolean.valueOf(DynamicConstants.needStartActivityTrace));
    }

    @Deprecated
    private static void initRuntimeInfo(Map<String, String> map, boolean z12, SharedPreferences.Editor editor) {
        if (!z12) {
            DynamicConstants.runtimeFlag = false;
            editor.putBoolean(NEED_RUNTIME_INFO, false);
            return;
        }
        if (map.containsKey(NEED_RUNTIME_INFO)) {
            boolean zEquals = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(map.get(NEED_RUNTIME_INFO));
            DynamicConstants.runtimeFlag = zEquals;
            editor.putBoolean(NEED_RUNTIME_INFO, zEquals);
        }
        DataLoggerUtils.log(TAG, NEED_RUNTIME_INFO, Boolean.valueOf(DynamicConstants.runtimeFlag));
    }

    @Deprecated
    private static void initShadowAlgorithm(Map<String, String> map, boolean z12, SharedPreferences.Editor editor) {
        if (!z12) {
            DynamicConstants.needShadowAlgorithm = false;
            editor.putBoolean(NEED_SHADOW_ALGORITHM, false);
            return;
        }
        if (map.containsKey(NEED_SHADOW_ALGORITHM)) {
            boolean zEquals = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(map.get(NEED_SHADOW_ALGORITHM));
            DynamicConstants.needShadowAlgorithm = zEquals;
            editor.putBoolean(NEED_SHADOW_ALGORITHM, zEquals);
        }
        DataLoggerUtils.log(TAG, NEED_SHADOW_ALGORITHM, Boolean.valueOf(DynamicConstants.needShadowAlgorithm));
    }

    @Deprecated
    private static void initSpecialPageSample(Map<String, String> map, boolean z12, float f12, SharedPreferences sharedPreferences, SharedPreferences.Editor editor) {
        if (!z12) {
            SamplingConfig.clearSamplingWhenLaunch();
            editor.putString(SPECIAL_PAGE_SAMPLE, "");
            return;
        }
        String str = map.get(SPECIAL_PAGE_SAMPLE);
        try {
            SamplingConfig.clearSamplingWhenLaunch();
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = str.split(",");
                if (strArrSplit.length > 0) {
                    for (String str2 : strArrSplit) {
                        String[] strArrSplit2 = str2.split(Constants.Symbol.COLON);
                        if (strArrSplit2.length == 2 && f12 < ParseUtil.parseFloat(strArrSplit2[1], 0.0f)) {
                            SamplingConfig.setSamplingWhenLaunch(strArrSplit2[0]);
                            DataLoggerUtils.log(TAG, SPECIAL_PAGE_SAMPLE, strArrSplit2[0]);
                        }
                    }
                }
            }
            if (str.equals(sharedPreferences.getString(SPECIAL_PAGE_SAMPLE, ""))) {
                return;
            }
            editor.putString(SPECIAL_PAGE_SAMPLE, str);
        } catch (Exception e12) {
            DataLoggerUtils.log(TAG, "special_page_sample add error", e12.getMessage());
        }
    }

    @Deprecated
    private static void initSpecialViewAreaAlgorithm(Map<String, String> map, boolean z12, SharedPreferences.Editor editor) {
        if (!z12) {
            DynamicConstants.needSpecificViewAreaAlgorithm = false;
            editor.putBoolean(NEED_SPECIFIC_VIEW_AREA_ALGORITHM, false);
            return;
        }
        if (map.containsKey(NEED_SPECIFIC_VIEW_AREA_ALGORITHM)) {
            boolean zEquals = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(map.get(NEED_SPECIFIC_VIEW_AREA_ALGORITHM));
            DynamicConstants.needSpecificViewAreaAlgorithm = zEquals;
            editor.putBoolean(NEED_SPECIFIC_VIEW_AREA_ALGORITHM, zEquals);
        }
        DataLoggerUtils.log(TAG, NEED_SPECIFIC_VIEW_AREA_ALGORITHM, Boolean.valueOf(DynamicConstants.needSpecificViewAreaAlgorithm));
    }

    @Deprecated
    private static void initUploadSample(Map<String, String> map, float f12, boolean z12, SharedPreferences.Editor editor) {
        boolean z13 = f12 < ParseUtil.parseFloat(map.get(NETWORK_SAMPLE), 1.0f) && z12;
        TBAPMConstants.needUpdateData = z13;
        editor.putBoolean(NETWORK_SAMPLE, z13);
        DataLoggerUtils.log(TAG, NETWORK_SAMPLE, Boolean.valueOf(TBAPMConstants.needUpdateData));
    }

    @Deprecated
    private static void initUploadSampleByUT(Map<String, String> map, float f12, boolean z12, SharedPreferences.Editor editor) {
        boolean z13 = f12 < ParseUtil.parseFloat(map.get(UT_NETWORK_SAMPLE), 1.0f) && z12;
        TBAPMConstants.needUpdateDataByUT = z13;
        editor.putBoolean(UT_NETWORK_SAMPLE, z13);
        DataLoggerUtils.log(TAG, UT_NETWORK_SAMPLE, Boolean.valueOf(TBAPMConstants.needUpdateDataByUT));
    }

    @Deprecated
    private static void initWeexProcedureParentSwitch(Map<String, String> map, boolean z12, SharedPreferences.Editor editor) {
        if (!z12) {
            DynamicConstants.needWeexProcedureParent = true;
            return;
        }
        if (map.containsKey(NEED_WEEX_PROCEDURE_PARENT)) {
            String str = map.get(NEED_WEEX_PROCEDURE_PARENT);
            if (!TextUtils.isEmpty(str)) {
                boolean zEquals = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(str);
                DynamicConstants.needWeexProcedureParent = zEquals;
                editor.putBoolean(NEED_WEEX_PROCEDURE_PARENT, zEquals);
            }
        }
        DataLoggerUtils.log(TAG, NEED_WEEX_PROCEDURE_PARENT, Boolean.valueOf(DynamicConstants.needWeexProcedureParent));
    }

    @Deprecated
    private static void initWeexSample(Map<String, String> map, float f12, boolean z12) {
        boolean z13 = f12 < ParseUtil.parseFloat(map.get(WEEX_PROCESSOR_SAMPLE), 1.0f) && z12;
        DynamicConstants.needWeex = z13;
        DataLoggerUtils.log(TAG, WEEX_PROCESSOR_SAMPLE, Boolean.valueOf(z13));
    }

    private static void logOrangeInfo(float f12, Map<String, String> map) {
        String string;
        try {
            string = new JSONObject(map).toString();
        } catch (Exception unused) {
            string = "";
        }
        DataLoggerUtils.log(TAG, "orangeConfig", string);
    }

    @Deprecated
    private static void needDispatchRenderStandardSwitch(Map<String, String> map, boolean z12, SharedPreferences.Editor editor) {
        if (!z12) {
            DynamicConstants.needDispatchStandard = true;
            return;
        }
        if (map.containsKey(NEED_DISPATCH_RENDER_STANDARD)) {
            String str = map.get(NEED_DISPATCH_RENDER_STANDARD);
            if (!TextUtils.isEmpty(str)) {
                boolean zEquals = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(str);
                DynamicConstants.needDispatchStandard = zEquals;
                editor.putBoolean(NEED_DISPATCH_RENDER_STANDARD, zEquals);
            }
        }
        DataLoggerUtils.log(TAG, NEED_DISPATCH_RENDER_STANDARD, Boolean.valueOf(DynamicConstants.needDispatchStandard));
    }

    private static float parseBool2Float(boolean z12) {
        return z12 ? 1.0f : 0.0f;
    }

    private static boolean readGlobalSwitcher(Map<String, String> map, float f12, SharedPreferences sharedPreferences, SharedPreferences.Editor editor) {
        boolean z12 = sharedPreferences.getBoolean(GLOBAL_SAMPLE, true);
        boolean z13 = f12 < ParseUtil.parseFloat(map.get(GLOBAL_SAMPLE), 1.0f);
        if (z13 != z12) {
            editor.putBoolean(GLOBAL_SAMPLE, z13);
        }
        DataLoggerUtils.log(TAG, GLOBAL_SAMPLE, Boolean.valueOf(z13));
        return z13;
    }

    @Deprecated
    private static void supportMasterViewSwitch(Map<String, String> map, boolean z12, SharedPreferences.Editor editor) {
        if (!z12) {
            DynamicConstants.supportMasterView = true;
            return;
        }
        if (map.containsKey(SUPPORT_MASTER_VIEW)) {
            String str = map.get(SUPPORT_MASTER_VIEW);
            if (!TextUtils.isEmpty(str)) {
                boolean zEquals = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(str);
                DynamicConstants.supportMasterView = zEquals;
                editor.putBoolean(SUPPORT_MASTER_VIEW, zEquals);
            }
        }
        DataLoggerUtils.log(TAG, SUPPORT_MASTER_VIEW, Boolean.valueOf(DynamicConstants.supportMasterView));
    }

    public static void updateConfig(Map<String, String> map, boolean z12) {
        char c12;
        if (sIsHighPriority && !z12) {
            return;
        }
        sIsHighPriority = z12;
        if (map == null || map.size() <= 0) {
            return;
        }
        try {
            float fGenRandNumber = TBAPMConstants.needAllData ? 0.0f : genRandNumber();
            try {
                SharedPreferences sharedPreferences = Global.instance().context().getSharedPreferences(ProcedureStorage.DEFAULT_SAVE_DIR, 0);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                logOrangeInfo(fGenRandNumber, map);
                c12 = 0;
                try {
                    boolean globalSwitcher = readGlobalSwitcher(map, fGenRandNumber, sharedPreferences, editorEdit);
                    initUploadSample(map, fGenRandNumber, globalSwitcher, editorEdit);
                    initUploadSampleByUT(map, fGenRandNumber, globalSwitcher, editorEdit);
                    initLaunchSample(map, fGenRandNumber, globalSwitcher, editorEdit);
                    initHotLaunchSample(map, fGenRandNumber, globalSwitcher, editorEdit);
                    initActivityPageSwitch(map, globalSwitcher, editorEdit);
                    initPageSample(map, fGenRandNumber, globalSwitcher, editorEdit);
                    initFragmentSample(map, fGenRandNumber, globalSwitcher, editorEdit);
                    initCustomPageSample(map, fGenRandNumber, globalSwitcher, editorEdit);
                    initNetSample(map, fGenRandNumber, globalSwitcher);
                    initImageSample(map, fGenRandNumber, globalSwitcher);
                    initWeexSample(map, fGenRandNumber, globalSwitcher);
                    initPtraceSwitch(map);
                    initNewApmSwitch(map, fGenRandNumber, globalSwitcher);
                    initMapCopySwitch(map, editorEdit);
                    initDefaultPageAlgorithm(map, editorEdit);
                    initCanvasAlgorithm(map, globalSwitcher, editorEdit);
                    initSpecialViewAreaAlgorithm(map, globalSwitcher, editorEdit);
                    initShadowAlgorithm(map, globalSwitcher, editorEdit);
                    initRuntimeInfo(map, globalSwitcher, editorEdit);
                    initSpecialPageSample(map, globalSwitcher, fGenRandNumber, sharedPreferences, editorEdit);
                    initPagesSampleWhenOpen(map, globalSwitcher, fGenRandNumber, sharedPreferences, editorEdit);
                    initApmAb(map, globalSwitcher, sharedPreferences, editorEdit);
                    initBadTokenSwitch(map, globalSwitcher, editorEdit);
                    initWeexProcedureParentSwitch(map, globalSwitcher, editorEdit);
                    endWeexProcedureInf2bSwitch(map, globalSwitcher, editorEdit);
                    supportMasterViewSwitch(map, globalSwitcher, editorEdit);
                    needDispatchRenderStandardSwitch(map, globalSwitcher, editorEdit);
                    boolean z13 = globalSwitcher && getOrangeSampleSwitcher(map, fGenRandNumber, editorEdit, FRAME_DATA_SAMPLE);
                    DynamicConstants.needFrameData = z13;
                    DataLoggerUtils.log(TAG, FRAME_DATA_SAMPLE, Boolean.valueOf(z13));
                    boolean z14 = globalSwitcher && getOrangeSampleSwitcher(map, fGenRandNumber, editorEdit, FRAGMENT_LIFECYCLE_SAMPLE);
                    DynamicConstants.needFragmentLifecycle = z14;
                    DataLoggerUtils.log(TAG, FRAGMENT_LIFECYCLE_SAMPLE, Boolean.valueOf(z14));
                    boolean z15 = globalSwitcher && getOrangeSwitcher(map, editorEdit, NEED_FRAME_METRICS, DynamicConstants.needFrameMetrics);
                    DynamicConstants.needFrameMetrics = z15;
                    DataLoggerUtils.log(TAG, NEED_FRAME_METRICS, Boolean.valueOf(z15));
                    boolean z16 = globalSwitcher && getOrangeSwitcher(map, editorEdit, NEED_LAUNCH_VISIBLE_CALCULATE_CHANGE, TBAPMConstants.needLaunchVisibleCalculateChange);
                    TBAPMConstants.needLaunchVisibleCalculateChange = z16;
                    DataLoggerUtils.log(TAG, NEED_LAUNCH_VISIBLE_CALCULATE_CHANGE, Boolean.valueOf(z16));
                    boolean z17 = globalSwitcher && getOrangeSwitcher(map, editorEdit, NEED_FIRST_FRAME, DynamicConstants.needFirstFrame);
                    DynamicConstants.needFirstFrame = z17;
                    DataLoggerUtils.log(TAG, NEED_FIRST_FRAME, Boolean.valueOf(z17));
                    boolean z18 = globalSwitcher && getOrangeSampleSwitcher(map, fGenRandNumber, editorEdit, NEXT_LAUNCH_UPLOAD_SAMPLE);
                    DynamicConstants.needNextLaunchUpload = z18;
                    DataLoggerUtils.log(TAG, NEXT_LAUNCH_UPLOAD_SAMPLE, Boolean.valueOf(z18));
                    boolean z19 = !globalSwitcher || getOrangeSwitcher(map, editorEdit, NEED_WX_END_RUNTIME_INFO, DynamicConstants.needWxEndRuntimeInfo);
                    DynamicConstants.needWxEndRuntimeInfo = z19;
                    DataLoggerUtils.log(TAG, NEED_WX_END_RUNTIME_INFO, Boolean.valueOf(z19));
                    boolean z22 = globalSwitcher && getOrangeSwitcher(map, editorEdit, NEED_FIX_PAGE_CAST_ERROR, DynamicConstants.needFixPageCastError);
                    DynamicConstants.needFixPageCastError = z22;
                    DataLoggerUtils.log(TAG, NEED_FIX_PAGE_CAST_ERROR, Boolean.valueOf(z22));
                    boolean z23 = !globalSwitcher || getOrangeSwitcher(map, editorEdit, NEED_DOWNGRADE_HOOK_AM_TO_28, DynamicConstants.needDowngradeHookAMTo28);
                    DynamicConstants.needDowngradeHookAMTo28 = z23;
                    DataLoggerUtils.log(TAG, NEED_DOWNGRADE_HOOK_AM_TO_28, Boolean.valueOf(z23));
                    boolean z24 = globalSwitcher && getOrangeSampleSwitcher(map, fGenRandNumber, editorEdit, MAIN_THREAD_MONITOR_SAMPLE);
                    DynamicConstants.needMainThreadMonitor = z24;
                    DataLoggerUtils.log(TAG, MAIN_THREAD_MONITOR_SAMPLE, Boolean.valueOf(z24));
                    boolean z25 = globalSwitcher && getOrangeSwitcher(map, editorEdit, NEED_LIFECYCLE_POINT_IN_MAIN, DynamicConstants.needLifecyclePointInMain);
                    DynamicConstants.needLifecyclePointInMain = z25;
                    DataLoggerUtils.log(TAG, NEED_LIFECYCLE_POINT_IN_MAIN, Boolean.valueOf(z25));
                    boolean z26 = globalSwitcher && getOrangeSwitcher(map, editorEdit, NEED_ASYNC_TO_SYNC_TIME, DynamicConstants.needAsync2SyncTime);
                    DynamicConstants.needAsync2SyncTime = z26;
                    DataLoggerUtils.log(TAG, NEED_ASYNC_TO_SYNC_TIME, Boolean.valueOf(z26));
                    boolean z27 = globalSwitcher && getOrangeSwitcher(map, editorEdit, NEED_FINGER_SCROLL_FPS, DynamicConstants.needFingerScrollFPS);
                    DynamicConstants.needFingerScrollFPS = z27;
                    DataLoggerUtils.log(TAG, NEED_FINGER_SCROLL_FPS, Boolean.valueOf(z27));
                    boolean z28 = globalSwitcher && getOrangeSwitcher(map, editorEdit, NEED_SCROLL_HITCH_RATE, DynamicConstants.needScrollHitchRate);
                    DynamicConstants.needScrollHitchRate = z28;
                    DataLoggerUtils.log(TAG, NEED_SCROLL_HITCH_RATE, Boolean.valueOf(z28));
                    boolean z29 = globalSwitcher && getOrangeSwitcher(map, editorEdit, NEED_WINDOW_PROXY, DynamicConstants.needWindowProxy);
                    DynamicConstants.needWindowProxy = z29;
                    DataLoggerUtils.log(TAG, NEED_WINDOW_PROXY, Boolean.valueOf(z29));
                    boolean z31 = globalSwitcher && getOrangeSampleSwitcher(map, fGenRandNumber, editorEdit, BATTERY_CANARY_SAMPLE);
                    DynamicConstants.needBatteryCanary = z31;
                    DataLoggerUtils.log(TAG, BATTERY_CANARY_SAMPLE, Boolean.valueOf(z31));
                    boolean z32 = globalSwitcher && getOrangeSampleSwitcher(map, fGenRandNumber, editorEdit, GLOBAL_PAGE_SAMPLE);
                    DynamicConstants.needGlobalPage = z32;
                    DataLoggerUtils.log(TAG, GLOBAL_PAGE_SAMPLE, Boolean.valueOf(z32));
                    boolean orangeSwitcher = getOrangeSwitcher(map, editorEdit, NEED_SENSOR_PROXY, DynamicConstants.needSensorProxy);
                    DynamicConstants.needSensorProxy = orangeSwitcher;
                    DataLoggerUtils.log(TAG, NEED_SENSOR_PROXY, Boolean.valueOf(orangeSwitcher));
                    boolean orangeSampleWithPkgTag = getOrangeSampleWithPkgTag(map, fGenRandNumber, editorEdit, BLOCK_STACK_SAMPLE, DynamicConstants.needBlockStack);
                    DynamicConstants.needBlockStack = orangeSampleWithPkgTag;
                    DataLoggerUtils.log(TAG, BLOCK_STACK_SAMPLE, Boolean.valueOf(orangeSampleWithPkgTag));
                    boolean orangeSwitcher2 = getOrangeSwitcher(map, editorEdit, NEED_FRAME_METRICS_QUEUE, DynamicConstants.needFrameMetricsBlockQueue);
                    DynamicConstants.needFrameMetricsBlockQueue = orangeSwitcher2;
                    DataLoggerUtils.log(TAG, NEED_FRAME_METRICS_QUEUE, Boolean.valueOf(orangeSwitcher2));
                    boolean z33 = globalSwitcher && getOrangeSampleSwitcher(map, fGenRandNumber, editorEdit, UPDATE_PAGE_DATA_SAMPLE);
                    TBAPMConstants.needUpdatePageData = z33;
                    DataLoggerUtils.log(TAG, UPDATE_PAGE_DATA_SAMPLE, Boolean.valueOf(z33));
                    boolean orangeSampleSwitcher = getOrangeSampleSwitcher(map, fGenRandNumber, editorEdit, FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
                    DynamicConstants.needFilteredPageTag = orangeSampleSwitcher;
                    DataLoggerUtils.log(TAG, FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(orangeSampleSwitcher));
                    boolean z34 = globalSwitcher && getOrangeSampleSwitcher(map, fGenRandNumber, editorEdit, WINDVANE_H5_SAMPLE, DynamicConstants.needWindVaneH5);
                    DynamicConstants.needWindVaneH5 = z34;
                    DataLoggerUtils.log(TAG, WINDVANE_H5_SAMPLE, Boolean.valueOf(z34));
                    boolean z35 = globalSwitcher && getOrangeSampleSwitcher(map, fGenRandNumber, editorEdit, WINDVANE_UC_T2_SAMPLE, DynamicConstants.needWindVaneUCT2);
                    DynamicConstants.needWindVaneUCT2 = z35;
                    DataLoggerUtils.log(TAG, WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z35));
                    boolean z36 = globalSwitcher && getOrangeSampleSwitcher(map, fGenRandNumber, editorEdit, LOOPER_OBSERVER_SAMPLE, DynamicConstants.needLooperObserver);
                    DynamicConstants.needLooperObserver = z36;
                    DataLoggerUtils.log(TAG, LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z36));
                    boolean z37 = globalSwitcher && getOrangeSwitcher(map, editorEdit, NEED_BG_2_FG_FILL_IN_PROCEDURE, DynamicConstants.needBg2FgFillInProcedure);
                    DynamicConstants.needBg2FgFillInProcedure = z37;
                    DataLoggerUtils.log(TAG, NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z37));
                    boolean z38 = globalSwitcher && getOrangeSwitcher(map, editorEdit, NEED_PAGE_PSS, DynamicConstants.needPagePss);
                    DynamicConstants.needPagePss = z38;
                    DataLoggerUtils.log(TAG, NEED_PAGE_PSS, Boolean.valueOf(z38));
                    ProcedureGlobal.instance().setSubTaskSample(map.get(SUBTASK_SAMPLE));
                    editorEdit.apply();
                } catch (Throwable th2) {
                    th = th2;
                    Object[] objArr = new Object[1];
                    objArr[c12] = th;
                    DataLoggerUtils.log(TAG, objArr);
                }
            } catch (Throwable th3) {
                th = th3;
                c12 = 0;
                Object[] objArr2 = new Object[1];
                objArr2[c12] = th;
                DataLoggerUtils.log(TAG, objArr2);
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    private static boolean getOrangeSampleSwitcher(Map<String, String> map, float f12, SharedPreferences.Editor editor, String str) {
        boolean z12 = f12 < ParseUtil.parseFloat(map.get(str), 1.0f);
        editor.putBoolean(str, z12);
        return z12;
    }
}
