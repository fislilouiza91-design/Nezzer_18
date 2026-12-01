package com.taobao.alivfsadapter.appmonitor;

import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.AppMonitorStatTable;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.taobao.alivfsadapter.AVFSSDKAppMonitor;
import com.taobao.alivfsadapter.MonitorCacheEvent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AVFSSDKAppMonitorImpl implements AVFSSDKAppMonitor {
    private static final String DIMENSION_CACHE = "Cache";
    private static final String DIMENSION_HIT_MEMORY = "HitMemory";
    private static final String DIMENSION_MEMORYCACHE = "MemoryCache";
    private static final String DIMENSION_MODULE = "Module";
    private static final String DIMENSION_OPERATION = "Operation";
    private static final String MEASURE_DISK_COST = "DiskCost";
    private static final String MODULE_NAME = "AliVfsSDK";
    private static final String MONITOR_POINT_MEMORY_HIT_RATE = "MemoryCacheHitRate";
    private static final String MONITOR_POINT_STAT_CACHE = "Cache";
    private static final String TAG = "AVFSSDKAppMonitorImpl";
    private final AppMonitorStatTable mStatTable;

    public AVFSSDKAppMonitorImpl() {
        AppMonitorStatTable appMonitorStatTable = new AppMonitorStatTable(MODULE_NAME, "Cache");
        this.mStatTable = appMonitorStatTable;
        MeasureSet measureSetCreate = MeasureSet.create();
        measureSetCreate.addMeasure(MEASURE_DISK_COST);
        DimensionSet dimensionSetCreate = DimensionSet.create();
        dimensionSetCreate.addDimension("Cache");
        dimensionSetCreate.addDimension(DIMENSION_MODULE);
        dimensionSetCreate.addDimension(DIMENSION_OPERATION);
        dimensionSetCreate.addDimension(DIMENSION_HIT_MEMORY);
        dimensionSetCreate.addDimension(DIMENSION_MEMORYCACHE);
        appMonitorStatTable.registerRowAndColumn(dimensionSetCreate, measureSetCreate, false);
    }

    public static String getCacheString(String str) {
        str.getClass();
        switch (str) {
            case "sql":
                return "SQLiteCache";
            case "file":
                return "FileCache";
            case "mmap":
                return "MmapCache";
            default:
                throw new IllegalArgumentException("Unknown URL: ".concat(str));
        }
    }

    public static String getMonitorPoint(String str, String str2) {
        return getCacheString(str) + getOperationString(str2);
    }

    public static String getOperationString(String str) {
        str.getClass();
        if (str.equals(MonitorCacheEvent.OPERATION_READ)) {
            return "Read";
        }
        if (str.equals(MonitorCacheEvent.OPERATION_WRITE)) {
            return "Write";
        }
        throw new IllegalArgumentException("Unknown URL: ".concat(str));
    }

    @Override // com.taobao.alivfsadapter.AVFSSDKAppMonitor
    public void hitMemoryCacheForModule(String str, boolean z) {
        if (z) {
            AppMonitor.Alarm.commitSuccess(MODULE_NAME, MONITOR_POINT_MEMORY_HIT_RATE, str);
        } else {
            AppMonitor.Alarm.commitFail(MODULE_NAME, MONITOR_POINT_MEMORY_HIT_RATE, str, (String) null, (String) null);
        }
    }

    @Override // com.taobao.alivfsadapter.AVFSSDKAppMonitor
    public void writeEvent(MonitorCacheEvent monitorCacheEvent) {
        try {
            String monitorPoint = getMonitorPoint(monitorCacheEvent.cache, monitorCacheEvent.operation);
            int i = monitorCacheEvent.errorCode;
            if (i != 0) {
                AppMonitor.Alarm.commitFail(MODULE_NAME, monitorPoint, monitorCacheEvent.moduleName, String.valueOf(i), monitorCacheEvent.errorMessage);
                return;
            }
            AppMonitor.Alarm.commitSuccess(MODULE_NAME, monitorPoint, monitorCacheEvent.moduleName);
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("Cache", monitorCacheEvent.cache);
            dimensionValueSetCreate.setValue(DIMENSION_MODULE, monitorCacheEvent.moduleName);
            dimensionValueSetCreate.setValue(DIMENSION_OPERATION, monitorCacheEvent.operation);
            dimensionValueSetCreate.setValue(DIMENSION_HIT_MEMORY, String.valueOf(monitorCacheEvent.hitMemory));
            dimensionValueSetCreate.setValue(DIMENSION_MEMORYCACHE, String.valueOf(monitorCacheEvent.memoryCache));
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue(MEASURE_DISK_COST, monitorCacheEvent.diskTime);
            this.mStatTable.update(dimensionValueSetCreate, measureValueSetCreate);
            AppMonitor.Stat.commit(MODULE_NAME, "Cache", dimensionValueSetCreate, measureValueSetCreate);
        } catch (Exception e) {
            e.getMessage();
        }
    }
}
