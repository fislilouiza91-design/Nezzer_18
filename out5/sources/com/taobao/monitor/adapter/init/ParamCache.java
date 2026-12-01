package com.taobao.monitor.adapter.init;

import android.app.Application;
import android.content.SharedPreferences;
import android.taobao.windvane.extra.uc.u;
import android.text.TextUtils;
import com.taobao.android.speed.TBSpeed;
import com.taobao.application.common.impl.AppPreferencesImpl;
import com.taobao.monitor.adapter.common.TBAPMConstants;
import com.taobao.monitor.adapter.test.H5ProcedureGetterBridge;
import com.taobao.monitor.common.ProcedureConstants;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.PageVisibleAlgorithm;
import com.taobao.monitor.impl.common.config.SamplingConfig;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.performance.common.ParseUtil;
import com.taobao.monitor.storage.ProcedureStorage;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.HashMap;
import java.util.Random;
import m7.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ParamCache {
    private static final String TAG = "ParamCache";

    /* JADX WARN: Code duplicated, block: B:38:0x0034 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean] */
    public static String getStrFromFile(String str) throws Throwable {
        RandomAccessFile randomAccessFile;
        File file = new File(str);
        ?? Exists = file.exists();
        RandomAccessFile randomAccessFile2 = 0;
        try {
            if (Exists == 0) {
                return null;
            }
            try {
                randomAccessFile = new RandomAccessFile(file, "r");
                try {
                    String line = randomAccessFile.readLine();
                    try {
                        randomAccessFile.close();
                        return line;
                    } catch (IOException e) {
                        e.printStackTrace();
                        return line;
                    }
                } catch (IOException e2) {
                    e = e2;
                    e.printStackTrace();
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    return null;
                } catch (NumberFormatException e4) {
                    e = e4;
                    e.printStackTrace();
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                    return null;
                }
            } catch (IOException e5) {
                e = e5;
                randomAccessFile = null;
                e.printStackTrace();
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                return null;
            } catch (NumberFormatException e6) {
                e = e6;
                randomAccessFile = null;
                e.printStackTrace();
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                return null;
            } catch (Throwable th) {
                th = th;
                if (randomAccessFile2 != 0) {
                    try {
                        randomAccessFile2.close();
                    } catch (IOException e7) {
                        e7.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile2 = Exists;
        }
    }

    private static void initApmAb(Application application, SharedPreferences sharedPreferences, HashMap<String, Object> map) {
        if (ParseUtil.parseBoolean(map.get(TBAPMConstants.KEY_NEED_TBSPEED), true)) {
            boolean z = sharedPreferences.getBoolean("isApm", true);
            AppPreferencesImpl.instance().putBoolean("isApm", z);
            AppPreferencesImpl.instance().putBoolean("isApmSpeed", TBSpeed.isSpeedEdition(application, ProcedureStorage.DEFAULT_SAVE_DIR) & z);
        }
    }

    private static void initPagesSampleWhenOpen(SharedPreferences sharedPreferences) {
        String string = sharedPreferences.getString(ApmConfigChangeHelper.PAGES_SAMPLE_WHEN_OPEN, "");
        try {
            if (TextUtils.isEmpty(string)) {
                return;
            }
            String[] strArrSplit = string.split(",");
            if (strArrSplit.length > 0) {
                for (String str : strArrSplit) {
                    String[] strArrSplit2 = str.split(":");
                    if (strArrSplit2.length == 2) {
                        float f = Float.parseFloat(strArrSplit2[1]);
                        SamplingConfig.putSamplingWhenOpen(strArrSplit2[0], f);
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.PAGES_SAMPLE_WHEN_OPEN, strArrSplit2[0], Float.valueOf(f));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void initRealtimeTraceId(SharedPreferences sharedPreferences) {
        TBAPMConstants.sRealtimeTraceId = sharedPreferences.getString(H5ProcedureGetterBridge.SP_KEY_REALTIME_TRACE_ID, "");
        long j = sharedPreferences.getLong(H5ProcedureGetterBridge.SP_KEY_REALTIME_TRACE_VALID_TIME, -1L);
        TBAPMConstants.sRealtimeTraceIdSource = "scan";
        if (j > 0 && System.currentTimeMillis() >= j) {
            TBAPMConstants.sRealtimeTraceId = "";
            TBAPMConstants.sRealtimeTraceIdSource = "";
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.remove(H5ProcedureGetterBridge.SP_KEY_REALTIME_TRACE_ID);
            editorEdit.remove(H5ProcedureGetterBridge.SP_KEY_REALTIME_TRACE_VALID_TIME);
            editorEdit.apply();
        }
        if (TextUtils.isEmpty(TBAPMConstants.sRealtimeTraceId) && u.c("/data/local/tmp/.apm/.traceId")) {
            TBAPMConstants.sRealtimeTraceId = getStrFromFile("/data/local/tmp/.apm/.traceId");
            TBAPMConstants.sRealtimeTraceIdSource = "file";
        }
        if (TextUtils.isEmpty(TBAPMConstants.sRealtimeTraceId)) {
            return;
        }
        TBAPMConstants.needOrange = false;
    }

    private static void initSpecialSamplePage(SharedPreferences sharedPreferences) {
        String string = sharedPreferences.getString(ApmConfigChangeHelper.SPECIAL_PAGE_SAMPLE, "");
        try {
            if (TextUtils.isEmpty(string)) {
                return;
            }
            float fNextFloat = new Random(System.currentTimeMillis()).nextFloat();
            DataLoggerUtils.log(TAG, "computeRandomSample", Float.valueOf(fNextFloat));
            String[] strArrSplit = string.split(",");
            if (strArrSplit.length > 0) {
                for (String str : strArrSplit) {
                    String[] strArrSplit2 = str.split(":");
                    if (strArrSplit2.length == 2 && fNextFloat < Float.parseFloat(strArrSplit2[1])) {
                        SamplingConfig.setSamplingWhenLaunch(strArrSplit2[0]);
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.SPECIAL_PAGE_SAMPLE, strArrSplit2[0]);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:187:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:189:0x04be  */
    /* JADX WARN: Code duplicated, block: B:190:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:194:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:196:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:197:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:201:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:203:0x0508  */
    /* JADX WARN: Code duplicated, block: B:204:0x050a  */
    /* JADX WARN: Code duplicated, block: B:208:0x0523  */
    /* JADX WARN: Code duplicated, block: B:210:0x052d  */
    /* JADX WARN: Code duplicated, block: B:211:0x052f  */
    /* JADX WARN: Code duplicated, block: B:215:0x055f  */
    /* JADX WARN: Code duplicated, block: B:217:0x0569  */
    /* JADX WARN: Code duplicated, block: B:218:0x056b  */
    /* JADX WARN: Code duplicated, block: B:222:0x0584  */
    /* JADX WARN: Code duplicated, block: B:225:0x0590  */
    /* JADX WARN: Code duplicated, block: B:228:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:231:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:234:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:237:0x05da  */
    /* JADX WARN: Code duplicated, block: B:240:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:243:0x05ff  */
    private static void initSwitch(SharedPreferences sharedPreferences, HashMap<String, Object> map) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5 = sharedPreferences.getBoolean(ApmConfigChangeHelper.GLOBAL_SAMPLE, true);
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.GLOBAL_SAMPLE, Boolean.valueOf(z5));
        boolean z6 = sharedPreferences.getBoolean(ApmConfigChangeHelper.UT_NETWORK_SAMPLE, TBAPMConstants.needUpdateDataByUT);
        TBAPMConstants.needUpdateDataByUT = z6;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.UT_NETWORK_SAMPLE, Boolean.valueOf(z6));
        boolean z7 = sharedPreferences.getBoolean(ApmConfigChangeHelper.NEED_ACTIVITY_PAGE, true);
        DynamicConstants.needActivityPage = z7;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_ACTIVITY_PAGE, Boolean.valueOf(z7));
        boolean z8 = z5 && sharedPreferences.getBoolean(ApmConfigChangeHelper.PAGE_LOAD_SAMPLE, DynamicConstants.needPageLoad);
        DynamicConstants.needPageLoad = z8;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.PAGE_LOAD_SAMPLE, Boolean.valueOf(z8));
        boolean z9 = z5 && sharedPreferences.getBoolean(ApmConfigChangeHelper.FRAGMENT_LIFECYCLE_SAMPLE, DynamicConstants.needFragmentLifecycle);
        DynamicConstants.needFragmentLifecycle = z9;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FRAGMENT_LIFECYCLE_SAMPLE, Boolean.valueOf(z9));
        boolean z10 = z5 && sharedPreferences.getBoolean(ApmConfigChangeHelper.FRAGMENT_PAGE_LOAD_SAMPLE, DynamicConstants.needFragment);
        DynamicConstants.needFragment = z10;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FRAGMENT_PAGE_LOAD_SAMPLE, Boolean.valueOf(z10));
        boolean z11 = z5 && sharedPreferences.getBoolean(ApmConfigChangeHelper.CUSTOM_PAGE_SAMPLE, DynamicConstants.needCustomPage);
        DynamicConstants.needCustomPage = z11;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.CUSTOM_PAGE_SAMPLE, Boolean.valueOf(z11));
        ProcedureConstants.needCopyParamMap = z5 && sharedPreferences.getBoolean(ApmConfigChangeHelper.NEED_PROCEDURE_PARAM_MAP_COPY, false);
        if (TBAPMConstants.needDatahub) {
            c.a = ProcedureConstants.needCopyParamMap;
        }
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PROCEDURE_PARAM_MAP_COPY, Boolean.valueOf(ProcedureConstants.needCopyParamMap));
        PageVisibleAlgorithm pageVisibleAlgorithmValueOf = PageVisibleAlgorithm.valueOf(sharedPreferences.getInt(ApmConfigChangeHelper.DEFAULT_ALGORITHM, DynamicConstants.defaultAlgorithm.ordinal()));
        DynamicConstants.defaultAlgorithm = pageVisibleAlgorithmValueOf;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.DEFAULT_ALGORITHM, pageVisibleAlgorithmValueOf);
        DynamicConstants.openBadTokenHook = z5 && sharedPreferences.getBoolean(ApmConfigChangeHelper.OPEN_BAD_TOKEN_HOOK, true);
        boolean z12 = z5 && sharedPreferences.getBoolean(ApmConfigChangeHelper.NEED_CANVAS_ALGORITHM, DynamicConstants.needCanvasAlgorithm);
        DynamicConstants.needCanvasAlgorithm = z12;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_CANVAS_ALGORITHM, Boolean.valueOf(z12));
        boolean z13 = z5 && sharedPreferences.getBoolean(ApmConfigChangeHelper.NEED_SPECIFIC_VIEW_AREA_ALGORITHM, DynamicConstants.needSpecificViewAreaAlgorithm);
        DynamicConstants.needSpecificViewAreaAlgorithm = z13;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_SPECIFIC_VIEW_AREA_ALGORITHM, Boolean.valueOf(z13));
        boolean z14 = z5 && sharedPreferences.getBoolean(ApmConfigChangeHelper.NEED_SHADOW_ALGORITHM, DynamicConstants.needShadowAlgorithm);
        DynamicConstants.needShadowAlgorithm = z14;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_SHADOW_ALGORITHM, Boolean.valueOf(z14));
        boolean z15 = !z5 || sharedPreferences.getBoolean(ApmConfigChangeHelper.NEED_WEEX_PROCEDURE_PARENT, false);
        DynamicConstants.needWeexProcedureParent = z15;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_WEEX_PROCEDURE_PARENT, Boolean.valueOf(z15));
        boolean z16 = !z5 || sharedPreferences.getBoolean(ApmConfigChangeHelper.END_WEEX_PROCEDURE_F2B, false);
        DynamicConstants.endWeexProcedureInf2b = z16;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.END_WEEX_PROCEDURE_F2B, Boolean.valueOf(z16));
        boolean z17 = !z5 || sharedPreferences.getBoolean(ApmConfigChangeHelper.SUPPORT_MASTER_VIEW, false);
        DynamicConstants.supportMasterView = z17;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.SUPPORT_MASTER_VIEW, Boolean.valueOf(z17));
        boolean z18 = z5 && sharedPreferences.getBoolean(ApmConfigChangeHelper.NEED_DISPATCH_RENDER_STANDARD, true);
        DynamicConstants.needDispatchStandard = z18;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_DISPATCH_RENDER_STANDARD, Boolean.valueOf(z18));
        boolean z19 = z5 && sharedPreferences.getBoolean(ApmConfigChangeHelper.FRAME_DATA_SAMPLE, DynamicConstants.needFrameData);
        DynamicConstants.needFrameData = z19;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FRAME_DATA_SAMPLE, Boolean.valueOf(z19));
        boolean z20 = z5 && sharedPreferences.getBoolean(ApmConfigChangeHelper.NEED_FRAME_METRICS, DynamicConstants.needFrameMetrics);
        DynamicConstants.needFrameMetrics = z20;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_FRAME_METRICS, Boolean.valueOf(z20));
        boolean z21 = z5 && sharedPreferences.getBoolean(ApmConfigChangeHelper.NEED_LAUNCH_VISIBLE_CALCULATE_CHANGE, TBAPMConstants.needLaunchVisibleCalculateChange);
        TBAPMConstants.needLaunchVisibleCalculateChange = z21;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_LAUNCH_VISIBLE_CALCULATE_CHANGE, Boolean.valueOf(z21));
        boolean z22 = z5 && sharedPreferences.getBoolean(ApmConfigChangeHelper.NEED_FIRST_FRAME, DynamicConstants.needFirstFrame);
        DynamicConstants.needFirstFrame = z22;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_FIRST_FRAME, Boolean.valueOf(z22));
        boolean z23 = z5 && sharedPreferences.getBoolean(ApmConfigChangeHelper.NEXT_LAUNCH_UPLOAD_SAMPLE, DynamicConstants.needNextLaunchUpload);
        DynamicConstants.needNextLaunchUpload = z23;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEXT_LAUNCH_UPLOAD_SAMPLE, Boolean.valueOf(z23));
        boolean z24 = !z5 || sharedPreferences.getBoolean(ApmConfigChangeHelper.NEED_WX_END_RUNTIME_INFO, DynamicConstants.needWxEndRuntimeInfo);
        DynamicConstants.needWxEndRuntimeInfo = z24;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_WX_END_RUNTIME_INFO, Boolean.valueOf(z24));
        boolean z25 = z5 && sharedPreferences.getBoolean(ApmConfigChangeHelper.NEED_FIX_PAGE_CAST_ERROR, DynamicConstants.needFixPageCastError);
        DynamicConstants.needFixPageCastError = z25;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_FIX_PAGE_CAST_ERROR, Boolean.valueOf(z25));
        boolean z26 = !z5 || sharedPreferences.getBoolean(ApmConfigChangeHelper.NEED_DOWNGRADE_HOOK_AM_TO_28, DynamicConstants.needDowngradeHookAMTo28);
        DynamicConstants.needDowngradeHookAMTo28 = z26;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_DOWNGRADE_HOOK_AM_TO_28, Boolean.valueOf(z26));
        boolean z27 = z5 && sharedPreferences.getBoolean(ApmConfigChangeHelper.MAIN_THREAD_MONITOR_SAMPLE, DynamicConstants.needMainThreadMonitor);
        DynamicConstants.needMainThreadMonitor = z27;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.MAIN_THREAD_MONITOR_SAMPLE, Boolean.valueOf(z27));
        boolean z28 = z5 && sharedPreferences.getBoolean(ApmConfigChangeHelper.NEED_LIFECYCLE_POINT_IN_MAIN, DynamicConstants.needLifecyclePointInMain);
        DynamicConstants.needLifecyclePointInMain = z28;
        DataLoggerUtils.log(ApmConfigChangeHelper.NEED_LIFECYCLE_POINT_IN_MAIN, Boolean.valueOf(z28));
        boolean z29 = z5 && sharedPreferences.getBoolean(ApmConfigChangeHelper.NEED_ASYNC_TO_SYNC_TIME, DynamicConstants.needAsync2SyncTime);
        DynamicConstants.needAsync2SyncTime = z29;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_ASYNC_TO_SYNC_TIME, Boolean.valueOf(z29));
        boolean z30 = z5 && sharedPreferences.getBoolean(ApmConfigChangeHelper.NEED_FINGER_SCROLL_FPS, DynamicConstants.needFingerScrollFPS);
        DynamicConstants.needFingerScrollFPS = z30;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_FINGER_SCROLL_FPS, Boolean.valueOf(z30));
        boolean z31 = z5 && sharedPreferences.getBoolean(ApmConfigChangeHelper.NEED_SCROLL_HITCH_RATE, DynamicConstants.needScrollHitchRate);
        DynamicConstants.needScrollHitchRate = z31;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_SCROLL_HITCH_RATE, Boolean.valueOf(z31));
        boolean z32 = z5 && sharedPreferences.getBoolean(ApmConfigChangeHelper.NEED_WINDOW_PROXY, DynamicConstants.needWindowProxy);
        DynamicConstants.needWindowProxy = z32;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_WINDOW_PROXY, Boolean.valueOf(z32));
        boolean z33 = z5 && sharedPreferences.getBoolean(ApmConfigChangeHelper.BATTERY_CANARY_SAMPLE, DynamicConstants.needBatteryCanary);
        DynamicConstants.needBatteryCanary = z33;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.BATTERY_CANARY_SAMPLE, Boolean.valueOf(z33));
        if (z5) {
            boolean z34 = DynamicConstants.needGlobalPage;
            str = ApmConfigChangeHelper.GLOBAL_PAGE_SAMPLE;
            boolean z35 = sharedPreferences.getBoolean(str, z34);
            DynamicConstants.needGlobalPage = z35;
            DataLoggerUtils.log(TAG, str, Boolean.valueOf(z35));
            if (z5) {
                boolean z36 = DynamicConstants.needSensorProxy;
                str2 = ApmConfigChangeHelper.NEED_SENSOR_PROXY;
                boolean z37 = sharedPreferences.getBoolean(str2, z36);
                DynamicConstants.needSensorProxy = z37;
                DataLoggerUtils.log(TAG, str2, Boolean.valueOf(z37));
                if (z5) {
                    boolean z38 = DynamicConstants.needBlockStack;
                    str3 = ApmConfigChangeHelper.BLOCK_STACK_SAMPLE;
                    boolean z39 = sharedPreferences.getBoolean(str3, z38);
                    DynamicConstants.needBlockStack = z39;
                    DataLoggerUtils.log(TAG, str3, Boolean.valueOf(z39));
                    if (z5) {
                        boolean z40 = DynamicConstants.needFrameMetricsBlockQueue;
                        str4 = ApmConfigChangeHelper.NEED_FRAME_METRICS_QUEUE;
                        boolean z41 = sharedPreferences.getBoolean(str4, z40);
                        DynamicConstants.needFrameMetricsBlockQueue = z41;
                        DataLoggerUtils.log(TAG, str4, Boolean.valueOf(z41));
                        if (z5) {
                            boolean z42 = TBAPMConstants.needUpdatePageData;
                            str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
                            boolean z43 = sharedPreferences.getBoolean(str5, z42);
                            TBAPMConstants.needUpdatePageData = z43;
                            DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
                            boolean z44 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
                            DynamicConstants.needFilteredPageTag = z44;
                            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z44));
                            if (z5) {
                                boolean z45 = DynamicConstants.needWindVaneH5;
                                str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                                boolean z46 = sharedPreferences.getBoolean(str6, z45);
                                DynamicConstants.needWindVaneH5 = z46;
                                DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                                if (z5 || !sharedPreferences.getBoolean(ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, DynamicConstants.needWindVaneUCT2)) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                DynamicConstants.needWindVaneUCT2 = z;
                                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                                if (z5 || !sharedPreferences.getBoolean(ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, DynamicConstants.needLooperObserver)) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                DynamicConstants.needLooperObserver = z2;
                                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                                if (z5 || !sharedPreferences.getBoolean(ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, DynamicConstants.needBg2FgFillInProcedure)) {
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                                DynamicConstants.needBg2FgFillInProcedure = z3;
                                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                                if (z5 || !sharedPreferences.getBoolean(ApmConfigChangeHelper.NEED_PAGE_PSS, DynamicConstants.needPagePss)) {
                                    z4 = false;
                                } else {
                                    z4 = true;
                                }
                                DynamicConstants.needPagePss = z4;
                                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                            }
                            str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                            DynamicConstants.needWindVaneH5 = z46;
                            DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                            if (z5) {
                                z = false;
                            } else {
                                z = false;
                            }
                            DynamicConstants.needWindVaneUCT2 = z;
                            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                            if (z5) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            DynamicConstants.needLooperObserver = z2;
                            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                            if (z5) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            DynamicConstants.needBg2FgFillInProcedure = z3;
                            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                            if (z5) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                            DynamicConstants.needPagePss = z4;
                            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                        }
                        str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
                        TBAPMConstants.needUpdatePageData = z43;
                        DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
                        boolean z47 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
                        DynamicConstants.needFilteredPageTag = z47;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z47));
                        if (z5) {
                            boolean z48 = DynamicConstants.needWindVaneH5;
                            str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                            if (sharedPreferences.getBoolean(str6, z48)) {
                            }
                            DynamicConstants.needWindVaneH5 = z46;
                            DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                            if (z5) {
                                z = false;
                            } else {
                                z = false;
                            }
                            DynamicConstants.needWindVaneUCT2 = z;
                            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                            if (z5) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            DynamicConstants.needLooperObserver = z2;
                            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                            if (z5) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            DynamicConstants.needBg2FgFillInProcedure = z3;
                            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                            if (z5) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                            DynamicConstants.needPagePss = z4;
                            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                        }
                        str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                        DynamicConstants.needWindVaneH5 = z46;
                        DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                        if (z5) {
                            z = false;
                        } else {
                            z = false;
                        }
                        DynamicConstants.needWindVaneUCT2 = z;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                        if (z5) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        DynamicConstants.needLooperObserver = z2;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                        if (z5) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        DynamicConstants.needBg2FgFillInProcedure = z3;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                        if (z5) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        DynamicConstants.needPagePss = z4;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                    }
                    str4 = ApmConfigChangeHelper.NEED_FRAME_METRICS_QUEUE;
                    DynamicConstants.needFrameMetricsBlockQueue = z41;
                    DataLoggerUtils.log(TAG, str4, Boolean.valueOf(z41));
                    if (z5) {
                        boolean z49 = TBAPMConstants.needUpdatePageData;
                        str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
                        if (sharedPreferences.getBoolean(str5, z49)) {
                        }
                        TBAPMConstants.needUpdatePageData = z43;
                        DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
                        boolean z410 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
                        DynamicConstants.needFilteredPageTag = z410;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z410));
                        if (z5) {
                            boolean z411 = DynamicConstants.needWindVaneH5;
                            str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                            if (sharedPreferences.getBoolean(str6, z411)) {
                            }
                            DynamicConstants.needWindVaneH5 = z46;
                            DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                            if (z5) {
                                z = false;
                            } else {
                                z = false;
                            }
                            DynamicConstants.needWindVaneUCT2 = z;
                            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                            if (z5) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            DynamicConstants.needLooperObserver = z2;
                            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                            if (z5) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            DynamicConstants.needBg2FgFillInProcedure = z3;
                            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                            if (z5) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                            DynamicConstants.needPagePss = z4;
                            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                        }
                        str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                        DynamicConstants.needWindVaneH5 = z46;
                        DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                        if (z5) {
                            z = false;
                        } else {
                            z = false;
                        }
                        DynamicConstants.needWindVaneUCT2 = z;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                        if (z5) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        DynamicConstants.needLooperObserver = z2;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                        if (z5) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        DynamicConstants.needBg2FgFillInProcedure = z3;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                        if (z5) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        DynamicConstants.needPagePss = z4;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                    }
                    str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
                    TBAPMConstants.needUpdatePageData = z43;
                    DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
                    boolean z412 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
                    DynamicConstants.needFilteredPageTag = z412;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z412));
                    if (z5) {
                        boolean z413 = DynamicConstants.needWindVaneH5;
                        str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                        if (sharedPreferences.getBoolean(str6, z413)) {
                        }
                        DynamicConstants.needWindVaneH5 = z46;
                        DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                        if (z5) {
                            z = false;
                        } else {
                            z = false;
                        }
                        DynamicConstants.needWindVaneUCT2 = z;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                        if (z5) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        DynamicConstants.needLooperObserver = z2;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                        if (z5) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        DynamicConstants.needBg2FgFillInProcedure = z3;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                        if (z5) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        DynamicConstants.needPagePss = z4;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                    }
                    str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                    DynamicConstants.needWindVaneH5 = z46;
                    DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                    if (z5) {
                        z = false;
                    } else {
                        z = false;
                    }
                    DynamicConstants.needWindVaneUCT2 = z;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                    if (z5) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    DynamicConstants.needLooperObserver = z2;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                    if (z5) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    DynamicConstants.needBg2FgFillInProcedure = z3;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                    if (z5) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    DynamicConstants.needPagePss = z4;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                }
                str3 = ApmConfigChangeHelper.BLOCK_STACK_SAMPLE;
                DynamicConstants.needBlockStack = z39;
                DataLoggerUtils.log(TAG, str3, Boolean.valueOf(z39));
                if (z5) {
                    boolean z414 = DynamicConstants.needFrameMetricsBlockQueue;
                    str4 = ApmConfigChangeHelper.NEED_FRAME_METRICS_QUEUE;
                    if (sharedPreferences.getBoolean(str4, z414)) {
                    }
                    DynamicConstants.needFrameMetricsBlockQueue = z41;
                    DataLoggerUtils.log(TAG, str4, Boolean.valueOf(z41));
                    if (z5) {
                        boolean z415 = TBAPMConstants.needUpdatePageData;
                        str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
                        if (sharedPreferences.getBoolean(str5, z415)) {
                        }
                        TBAPMConstants.needUpdatePageData = z43;
                        DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
                        boolean z416 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
                        DynamicConstants.needFilteredPageTag = z416;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z416));
                        if (z5) {
                            boolean z417 = DynamicConstants.needWindVaneH5;
                            str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                            if (sharedPreferences.getBoolean(str6, z417)) {
                            }
                            DynamicConstants.needWindVaneH5 = z46;
                            DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                            if (z5) {
                                z = false;
                            } else {
                                z = false;
                            }
                            DynamicConstants.needWindVaneUCT2 = z;
                            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                            if (z5) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            DynamicConstants.needLooperObserver = z2;
                            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                            if (z5) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            DynamicConstants.needBg2FgFillInProcedure = z3;
                            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                            if (z5) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                            DynamicConstants.needPagePss = z4;
                            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                        }
                        str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                        DynamicConstants.needWindVaneH5 = z46;
                        DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                        if (z5) {
                            z = false;
                        } else {
                            z = false;
                        }
                        DynamicConstants.needWindVaneUCT2 = z;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                        if (z5) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        DynamicConstants.needLooperObserver = z2;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                        if (z5) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        DynamicConstants.needBg2FgFillInProcedure = z3;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                        if (z5) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        DynamicConstants.needPagePss = z4;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                    }
                    str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
                    TBAPMConstants.needUpdatePageData = z43;
                    DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
                    boolean z418 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
                    DynamicConstants.needFilteredPageTag = z418;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z418));
                    if (z5) {
                        boolean z419 = DynamicConstants.needWindVaneH5;
                        str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                        if (sharedPreferences.getBoolean(str6, z419)) {
                        }
                        DynamicConstants.needWindVaneH5 = z46;
                        DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                        if (z5) {
                            z = false;
                        } else {
                            z = false;
                        }
                        DynamicConstants.needWindVaneUCT2 = z;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                        if (z5) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        DynamicConstants.needLooperObserver = z2;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                        if (z5) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        DynamicConstants.needBg2FgFillInProcedure = z3;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                        if (z5) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        DynamicConstants.needPagePss = z4;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                    }
                    str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                    DynamicConstants.needWindVaneH5 = z46;
                    DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                    if (z5) {
                        z = false;
                    } else {
                        z = false;
                    }
                    DynamicConstants.needWindVaneUCT2 = z;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                    if (z5) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    DynamicConstants.needLooperObserver = z2;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                    if (z5) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    DynamicConstants.needBg2FgFillInProcedure = z3;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                    if (z5) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    DynamicConstants.needPagePss = z4;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                }
                str4 = ApmConfigChangeHelper.NEED_FRAME_METRICS_QUEUE;
                DynamicConstants.needFrameMetricsBlockQueue = z41;
                DataLoggerUtils.log(TAG, str4, Boolean.valueOf(z41));
                if (z5) {
                    boolean z4110 = TBAPMConstants.needUpdatePageData;
                    str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
                    if (sharedPreferences.getBoolean(str5, z4110)) {
                    }
                    TBAPMConstants.needUpdatePageData = z43;
                    DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
                    boolean z4111 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
                    DynamicConstants.needFilteredPageTag = z4111;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z4111));
                    if (z5) {
                        boolean z4112 = DynamicConstants.needWindVaneH5;
                        str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                        if (sharedPreferences.getBoolean(str6, z4112)) {
                        }
                        DynamicConstants.needWindVaneH5 = z46;
                        DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                        if (z5) {
                            z = false;
                        } else {
                            z = false;
                        }
                        DynamicConstants.needWindVaneUCT2 = z;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                        if (z5) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        DynamicConstants.needLooperObserver = z2;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                        if (z5) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        DynamicConstants.needBg2FgFillInProcedure = z3;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                        if (z5) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        DynamicConstants.needPagePss = z4;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                    }
                    str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                    DynamicConstants.needWindVaneH5 = z46;
                    DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                    if (z5) {
                        z = false;
                    } else {
                        z = false;
                    }
                    DynamicConstants.needWindVaneUCT2 = z;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                    if (z5) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    DynamicConstants.needLooperObserver = z2;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                    if (z5) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    DynamicConstants.needBg2FgFillInProcedure = z3;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                    if (z5) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    DynamicConstants.needPagePss = z4;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                }
                str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
                TBAPMConstants.needUpdatePageData = z43;
                DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
                boolean z4113 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
                DynamicConstants.needFilteredPageTag = z4113;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z4113));
                if (z5) {
                    boolean z4114 = DynamicConstants.needWindVaneH5;
                    str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                    if (sharedPreferences.getBoolean(str6, z4114)) {
                    }
                    DynamicConstants.needWindVaneH5 = z46;
                    DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                    if (z5) {
                        z = false;
                    } else {
                        z = false;
                    }
                    DynamicConstants.needWindVaneUCT2 = z;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                    if (z5) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    DynamicConstants.needLooperObserver = z2;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                    if (z5) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    DynamicConstants.needBg2FgFillInProcedure = z3;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                    if (z5) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    DynamicConstants.needPagePss = z4;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                }
                str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                DynamicConstants.needWindVaneH5 = z46;
                DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                if (z5) {
                    z = false;
                } else {
                    z = false;
                }
                DynamicConstants.needWindVaneUCT2 = z;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                if (z5) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                DynamicConstants.needLooperObserver = z2;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                if (z5) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                DynamicConstants.needBg2FgFillInProcedure = z3;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                if (z5) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                DynamicConstants.needPagePss = z4;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
            }
            str2 = ApmConfigChangeHelper.NEED_SENSOR_PROXY;
            DynamicConstants.needSensorProxy = z37;
            DataLoggerUtils.log(TAG, str2, Boolean.valueOf(z37));
            if (z5) {
                boolean z310 = DynamicConstants.needBlockStack;
                str3 = ApmConfigChangeHelper.BLOCK_STACK_SAMPLE;
                if (sharedPreferences.getBoolean(str3, z310)) {
                }
                DynamicConstants.needBlockStack = z39;
                DataLoggerUtils.log(TAG, str3, Boolean.valueOf(z39));
                if (z5) {
                    boolean z4115 = DynamicConstants.needFrameMetricsBlockQueue;
                    str4 = ApmConfigChangeHelper.NEED_FRAME_METRICS_QUEUE;
                    if (sharedPreferences.getBoolean(str4, z4115)) {
                    }
                    DynamicConstants.needFrameMetricsBlockQueue = z41;
                    DataLoggerUtils.log(TAG, str4, Boolean.valueOf(z41));
                    if (z5) {
                        boolean z4116 = TBAPMConstants.needUpdatePageData;
                        str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
                        if (sharedPreferences.getBoolean(str5, z4116)) {
                        }
                        TBAPMConstants.needUpdatePageData = z43;
                        DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
                        boolean z4117 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
                        DynamicConstants.needFilteredPageTag = z4117;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z4117));
                        if (z5) {
                            boolean z4118 = DynamicConstants.needWindVaneH5;
                            str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                            if (sharedPreferences.getBoolean(str6, z4118)) {
                            }
                            DynamicConstants.needWindVaneH5 = z46;
                            DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                            if (z5) {
                                z = false;
                            } else {
                                z = false;
                            }
                            DynamicConstants.needWindVaneUCT2 = z;
                            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                            if (z5) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            DynamicConstants.needLooperObserver = z2;
                            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                            if (z5) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            DynamicConstants.needBg2FgFillInProcedure = z3;
                            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                            if (z5) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                            DynamicConstants.needPagePss = z4;
                            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                        }
                        str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                        DynamicConstants.needWindVaneH5 = z46;
                        DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                        if (z5) {
                            z = false;
                        } else {
                            z = false;
                        }
                        DynamicConstants.needWindVaneUCT2 = z;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                        if (z5) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        DynamicConstants.needLooperObserver = z2;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                        if (z5) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        DynamicConstants.needBg2FgFillInProcedure = z3;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                        if (z5) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        DynamicConstants.needPagePss = z4;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                    }
                    str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
                    TBAPMConstants.needUpdatePageData = z43;
                    DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
                    boolean z4119 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
                    DynamicConstants.needFilteredPageTag = z4119;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z4119));
                    if (z5) {
                        boolean z41110 = DynamicConstants.needWindVaneH5;
                        str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                        if (sharedPreferences.getBoolean(str6, z41110)) {
                        }
                        DynamicConstants.needWindVaneH5 = z46;
                        DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                        if (z5) {
                            z = false;
                        } else {
                            z = false;
                        }
                        DynamicConstants.needWindVaneUCT2 = z;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                        if (z5) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        DynamicConstants.needLooperObserver = z2;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                        if (z5) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        DynamicConstants.needBg2FgFillInProcedure = z3;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                        if (z5) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        DynamicConstants.needPagePss = z4;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                    }
                    str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                    DynamicConstants.needWindVaneH5 = z46;
                    DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                    if (z5) {
                        z = false;
                    } else {
                        z = false;
                    }
                    DynamicConstants.needWindVaneUCT2 = z;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                    if (z5) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    DynamicConstants.needLooperObserver = z2;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                    if (z5) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    DynamicConstants.needBg2FgFillInProcedure = z3;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                    if (z5) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    DynamicConstants.needPagePss = z4;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                }
                str4 = ApmConfigChangeHelper.NEED_FRAME_METRICS_QUEUE;
                DynamicConstants.needFrameMetricsBlockQueue = z41;
                DataLoggerUtils.log(TAG, str4, Boolean.valueOf(z41));
                if (z5) {
                    boolean z41111 = TBAPMConstants.needUpdatePageData;
                    str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
                    if (sharedPreferences.getBoolean(str5, z41111)) {
                    }
                    TBAPMConstants.needUpdatePageData = z43;
                    DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
                    boolean z41112 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
                    DynamicConstants.needFilteredPageTag = z41112;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z41112));
                    if (z5) {
                        boolean z41113 = DynamicConstants.needWindVaneH5;
                        str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                        if (sharedPreferences.getBoolean(str6, z41113)) {
                        }
                        DynamicConstants.needWindVaneH5 = z46;
                        DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                        if (z5) {
                            z = false;
                        } else {
                            z = false;
                        }
                        DynamicConstants.needWindVaneUCT2 = z;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                        if (z5) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        DynamicConstants.needLooperObserver = z2;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                        if (z5) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        DynamicConstants.needBg2FgFillInProcedure = z3;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                        if (z5) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        DynamicConstants.needPagePss = z4;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                    }
                    str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                    DynamicConstants.needWindVaneH5 = z46;
                    DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                    if (z5) {
                        z = false;
                    } else {
                        z = false;
                    }
                    DynamicConstants.needWindVaneUCT2 = z;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                    if (z5) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    DynamicConstants.needLooperObserver = z2;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                    if (z5) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    DynamicConstants.needBg2FgFillInProcedure = z3;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                    if (z5) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    DynamicConstants.needPagePss = z4;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                }
                str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
                TBAPMConstants.needUpdatePageData = z43;
                DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
                boolean z41114 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
                DynamicConstants.needFilteredPageTag = z41114;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z41114));
                if (z5) {
                    boolean z41115 = DynamicConstants.needWindVaneH5;
                    str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                    if (sharedPreferences.getBoolean(str6, z41115)) {
                    }
                    DynamicConstants.needWindVaneH5 = z46;
                    DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                    if (z5) {
                        z = false;
                    } else {
                        z = false;
                    }
                    DynamicConstants.needWindVaneUCT2 = z;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                    if (z5) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    DynamicConstants.needLooperObserver = z2;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                    if (z5) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    DynamicConstants.needBg2FgFillInProcedure = z3;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                    if (z5) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    DynamicConstants.needPagePss = z4;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                }
                str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                DynamicConstants.needWindVaneH5 = z46;
                DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                if (z5) {
                    z = false;
                } else {
                    z = false;
                }
                DynamicConstants.needWindVaneUCT2 = z;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                if (z5) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                DynamicConstants.needLooperObserver = z2;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                if (z5) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                DynamicConstants.needBg2FgFillInProcedure = z3;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                if (z5) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                DynamicConstants.needPagePss = z4;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
            }
            str3 = ApmConfigChangeHelper.BLOCK_STACK_SAMPLE;
            DynamicConstants.needBlockStack = z39;
            DataLoggerUtils.log(TAG, str3, Boolean.valueOf(z39));
            if (z5) {
                boolean z41116 = DynamicConstants.needFrameMetricsBlockQueue;
                str4 = ApmConfigChangeHelper.NEED_FRAME_METRICS_QUEUE;
                if (sharedPreferences.getBoolean(str4, z41116)) {
                }
                DynamicConstants.needFrameMetricsBlockQueue = z41;
                DataLoggerUtils.log(TAG, str4, Boolean.valueOf(z41));
                if (z5) {
                    boolean z41117 = TBAPMConstants.needUpdatePageData;
                    str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
                    if (sharedPreferences.getBoolean(str5, z41117)) {
                    }
                    TBAPMConstants.needUpdatePageData = z43;
                    DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
                    boolean z41118 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
                    DynamicConstants.needFilteredPageTag = z41118;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z41118));
                    if (z5) {
                        boolean z41119 = DynamicConstants.needWindVaneH5;
                        str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                        if (sharedPreferences.getBoolean(str6, z41119)) {
                        }
                        DynamicConstants.needWindVaneH5 = z46;
                        DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                        if (z5) {
                            z = false;
                        } else {
                            z = false;
                        }
                        DynamicConstants.needWindVaneUCT2 = z;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                        if (z5) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        DynamicConstants.needLooperObserver = z2;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                        if (z5) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        DynamicConstants.needBg2FgFillInProcedure = z3;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                        if (z5) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        DynamicConstants.needPagePss = z4;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                    }
                    str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                    DynamicConstants.needWindVaneH5 = z46;
                    DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                    if (z5) {
                        z = false;
                    } else {
                        z = false;
                    }
                    DynamicConstants.needWindVaneUCT2 = z;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                    if (z5) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    DynamicConstants.needLooperObserver = z2;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                    if (z5) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    DynamicConstants.needBg2FgFillInProcedure = z3;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                    if (z5) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    DynamicConstants.needPagePss = z4;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                }
                str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
                TBAPMConstants.needUpdatePageData = z43;
                DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
                boolean z411110 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
                DynamicConstants.needFilteredPageTag = z411110;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z411110));
                if (z5) {
                    boolean z411111 = DynamicConstants.needWindVaneH5;
                    str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                    if (sharedPreferences.getBoolean(str6, z411111)) {
                    }
                    DynamicConstants.needWindVaneH5 = z46;
                    DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                    if (z5) {
                        z = false;
                    } else {
                        z = false;
                    }
                    DynamicConstants.needWindVaneUCT2 = z;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                    if (z5) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    DynamicConstants.needLooperObserver = z2;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                    if (z5) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    DynamicConstants.needBg2FgFillInProcedure = z3;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                    if (z5) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    DynamicConstants.needPagePss = z4;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                }
                str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                DynamicConstants.needWindVaneH5 = z46;
                DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                if (z5) {
                    z = false;
                } else {
                    z = false;
                }
                DynamicConstants.needWindVaneUCT2 = z;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                if (z5) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                DynamicConstants.needLooperObserver = z2;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                if (z5) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                DynamicConstants.needBg2FgFillInProcedure = z3;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                if (z5) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                DynamicConstants.needPagePss = z4;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
            }
            str4 = ApmConfigChangeHelper.NEED_FRAME_METRICS_QUEUE;
            DynamicConstants.needFrameMetricsBlockQueue = z41;
            DataLoggerUtils.log(TAG, str4, Boolean.valueOf(z41));
            if (z5) {
                boolean z411112 = TBAPMConstants.needUpdatePageData;
                str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
                if (sharedPreferences.getBoolean(str5, z411112)) {
                }
                TBAPMConstants.needUpdatePageData = z43;
                DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
                boolean z411113 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
                DynamicConstants.needFilteredPageTag = z411113;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z411113));
                if (z5) {
                    boolean z411114 = DynamicConstants.needWindVaneH5;
                    str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                    if (sharedPreferences.getBoolean(str6, z411114)) {
                    }
                    DynamicConstants.needWindVaneH5 = z46;
                    DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                    if (z5) {
                        z = false;
                    } else {
                        z = false;
                    }
                    DynamicConstants.needWindVaneUCT2 = z;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                    if (z5) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    DynamicConstants.needLooperObserver = z2;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                    if (z5) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    DynamicConstants.needBg2FgFillInProcedure = z3;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                    if (z5) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    DynamicConstants.needPagePss = z4;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                }
                str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                DynamicConstants.needWindVaneH5 = z46;
                DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                if (z5) {
                    z = false;
                } else {
                    z = false;
                }
                DynamicConstants.needWindVaneUCT2 = z;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                if (z5) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                DynamicConstants.needLooperObserver = z2;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                if (z5) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                DynamicConstants.needBg2FgFillInProcedure = z3;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                if (z5) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                DynamicConstants.needPagePss = z4;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
            }
            str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
            TBAPMConstants.needUpdatePageData = z43;
            DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
            boolean z411115 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
            DynamicConstants.needFilteredPageTag = z411115;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z411115));
            if (z5) {
                boolean z411116 = DynamicConstants.needWindVaneH5;
                str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                if (sharedPreferences.getBoolean(str6, z411116)) {
                }
                DynamicConstants.needWindVaneH5 = z46;
                DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                if (z5) {
                    z = false;
                } else {
                    z = false;
                }
                DynamicConstants.needWindVaneUCT2 = z;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                if (z5) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                DynamicConstants.needLooperObserver = z2;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                if (z5) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                DynamicConstants.needBg2FgFillInProcedure = z3;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                if (z5) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                DynamicConstants.needPagePss = z4;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
            }
            str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
            DynamicConstants.needWindVaneH5 = z46;
            DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
            if (z5) {
                z = false;
            } else {
                z = false;
            }
            DynamicConstants.needWindVaneUCT2 = z;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
            if (z5) {
                z2 = false;
            } else {
                z2 = false;
            }
            DynamicConstants.needLooperObserver = z2;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
            if (z5) {
                z3 = false;
            } else {
                z3 = false;
            }
            DynamicConstants.needBg2FgFillInProcedure = z3;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
            if (z5) {
                z4 = false;
            } else {
                z4 = false;
            }
            DynamicConstants.needPagePss = z4;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
        }
        str = ApmConfigChangeHelper.GLOBAL_PAGE_SAMPLE;
        DynamicConstants.needGlobalPage = z35;
        DataLoggerUtils.log(TAG, str, Boolean.valueOf(z35));
        if (z5) {
            boolean z311 = DynamicConstants.needSensorProxy;
            str2 = ApmConfigChangeHelper.NEED_SENSOR_PROXY;
            if (sharedPreferences.getBoolean(str2, z311)) {
            }
            DynamicConstants.needSensorProxy = z37;
            DataLoggerUtils.log(TAG, str2, Boolean.valueOf(z37));
            if (z5) {
                boolean z312 = DynamicConstants.needBlockStack;
                str3 = ApmConfigChangeHelper.BLOCK_STACK_SAMPLE;
                if (sharedPreferences.getBoolean(str3, z312)) {
                }
                DynamicConstants.needBlockStack = z39;
                DataLoggerUtils.log(TAG, str3, Boolean.valueOf(z39));
                if (z5) {
                    boolean z411117 = DynamicConstants.needFrameMetricsBlockQueue;
                    str4 = ApmConfigChangeHelper.NEED_FRAME_METRICS_QUEUE;
                    if (sharedPreferences.getBoolean(str4, z411117)) {
                    }
                    DynamicConstants.needFrameMetricsBlockQueue = z41;
                    DataLoggerUtils.log(TAG, str4, Boolean.valueOf(z41));
                    if (z5) {
                        boolean z411118 = TBAPMConstants.needUpdatePageData;
                        str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
                        if (sharedPreferences.getBoolean(str5, z411118)) {
                        }
                        TBAPMConstants.needUpdatePageData = z43;
                        DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
                        boolean z411119 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
                        DynamicConstants.needFilteredPageTag = z411119;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z411119));
                        if (z5) {
                            boolean z4111110 = DynamicConstants.needWindVaneH5;
                            str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                            if (sharedPreferences.getBoolean(str6, z4111110)) {
                            }
                            DynamicConstants.needWindVaneH5 = z46;
                            DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                            if (z5) {
                                z = false;
                            } else {
                                z = false;
                            }
                            DynamicConstants.needWindVaneUCT2 = z;
                            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                            if (z5) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            DynamicConstants.needLooperObserver = z2;
                            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                            if (z5) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            DynamicConstants.needBg2FgFillInProcedure = z3;
                            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                            if (z5) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                            DynamicConstants.needPagePss = z4;
                            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                        }
                        str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                        DynamicConstants.needWindVaneH5 = z46;
                        DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                        if (z5) {
                            z = false;
                        } else {
                            z = false;
                        }
                        DynamicConstants.needWindVaneUCT2 = z;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                        if (z5) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        DynamicConstants.needLooperObserver = z2;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                        if (z5) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        DynamicConstants.needBg2FgFillInProcedure = z3;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                        if (z5) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        DynamicConstants.needPagePss = z4;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                    }
                    str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
                    TBAPMConstants.needUpdatePageData = z43;
                    DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
                    boolean z4111111 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
                    DynamicConstants.needFilteredPageTag = z4111111;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z4111111));
                    if (z5) {
                        boolean z4111112 = DynamicConstants.needWindVaneH5;
                        str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                        if (sharedPreferences.getBoolean(str6, z4111112)) {
                        }
                        DynamicConstants.needWindVaneH5 = z46;
                        DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                        if (z5) {
                            z = false;
                        } else {
                            z = false;
                        }
                        DynamicConstants.needWindVaneUCT2 = z;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                        if (z5) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        DynamicConstants.needLooperObserver = z2;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                        if (z5) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        DynamicConstants.needBg2FgFillInProcedure = z3;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                        if (z5) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        DynamicConstants.needPagePss = z4;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                    }
                    str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                    DynamicConstants.needWindVaneH5 = z46;
                    DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                    if (z5) {
                        z = false;
                    } else {
                        z = false;
                    }
                    DynamicConstants.needWindVaneUCT2 = z;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                    if (z5) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    DynamicConstants.needLooperObserver = z2;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                    if (z5) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    DynamicConstants.needBg2FgFillInProcedure = z3;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                    if (z5) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    DynamicConstants.needPagePss = z4;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                }
                str4 = ApmConfigChangeHelper.NEED_FRAME_METRICS_QUEUE;
                DynamicConstants.needFrameMetricsBlockQueue = z41;
                DataLoggerUtils.log(TAG, str4, Boolean.valueOf(z41));
                if (z5) {
                    boolean z4111113 = TBAPMConstants.needUpdatePageData;
                    str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
                    if (sharedPreferences.getBoolean(str5, z4111113)) {
                    }
                    TBAPMConstants.needUpdatePageData = z43;
                    DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
                    boolean z4111114 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
                    DynamicConstants.needFilteredPageTag = z4111114;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z4111114));
                    if (z5) {
                        boolean z4111115 = DynamicConstants.needWindVaneH5;
                        str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                        if (sharedPreferences.getBoolean(str6, z4111115)) {
                        }
                        DynamicConstants.needWindVaneH5 = z46;
                        DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                        if (z5) {
                            z = false;
                        } else {
                            z = false;
                        }
                        DynamicConstants.needWindVaneUCT2 = z;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                        if (z5) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        DynamicConstants.needLooperObserver = z2;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                        if (z5) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        DynamicConstants.needBg2FgFillInProcedure = z3;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                        if (z5) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        DynamicConstants.needPagePss = z4;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                    }
                    str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                    DynamicConstants.needWindVaneH5 = z46;
                    DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                    if (z5) {
                        z = false;
                    } else {
                        z = false;
                    }
                    DynamicConstants.needWindVaneUCT2 = z;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                    if (z5) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    DynamicConstants.needLooperObserver = z2;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                    if (z5) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    DynamicConstants.needBg2FgFillInProcedure = z3;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                    if (z5) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    DynamicConstants.needPagePss = z4;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                }
                str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
                TBAPMConstants.needUpdatePageData = z43;
                DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
                boolean z4111116 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
                DynamicConstants.needFilteredPageTag = z4111116;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z4111116));
                if (z5) {
                    boolean z4111117 = DynamicConstants.needWindVaneH5;
                    str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                    if (sharedPreferences.getBoolean(str6, z4111117)) {
                    }
                    DynamicConstants.needWindVaneH5 = z46;
                    DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                    if (z5) {
                        z = false;
                    } else {
                        z = false;
                    }
                    DynamicConstants.needWindVaneUCT2 = z;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                    if (z5) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    DynamicConstants.needLooperObserver = z2;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                    if (z5) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    DynamicConstants.needBg2FgFillInProcedure = z3;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                    if (z5) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    DynamicConstants.needPagePss = z4;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                }
                str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                DynamicConstants.needWindVaneH5 = z46;
                DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                if (z5) {
                    z = false;
                } else {
                    z = false;
                }
                DynamicConstants.needWindVaneUCT2 = z;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                if (z5) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                DynamicConstants.needLooperObserver = z2;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                if (z5) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                DynamicConstants.needBg2FgFillInProcedure = z3;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                if (z5) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                DynamicConstants.needPagePss = z4;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
            }
            str3 = ApmConfigChangeHelper.BLOCK_STACK_SAMPLE;
            DynamicConstants.needBlockStack = z39;
            DataLoggerUtils.log(TAG, str3, Boolean.valueOf(z39));
            if (z5) {
                boolean z4111118 = DynamicConstants.needFrameMetricsBlockQueue;
                str4 = ApmConfigChangeHelper.NEED_FRAME_METRICS_QUEUE;
                if (sharedPreferences.getBoolean(str4, z4111118)) {
                }
                DynamicConstants.needFrameMetricsBlockQueue = z41;
                DataLoggerUtils.log(TAG, str4, Boolean.valueOf(z41));
                if (z5) {
                    boolean z4111119 = TBAPMConstants.needUpdatePageData;
                    str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
                    if (sharedPreferences.getBoolean(str5, z4111119)) {
                    }
                    TBAPMConstants.needUpdatePageData = z43;
                    DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
                    boolean z41111110 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
                    DynamicConstants.needFilteredPageTag = z41111110;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z41111110));
                    if (z5) {
                        boolean z41111111 = DynamicConstants.needWindVaneH5;
                        str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                        if (sharedPreferences.getBoolean(str6, z41111111)) {
                        }
                        DynamicConstants.needWindVaneH5 = z46;
                        DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                        if (z5) {
                            z = false;
                        } else {
                            z = false;
                        }
                        DynamicConstants.needWindVaneUCT2 = z;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                        if (z5) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        DynamicConstants.needLooperObserver = z2;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                        if (z5) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        DynamicConstants.needBg2FgFillInProcedure = z3;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                        if (z5) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        DynamicConstants.needPagePss = z4;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                    }
                    str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                    DynamicConstants.needWindVaneH5 = z46;
                    DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                    if (z5) {
                        z = false;
                    } else {
                        z = false;
                    }
                    DynamicConstants.needWindVaneUCT2 = z;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                    if (z5) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    DynamicConstants.needLooperObserver = z2;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                    if (z5) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    DynamicConstants.needBg2FgFillInProcedure = z3;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                    if (z5) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    DynamicConstants.needPagePss = z4;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                }
                str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
                TBAPMConstants.needUpdatePageData = z43;
                DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
                boolean z41111112 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
                DynamicConstants.needFilteredPageTag = z41111112;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z41111112));
                if (z5) {
                    boolean z41111113 = DynamicConstants.needWindVaneH5;
                    str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                    if (sharedPreferences.getBoolean(str6, z41111113)) {
                    }
                    DynamicConstants.needWindVaneH5 = z46;
                    DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                    if (z5) {
                        z = false;
                    } else {
                        z = false;
                    }
                    DynamicConstants.needWindVaneUCT2 = z;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                    if (z5) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    DynamicConstants.needLooperObserver = z2;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                    if (z5) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    DynamicConstants.needBg2FgFillInProcedure = z3;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                    if (z5) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    DynamicConstants.needPagePss = z4;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                }
                str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                DynamicConstants.needWindVaneH5 = z46;
                DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                if (z5) {
                    z = false;
                } else {
                    z = false;
                }
                DynamicConstants.needWindVaneUCT2 = z;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                if (z5) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                DynamicConstants.needLooperObserver = z2;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                if (z5) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                DynamicConstants.needBg2FgFillInProcedure = z3;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                if (z5) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                DynamicConstants.needPagePss = z4;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
            }
            str4 = ApmConfigChangeHelper.NEED_FRAME_METRICS_QUEUE;
            DynamicConstants.needFrameMetricsBlockQueue = z41;
            DataLoggerUtils.log(TAG, str4, Boolean.valueOf(z41));
            if (z5) {
                boolean z41111114 = TBAPMConstants.needUpdatePageData;
                str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
                if (sharedPreferences.getBoolean(str5, z41111114)) {
                }
                TBAPMConstants.needUpdatePageData = z43;
                DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
                boolean z41111115 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
                DynamicConstants.needFilteredPageTag = z41111115;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z41111115));
                if (z5) {
                    boolean z41111116 = DynamicConstants.needWindVaneH5;
                    str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                    if (sharedPreferences.getBoolean(str6, z41111116)) {
                    }
                    DynamicConstants.needWindVaneH5 = z46;
                    DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                    if (z5) {
                        z = false;
                    } else {
                        z = false;
                    }
                    DynamicConstants.needWindVaneUCT2 = z;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                    if (z5) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    DynamicConstants.needLooperObserver = z2;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                    if (z5) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    DynamicConstants.needBg2FgFillInProcedure = z3;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                    if (z5) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    DynamicConstants.needPagePss = z4;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                }
                str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                DynamicConstants.needWindVaneH5 = z46;
                DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                if (z5) {
                    z = false;
                } else {
                    z = false;
                }
                DynamicConstants.needWindVaneUCT2 = z;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                if (z5) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                DynamicConstants.needLooperObserver = z2;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                if (z5) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                DynamicConstants.needBg2FgFillInProcedure = z3;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                if (z5) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                DynamicConstants.needPagePss = z4;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
            }
            str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
            TBAPMConstants.needUpdatePageData = z43;
            DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
            boolean z41111117 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
            DynamicConstants.needFilteredPageTag = z41111117;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z41111117));
            if (z5) {
                boolean z41111118 = DynamicConstants.needWindVaneH5;
                str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                if (sharedPreferences.getBoolean(str6, z41111118)) {
                }
                DynamicConstants.needWindVaneH5 = z46;
                DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                if (z5) {
                    z = false;
                } else {
                    z = false;
                }
                DynamicConstants.needWindVaneUCT2 = z;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                if (z5) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                DynamicConstants.needLooperObserver = z2;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                if (z5) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                DynamicConstants.needBg2FgFillInProcedure = z3;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                if (z5) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                DynamicConstants.needPagePss = z4;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
            }
            str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
            DynamicConstants.needWindVaneH5 = z46;
            DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
            if (z5) {
                z = false;
            } else {
                z = false;
            }
            DynamicConstants.needWindVaneUCT2 = z;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
            if (z5) {
                z2 = false;
            } else {
                z2 = false;
            }
            DynamicConstants.needLooperObserver = z2;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
            if (z5) {
                z3 = false;
            } else {
                z3 = false;
            }
            DynamicConstants.needBg2FgFillInProcedure = z3;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
            if (z5) {
                z4 = false;
            } else {
                z4 = false;
            }
            DynamicConstants.needPagePss = z4;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
        }
        str2 = ApmConfigChangeHelper.NEED_SENSOR_PROXY;
        DynamicConstants.needSensorProxy = z37;
        DataLoggerUtils.log(TAG, str2, Boolean.valueOf(z37));
        if (z5) {
            boolean z313 = DynamicConstants.needBlockStack;
            str3 = ApmConfigChangeHelper.BLOCK_STACK_SAMPLE;
            if (sharedPreferences.getBoolean(str3, z313)) {
            }
            DynamicConstants.needBlockStack = z39;
            DataLoggerUtils.log(TAG, str3, Boolean.valueOf(z39));
            if (z5) {
                boolean z41111119 = DynamicConstants.needFrameMetricsBlockQueue;
                str4 = ApmConfigChangeHelper.NEED_FRAME_METRICS_QUEUE;
                if (sharedPreferences.getBoolean(str4, z41111119)) {
                }
                DynamicConstants.needFrameMetricsBlockQueue = z41;
                DataLoggerUtils.log(TAG, str4, Boolean.valueOf(z41));
                if (z5) {
                    boolean z411111110 = TBAPMConstants.needUpdatePageData;
                    str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
                    if (sharedPreferences.getBoolean(str5, z411111110)) {
                    }
                    TBAPMConstants.needUpdatePageData = z43;
                    DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
                    boolean z411111111 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
                    DynamicConstants.needFilteredPageTag = z411111111;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z411111111));
                    if (z5) {
                        boolean z411111112 = DynamicConstants.needWindVaneH5;
                        str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                        if (sharedPreferences.getBoolean(str6, z411111112)) {
                        }
                        DynamicConstants.needWindVaneH5 = z46;
                        DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                        if (z5) {
                            z = false;
                        } else {
                            z = false;
                        }
                        DynamicConstants.needWindVaneUCT2 = z;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                        if (z5) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        DynamicConstants.needLooperObserver = z2;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                        if (z5) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        DynamicConstants.needBg2FgFillInProcedure = z3;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                        if (z5) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        DynamicConstants.needPagePss = z4;
                        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                    }
                    str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                    DynamicConstants.needWindVaneH5 = z46;
                    DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                    if (z5) {
                        z = false;
                    } else {
                        z = false;
                    }
                    DynamicConstants.needWindVaneUCT2 = z;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                    if (z5) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    DynamicConstants.needLooperObserver = z2;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                    if (z5) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    DynamicConstants.needBg2FgFillInProcedure = z3;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                    if (z5) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    DynamicConstants.needPagePss = z4;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                }
                str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
                TBAPMConstants.needUpdatePageData = z43;
                DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
                boolean z411111113 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
                DynamicConstants.needFilteredPageTag = z411111113;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z411111113));
                if (z5) {
                    boolean z411111114 = DynamicConstants.needWindVaneH5;
                    str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                    if (sharedPreferences.getBoolean(str6, z411111114)) {
                    }
                    DynamicConstants.needWindVaneH5 = z46;
                    DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                    if (z5) {
                        z = false;
                    } else {
                        z = false;
                    }
                    DynamicConstants.needWindVaneUCT2 = z;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                    if (z5) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    DynamicConstants.needLooperObserver = z2;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                    if (z5) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    DynamicConstants.needBg2FgFillInProcedure = z3;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                    if (z5) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    DynamicConstants.needPagePss = z4;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                }
                str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                DynamicConstants.needWindVaneH5 = z46;
                DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                if (z5) {
                    z = false;
                } else {
                    z = false;
                }
                DynamicConstants.needWindVaneUCT2 = z;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                if (z5) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                DynamicConstants.needLooperObserver = z2;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                if (z5) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                DynamicConstants.needBg2FgFillInProcedure = z3;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                if (z5) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                DynamicConstants.needPagePss = z4;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
            }
            str4 = ApmConfigChangeHelper.NEED_FRAME_METRICS_QUEUE;
            DynamicConstants.needFrameMetricsBlockQueue = z41;
            DataLoggerUtils.log(TAG, str4, Boolean.valueOf(z41));
            if (z5) {
                boolean z411111115 = TBAPMConstants.needUpdatePageData;
                str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
                if (sharedPreferences.getBoolean(str5, z411111115)) {
                }
                TBAPMConstants.needUpdatePageData = z43;
                DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
                boolean z411111116 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
                DynamicConstants.needFilteredPageTag = z411111116;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z411111116));
                if (z5) {
                    boolean z411111117 = DynamicConstants.needWindVaneH5;
                    str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                    if (sharedPreferences.getBoolean(str6, z411111117)) {
                    }
                    DynamicConstants.needWindVaneH5 = z46;
                    DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                    if (z5) {
                        z = false;
                    } else {
                        z = false;
                    }
                    DynamicConstants.needWindVaneUCT2 = z;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                    if (z5) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    DynamicConstants.needLooperObserver = z2;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                    if (z5) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    DynamicConstants.needBg2FgFillInProcedure = z3;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                    if (z5) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    DynamicConstants.needPagePss = z4;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                }
                str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                DynamicConstants.needWindVaneH5 = z46;
                DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                if (z5) {
                    z = false;
                } else {
                    z = false;
                }
                DynamicConstants.needWindVaneUCT2 = z;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                if (z5) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                DynamicConstants.needLooperObserver = z2;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                if (z5) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                DynamicConstants.needBg2FgFillInProcedure = z3;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                if (z5) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                DynamicConstants.needPagePss = z4;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
            }
            str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
            TBAPMConstants.needUpdatePageData = z43;
            DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
            boolean z411111118 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
            DynamicConstants.needFilteredPageTag = z411111118;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z411111118));
            if (z5) {
                boolean z411111119 = DynamicConstants.needWindVaneH5;
                str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                if (sharedPreferences.getBoolean(str6, z411111119)) {
                }
                DynamicConstants.needWindVaneH5 = z46;
                DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                if (z5) {
                    z = false;
                } else {
                    z = false;
                }
                DynamicConstants.needWindVaneUCT2 = z;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                if (z5) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                DynamicConstants.needLooperObserver = z2;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                if (z5) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                DynamicConstants.needBg2FgFillInProcedure = z3;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                if (z5) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                DynamicConstants.needPagePss = z4;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
            }
            str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
            DynamicConstants.needWindVaneH5 = z46;
            DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
            if (z5) {
                z = false;
            } else {
                z = false;
            }
            DynamicConstants.needWindVaneUCT2 = z;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
            if (z5) {
                z2 = false;
            } else {
                z2 = false;
            }
            DynamicConstants.needLooperObserver = z2;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
            if (z5) {
                z3 = false;
            } else {
                z3 = false;
            }
            DynamicConstants.needBg2FgFillInProcedure = z3;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
            if (z5) {
                z4 = false;
            } else {
                z4 = false;
            }
            DynamicConstants.needPagePss = z4;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
        }
        str3 = ApmConfigChangeHelper.BLOCK_STACK_SAMPLE;
        DynamicConstants.needBlockStack = z39;
        DataLoggerUtils.log(TAG, str3, Boolean.valueOf(z39));
        if (z5) {
            boolean z411111120 = DynamicConstants.needFrameMetricsBlockQueue;
            str4 = ApmConfigChangeHelper.NEED_FRAME_METRICS_QUEUE;
            if (sharedPreferences.getBoolean(str4, z411111120)) {
            }
            DynamicConstants.needFrameMetricsBlockQueue = z41;
            DataLoggerUtils.log(TAG, str4, Boolean.valueOf(z41));
            if (z5) {
                boolean z4111111110 = TBAPMConstants.needUpdatePageData;
                str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
                if (sharedPreferences.getBoolean(str5, z4111111110)) {
                }
                TBAPMConstants.needUpdatePageData = z43;
                DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
                boolean z4111111111 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
                DynamicConstants.needFilteredPageTag = z4111111111;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z4111111111));
                if (z5) {
                    boolean z4111111112 = DynamicConstants.needWindVaneH5;
                    str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                    if (sharedPreferences.getBoolean(str6, z4111111112)) {
                    }
                    DynamicConstants.needWindVaneH5 = z46;
                    DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                    if (z5) {
                        z = false;
                    } else {
                        z = false;
                    }
                    DynamicConstants.needWindVaneUCT2 = z;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                    if (z5) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    DynamicConstants.needLooperObserver = z2;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                    if (z5) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    DynamicConstants.needBg2FgFillInProcedure = z3;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                    if (z5) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    DynamicConstants.needPagePss = z4;
                    DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
                }
                str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                DynamicConstants.needWindVaneH5 = z46;
                DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                if (z5) {
                    z = false;
                } else {
                    z = false;
                }
                DynamicConstants.needWindVaneUCT2 = z;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                if (z5) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                DynamicConstants.needLooperObserver = z2;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                if (z5) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                DynamicConstants.needBg2FgFillInProcedure = z3;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                if (z5) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                DynamicConstants.needPagePss = z4;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
            }
            str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
            TBAPMConstants.needUpdatePageData = z43;
            DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
            boolean z4111111113 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
            DynamicConstants.needFilteredPageTag = z4111111113;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z4111111113));
            if (z5) {
                boolean z4111111114 = DynamicConstants.needWindVaneH5;
                str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                if (sharedPreferences.getBoolean(str6, z4111111114)) {
                }
                DynamicConstants.needWindVaneH5 = z46;
                DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                if (z5) {
                    z = false;
                } else {
                    z = false;
                }
                DynamicConstants.needWindVaneUCT2 = z;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                if (z5) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                DynamicConstants.needLooperObserver = z2;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                if (z5) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                DynamicConstants.needBg2FgFillInProcedure = z3;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                if (z5) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                DynamicConstants.needPagePss = z4;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
            }
            str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
            DynamicConstants.needWindVaneH5 = z46;
            DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
            if (z5) {
                z = false;
            } else {
                z = false;
            }
            DynamicConstants.needWindVaneUCT2 = z;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
            if (z5) {
                z2 = false;
            } else {
                z2 = false;
            }
            DynamicConstants.needLooperObserver = z2;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
            if (z5) {
                z3 = false;
            } else {
                z3 = false;
            }
            DynamicConstants.needBg2FgFillInProcedure = z3;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
            if (z5) {
                z4 = false;
            } else {
                z4 = false;
            }
            DynamicConstants.needPagePss = z4;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
        }
        str4 = ApmConfigChangeHelper.NEED_FRAME_METRICS_QUEUE;
        DynamicConstants.needFrameMetricsBlockQueue = z41;
        DataLoggerUtils.log(TAG, str4, Boolean.valueOf(z41));
        if (z5) {
            boolean z4111111115 = TBAPMConstants.needUpdatePageData;
            str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
            if (sharedPreferences.getBoolean(str5, z4111111115)) {
            }
            TBAPMConstants.needUpdatePageData = z43;
            DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
            boolean z4111111116 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
            DynamicConstants.needFilteredPageTag = z4111111116;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z4111111116));
            if (z5) {
                boolean z4111111117 = DynamicConstants.needWindVaneH5;
                str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
                if (sharedPreferences.getBoolean(str6, z4111111117)) {
                }
                DynamicConstants.needWindVaneH5 = z46;
                DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
                if (z5) {
                    z = false;
                } else {
                    z = false;
                }
                DynamicConstants.needWindVaneUCT2 = z;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
                if (z5) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                DynamicConstants.needLooperObserver = z2;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
                if (z5) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                DynamicConstants.needBg2FgFillInProcedure = z3;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
                if (z5) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                DynamicConstants.needPagePss = z4;
                DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
            }
            str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
            DynamicConstants.needWindVaneH5 = z46;
            DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
            if (z5) {
                z = false;
            } else {
                z = false;
            }
            DynamicConstants.needWindVaneUCT2 = z;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
            if (z5) {
                z2 = false;
            } else {
                z2 = false;
            }
            DynamicConstants.needLooperObserver = z2;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
            if (z5) {
                z3 = false;
            } else {
                z3 = false;
            }
            DynamicConstants.needBg2FgFillInProcedure = z3;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
            if (z5) {
                z4 = false;
            } else {
                z4 = false;
            }
            DynamicConstants.needPagePss = z4;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
        }
        str5 = ApmConfigChangeHelper.UPDATE_PAGE_DATA_SAMPLE;
        TBAPMConstants.needUpdatePageData = z43;
        DataLoggerUtils.log(TAG, str5, Boolean.valueOf(z43));
        boolean z4111111118 = sharedPreferences.getBoolean(ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, DynamicConstants.needFilteredPageTag);
        DynamicConstants.needFilteredPageTag = z4111111118;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.FILTERED_PAGE_TAG_SAMPLE, Boolean.valueOf(z4111111118));
        if (z5) {
            boolean z4111111119 = DynamicConstants.needWindVaneH5;
            str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
            if (sharedPreferences.getBoolean(str6, z4111111119)) {
            }
            DynamicConstants.needWindVaneH5 = z46;
            DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
            if (z5) {
                z = false;
            } else {
                z = false;
            }
            DynamicConstants.needWindVaneUCT2 = z;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
            if (z5) {
                z2 = false;
            } else {
                z2 = false;
            }
            DynamicConstants.needLooperObserver = z2;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
            if (z5) {
                z3 = false;
            } else {
                z3 = false;
            }
            DynamicConstants.needBg2FgFillInProcedure = z3;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
            if (z5) {
                z4 = false;
            } else {
                z4 = false;
            }
            DynamicConstants.needPagePss = z4;
            DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
        }
        str6 = ApmConfigChangeHelper.WINDVANE_H5_SAMPLE;
        DynamicConstants.needWindVaneH5 = z46;
        DataLoggerUtils.log(TAG, str6, Boolean.valueOf(z46));
        if (z5) {
            z = false;
        } else {
            z = false;
        }
        DynamicConstants.needWindVaneUCT2 = z;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.WINDVANE_UC_T2_SAMPLE, Boolean.valueOf(z));
        if (z5) {
            z2 = false;
        } else {
            z2 = false;
        }
        DynamicConstants.needLooperObserver = z2;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.LOOPER_OBSERVER_SAMPLE, Boolean.valueOf(z2));
        if (z5) {
            z3 = false;
        } else {
            z3 = false;
        }
        DynamicConstants.needBg2FgFillInProcedure = z3;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_BG_2_FG_FILL_IN_PROCEDURE, Boolean.valueOf(z3));
        if (z5) {
            z4 = false;
        } else {
            z4 = false;
        }
        DynamicConstants.needPagePss = z4;
        DataLoggerUtils.log(TAG, ApmConfigChangeHelper.NEED_PAGE_PSS, Boolean.valueOf(z4));
    }

    public static void load(Application application, HashMap<String, Object> map) {
        SharedPreferences sharedPreferences = application.getSharedPreferences(ProcedureStorage.DEFAULT_SAVE_DIR, 0);
        initApmAb(application, sharedPreferences, map);
        initSwitch(sharedPreferences, map);
        initSpecialSamplePage(sharedPreferences);
        initPagesSampleWhenOpen(sharedPreferences);
        initRealtimeTraceId(sharedPreferences);
    }
}
