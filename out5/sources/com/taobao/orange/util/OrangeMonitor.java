package com.taobao.orange.util;

import android.text.TextUtils;
import anet.channel.g;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.Measure;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.OConstant;
import com.ut.mini.UTAnalytics;
import com.ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.ut.mini.internal.UTOriginalCustomHitBuilder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OrangeMonitor {
    public static final String TAG = "OrangeMonitor";
    public static int customEventId = 19997;
    public static boolean mAppMonitorValid = true;
    public static boolean mPerformanceInfoRecordDone = false;
    private static CustomFailMonitor sCustomFailMonitor;

    public interface CustomFailMonitor {
        void commitFail(String str, Map<String, String> map);
    }

    public static void commitBindServiceMonitor(String str, double d) {
        if (mAppMonitorValid && !TextUtils.isEmpty(str)) {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            try {
                dimensionValueSetCreate.setValue("process", AndroidUtil.currentProcess);
                dimensionValueSetCreate.setValue(OConstant.DIMEN_CONFIG_BG, String.valueOf(g.m()));
            } catch (Throwable th) {
                OLog.e(TAG, "commitConfigLoadMonitor", th, new Object[0]);
            }
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("bindServiceTime", d);
            commitStat(OConstant.MONITOR_MODULE, str, dimensionValueSetCreate, measureValueSetCreate);
        }
    }

    public static void commitBootPerformanceInfo(OrangeMonitorData orangeMonitorData) {
        if (mAppMonitorValid) {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("bootType", orangeMonitorData.performance.bootType ? "1" : "0");
            dimensionValueSetCreate.setValue("downgradeType", String.valueOf(orangeMonitorData.performance.downgradeType));
            dimensionValueSetCreate.setValue("monitorType", String.valueOf(orangeMonitorData.performance.monitorType));
            dimensionValueSetCreate.setValue("process", AndroidUtil.currentProcess);
            dimensionValueSetCreate.setValue("processIsolated", GlobalOrange.processIsolated ? "1" : "0");
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("requestCount", orangeMonitorData.performance.requestCount);
            measureValueSetCreate.setValue("persistCount", orangeMonitorData.performance.persistCount);
            measureValueSetCreate.setValue("restoreCount", orangeMonitorData.performance.restoreCount);
            measureValueSetCreate.setValue("persistTime", orangeMonitorData.performance.persistTime);
            measureValueSetCreate.setValue("restoreTime", orangeMonitorData.performance.restoreTime);
            measureValueSetCreate.setValue("ioTime", orangeMonitorData.performance.ioTime);
            commitStat(OConstant.MONITOR_MODULE, OConstant.POINT_BOOT_PERF, dimensionValueSetCreate, measureValueSetCreate);
            OLog.d(TAG, "commit boot stat", orangeMonitorData.performance.toString());
        }
    }

    public static void commitChannelConfigMonitor(String str, String str2) {
        if (!mAppMonitorValid || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
        dimensionValueSetCreate.setValue(OConstant.DIMEN_CONFIG_NAME, str2);
        dimensionValueSetCreate.setValue("process", AndroidUtil.currentProcess);
        commitStat(OConstant.MONITOR_MODULE, str, dimensionValueSetCreate, MeasureValueSet.create());
    }

    public static void commitConfigLoadMonitor(String str, String str2, String str3, int i) {
        if (!mAppMonitorValid || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
        dimensionValueSetCreate.setValue(OConstant.DIMEN_CONFIG_NAME, str2);
        dimensionValueSetCreate.setValue("process", AndroidUtil.currentProcess);
        dimensionValueSetCreate.setValue(OConstant.DIMEN_CONFIG_LOAD_STATUS, str3);
        dimensionValueSetCreate.setValue(OConstant.DIMEN_CONFIG_HTTP_STATUS, String.valueOf(i));
        try {
            dimensionValueSetCreate.setValue(OConstant.DIMEN_CONFIG_BG, String.valueOf(g.m()));
        } catch (Throwable th) {
            OLog.e(TAG, "commitConfigLoadMonitor", th, new Object[0]);
        }
        commitStat(OConstant.MONITOR_MODULE, str, dimensionValueSetCreate, MeasureValueSet.create());
    }

    public static void commitConfigMonitor(String str, String str2, String str3) {
        commitConfigMonitor(str, str2, str3, null);
    }

    public static void commitCount(String str, String str2, String str3, double d) {
        if (mAppMonitorValid) {
            AppMonitor.Counter.commit(str, str2, str3, d);
        }
    }

    public static void commitCustomFail(String str, Map<String, String> map) {
        CustomFailMonitor customFailMonitor = sCustomFailMonitor;
        if (customFailMonitor != null) {
            customFailMonitor.commitFail(str, map);
        }
    }

    public static void commitFail(String str, String str2, String str3, String str4, String str5) {
        if (mAppMonitorValid) {
            AppMonitor.Alarm.commitFail(str, str2, str3, str4, str5);
        }
    }

    public static void commitFileStatMonitor(String str, boolean z, boolean z2, int i, double d) {
        if (mAppMonitorValid) {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue(OConstant.DIMEN_CONFIG_NAME, str);
            dimensionValueSetCreate.setValue("success", z ? "1" : "0");
            dimensionValueSetCreate.setValue(OConstant.DIMEN_FILE_LOCK, z2 ? "1" : "0");
            dimensionValueSetCreate.setValue("process", AndroidUtil.currentProcess);
            dimensionValueSetCreate.setValue("processIsolated", GlobalOrange.processIsolated ? "1" : "0");
            dimensionValueSetCreate.setValue("type", String.valueOf(i));
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue(OConstant.MEASURE_FILE_COST_TIME, d);
            commitStat(OConstant.MONITOR_MODULE, OConstant.POINT_FILE_STAT, dimensionValueSetCreate, measureValueSetCreate);
        }
    }

    public static void commitIndexUpdateMonitor(String str, String str2, String str3) {
        if (mAppMonitorValid) {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue(OConstant.DIMEN_INDEX_UPDATE_APP_INDEX_VERSION, str);
            dimensionValueSetCreate.setValue(OConstant.DIMEN_INDEX_UPDATE_BASE_VERSION, str2);
            dimensionValueSetCreate.setValue("indexDiff", String.valueOf(GlobalOrange.indexDiff));
            dimensionValueSetCreate.setValue(OConstant.DIMEN_INDEX_UPDATE_RESPONSE_HEADER, str3);
            dimensionValueSetCreate.setValue("process", AndroidUtil.currentProcess);
            dimensionValueSetCreate.setValue("processIsolated", GlobalOrange.processIsolated ? "1" : "0");
            dimensionValueSetCreate.setValue(OConstant.DIMEN_COMMIT_TIME, String.valueOf(System.currentTimeMillis()));
            commitStat(OConstant.MONITOR_MODULE, OConstant.POINT_DIFF_INDEX_UPDATE, dimensionValueSetCreate, MeasureValueSet.create());
            try {
                HashMap map = new HashMap();
                map.put(OConstant.DIMEN_INDEX_UPDATE_APP_INDEX_VERSION, str);
                map.put(OConstant.DIMEN_INDEX_UPDATE_BASE_VERSION, str2);
                map.put("indexDiff", String.valueOf(GlobalOrange.indexDiff));
                map.put(OConstant.DIMEN_INDEX_UPDATE_RESPONSE_HEADER, str3);
                map.put("process", AndroidUtil.currentProcess);
                map.put(OConstant.DIMEN_COMMIT_TIME, String.valueOf(System.currentTimeMillis()));
                UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder("Orange_UT", customEventId, OConstant.POINT_DIFF_INDEX_UPDATE, UTDataCollectorNodeColumn.ARG2, UTDataCollectorNodeColumn.ARG3, map).build());
            } catch (Exception unused) {
            }
        }
    }

    public static void commitStat(String str, String str2, DimensionValueSet dimensionValueSet, MeasureValueSet measureValueSet) {
        if (mAppMonitorValid) {
            AppMonitor.Stat.commit(str, str2, dimensionValueSet, measureValueSet);
        }
    }

    public static void commitSuccess(String str, String str2, String str3) {
        if (mAppMonitorValid) {
            AppMonitor.Alarm.commitSuccess(str, str2, str3);
        }
    }

    private static Measure createMeasureWithRange(String str, double d) {
        Measure measure = new Measure(str);
        measure.setRange(Double.valueOf(0.0d), Double.valueOf(d));
        return measure;
    }

    public static void init() {
        if (mAppMonitorValid) {
            DimensionSet dimensionSetCreate = DimensionSet.create();
            dimensionSetCreate.addDimension("bootType");
            dimensionSetCreate.addDimension("downgradeType");
            dimensionSetCreate.addDimension("monitorType");
            dimensionSetCreate.addDimension("process");
            dimensionSetCreate.addDimension("processIsolated");
            MeasureSet measureSetCreate = MeasureSet.create();
            measureSetCreate.addMeasure(createMeasureWithRange("requestCount", 10000.0d));
            measureSetCreate.addMeasure(createMeasureWithRange("persistCount", 10000.0d));
            measureSetCreate.addMeasure(createMeasureWithRange("restoreCount", 10000.0d));
            measureSetCreate.addMeasure(createMeasureWithRange("persistTime", 1000000.0d));
            measureSetCreate.addMeasure(createMeasureWithRange("restoreTime", 1000000.0d));
            measureSetCreate.addMeasure(createMeasureWithRange("ioTime", 1000000.0d));
            register(OConstant.MONITOR_MODULE, OConstant.POINT_BOOT_PERF, measureSetCreate, dimensionSetCreate, false);
            DimensionSet dimensionSetCreate2 = DimensionSet.create();
            dimensionSetCreate2.addDimension(OConstant.DIMEN_CONFIG_NAME);
            dimensionSetCreate2.addDimension("configVersion");
            dimensionSetCreate2.addDimension(OConstant.DIMEN_CONFIG_CHANGE_VERSION);
            dimensionSetCreate2.addDimension(OConstant.DIMEN_CONFIG_ENABLE_CHANGE_VERSION);
            dimensionSetCreate2.addDimension("process");
            dimensionSetCreate2.addDimension("processIsolated");
            dimensionSetCreate2.addDimension(OConstant.DIMEN_CONFIG_KEY);
            MeasureSet measureSetCreate2 = MeasureSet.create();
            register(OConstant.MONITOR_MODULE, OConstant.POINT_CONFIG_USE_DETAIL, measureSetCreate2, dimensionSetCreate2, false);
            dimensionSetCreate2.addDimension(OConstant.DIMEN_COMMIT_TIME);
            register(OConstant.MONITOR_MODULE, OConstant.POINT_CONFIG_UPDATE, measureSetCreate2, dimensionSetCreate2, false);
            register(OConstant.MONITOR_MODULE, OConstant.POINT_CONFIG_USE, measureSetCreate2, dimensionSetCreate2, false);
            DimensionSet dimensionSetCreate3 = DimensionSet.create();
            dimensionSetCreate3.addDimension(OConstant.DIMEN_INDEX_UPDATE_APP_INDEX_VERSION);
            dimensionSetCreate3.addDimension(OConstant.DIMEN_INDEX_UPDATE_BASE_VERSION);
            dimensionSetCreate3.addDimension("indexDiff");
            dimensionSetCreate3.addDimension(OConstant.DIMEN_INDEX_UPDATE_RESPONSE_HEADER);
            dimensionSetCreate3.addDimension("process");
            dimensionSetCreate3.addDimension("processIsolated");
            dimensionSetCreate3.addDimension(OConstant.DIMEN_COMMIT_TIME);
            register(OConstant.MONITOR_MODULE, OConstant.POINT_DIFF_INDEX_UPDATE, measureSetCreate2, dimensionSetCreate3, false);
            DimensionSet dimensionSetCreate4 = DimensionSet.create();
            dimensionSetCreate4.addDimension(OConstant.DIMEN_CONFIG_NAME);
            dimensionSetCreate4.addDimension("success");
            dimensionSetCreate4.addDimension(OConstant.DIMEN_FILE_LOCK);
            dimensionSetCreate4.addDimension("process");
            dimensionSetCreate4.addDimension("processIsolated");
            dimensionSetCreate4.addDimension("type");
            MeasureSet measureSetCreate3 = MeasureSet.create();
            measureSetCreate3.addMeasure(OConstant.MEASURE_FILE_COST_TIME);
            register(OConstant.MONITOR_MODULE, OConstant.POINT_FILE_STAT, measureSetCreate3, dimensionSetCreate4, false);
            DimensionSet dimensionSetCreate5 = DimensionSet.create();
            dimensionSetCreate5.addDimension(OConstant.DIMEN_CONFIG_NAME);
            dimensionSetCreate5.addDimension("process");
            dimensionSetCreate5.addDimension(OConstant.DIMEN_CONFIG_LOAD_STATUS);
            dimensionSetCreate5.addDimension(OConstant.DIMEN_CONFIG_HTTP_STATUS);
            dimensionSetCreate5.addDimension(OConstant.DIMEN_CONFIG_BG);
            register(OConstant.MONITOR_MODULE, OConstant.POINT_CONFIG_LOAD, measureSetCreate2, dimensionSetCreate5, false);
            DimensionSet dimensionSetCreate6 = DimensionSet.create();
            dimensionSetCreate6.addDimension("process");
            dimensionSetCreate6.addDimension(OConstant.DIMEN_CONFIG_BG);
            MeasureSet measureSetCreate4 = MeasureSet.create();
            measureSetCreate4.addMeasure("bindServiceTime");
            register(OConstant.MONITOR_MODULE, OConstant.POINT_CONFIG_BIND_SERVICE_TIME, measureSetCreate4, dimensionSetCreate6, false);
            DimensionSet dimensionSetCreate7 = DimensionSet.create();
            dimensionSetCreate7.addDimension("process");
            dimensionSetCreate7.addDimension(OConstant.DIMEN_CONFIG_NAME);
            register(OConstant.MONITOR_MODULE, OConstant.POINT_CHANNEL_CONFIG_USE, MeasureSet.create(), dimensionSetCreate7, false);
        }
    }

    public static void register(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z) {
        if (mAppMonitorValid) {
            AppMonitor.register(str, str2, measureSet, dimensionSet, z);
        }
    }

    public static void setCustomFailMonitor(CustomFailMonitor customFailMonitor) {
        sCustomFailMonitor = customFailMonitor;
    }

    public static void commitConfigMonitor(String str, String str2, String str3, String str4) {
        commitConfigMonitor(str, str2, str3, str4, null);
    }

    public static void commitConfigMonitor(String str, String str2, String str3, String str4, String str5) {
        if (mAppMonitorValid) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
                dimensionValueSetCreate.setValue(OConstant.DIMEN_CONFIG_NAME, str2);
                dimensionValueSetCreate.setValue("configVersion", str3);
                if (!TextUtils.isEmpty(str4)) {
                    dimensionValueSetCreate.setValue(OConstant.DIMEN_CONFIG_CHANGE_VERSION, str4);
                }
                if (!TextUtils.isEmpty(str5)) {
                    dimensionValueSetCreate.setValue(OConstant.DIMEN_CONFIG_KEY, str5);
                }
                dimensionValueSetCreate.setValue(OConstant.DIMEN_CONFIG_ENABLE_CHANGE_VERSION, "1");
                dimensionValueSetCreate.setValue("process", AndroidUtil.currentProcess);
                dimensionValueSetCreate.setValue("processIsolated", GlobalOrange.processIsolated ? "1" : "0");
                if (str.equals(OConstant.POINT_CONFIG_UPDATE) || str.equals(OConstant.POINT_CONFIG_USE)) {
                    dimensionValueSetCreate.setValue(OConstant.DIMEN_COMMIT_TIME, String.valueOf(System.currentTimeMillis()));
                    try {
                        HashMap map = new HashMap();
                        map.put(OConstant.DIMEN_CONFIG_NAME, str2);
                        map.put("configVersion", str3);
                        if (!TextUtils.isEmpty(str4)) {
                            map.put(OConstant.DIMEN_CONFIG_CHANGE_VERSION, str4);
                        }
                        if (!TextUtils.isEmpty(str5)) {
                            map.put(OConstant.DIMEN_CONFIG_KEY, str5);
                        }
                        map.put(OConstant.DIMEN_CONFIG_ENABLE_CHANGE_VERSION, "1");
                        map.put("process", AndroidUtil.currentProcess);
                        map.put(OConstant.DIMEN_COMMIT_TIME, String.valueOf(System.currentTimeMillis()));
                        UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder("Orange_UT", customEventId, str, UTDataCollectorNodeColumn.ARG2, UTDataCollectorNodeColumn.ARG3, map).build());
                    } catch (Exception unused) {
                    }
                }
                commitStat(OConstant.MONITOR_MODULE, str, dimensionValueSetCreate, MeasureValueSet.create());
                return;
            }
            OLog.e(TAG, "commit error because data empty!", new Object[0]);
        }
    }
}
