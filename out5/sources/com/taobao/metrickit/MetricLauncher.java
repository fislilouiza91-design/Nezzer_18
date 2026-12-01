package com.taobao.metrickit;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.metrickit.collector.DefaultCollector;
import com.taobao.metrickit.collector.battery.BatteryCapacityCollector;
import com.taobao.metrickit.collector.blockstack.BlockStackCollector;
import com.taobao.metrickit.collector.cpu.CpuAbnormalCollector;
import com.taobao.metrickit.collector.cpu.CpuUsageCollector;
import com.taobao.metrickit.collector.memory.MemoryCollector;
import com.taobao.metrickit.collector.memory.leak.ReachabilityObjectCollector;
import com.taobao.metrickit.collector.time.AppTimeCollector;
import com.taobao.metrickit.collector.time.ApplicationExitCollector;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.context.MetricKitPlugin;
import com.taobao.metrickit.context.MetricThreadContext;
import com.taobao.metrickit.context.OuterCallbackDispatcher;
import com.taobao.metrickit.context.Switcher;
import com.taobao.metrickit.event.EventCenter;
import com.taobao.metrickit.model.FileDomainStorage;
import com.taobao.metrickit.model.Header;
import com.taobao.metrickit.model.IDomainStorage;
import com.taobao.metrickit.model.SpDomainStorage;
import com.taobao.metrickit.processor.MetricProcessor;
import com.taobao.metrickit.processor.MetricProcessorManager;
import com.taobao.metrickit.processor.battery.BatteryHardwareStatProcessor;
import com.taobao.metrickit.processor.battery.PowerConsumeProcessor;
import com.taobao.metrickit.processor.battery.PowerSaveModeProcessor;
import com.taobao.metrickit.processor.cpu.CpuAbnormalProcessor;
import com.taobao.metrickit.processor.cpu.CpuLoadProcessor;
import com.taobao.metrickit.processor.memory.LeakMetricProcessor;
import com.taobao.metrickit.processor.memory.MemoryMetricProcessor;
import com.taobao.metrickit.processor.stack.BlockStackProcessor;
import com.taobao.metrickit.processor.time.AppExitMetricProcessor;
import com.taobao.metrickit.processor.time.AppFgTimeMetricProcessor;
import com.taobao.metrickit.utils.CpuArchUtils;
import com.taobao.metrickit.utils.FileUtils;
import com.taobao.monitor.performance.common.ParseUtil;
import com.taobao.tao.log.TLog;
import java.io.File;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MetricLauncher {
    private static MetricContext createContext(Application application, Handler handler, HashMap<String, Object> map) {
        return new MetricContext.Builder().setApplication(application).setOuterCallbackScheduler(new OuterCallbackDispatcher()).setDefaultInnerHandler(handler).setEventCenter(EventCenter.getInstance()).setLauncherStartTime(map.get("launchStartTime")).build();
    }

    public static void init(Application application, HashMap<String, Object> map) {
        Handler handler = new Handler(MetricThreadContext.getInstance().getInnerThread().getLooper());
        Switcher.init(application);
        CpuArchUtils.init(application);
        handler.post(new a(0, map, application, handler));
    }

    private static void initJsBridge() {
        try {
            WVPluginManager.registerPlugin(MetricKitPlugin.NAME, MetricKitPlugin.class, false);
        } catch (Exception e) {
            TLog.loge("MetricKit", "请检查是否缺少WindVane依赖", e);
        }
    }

    private static void initLastProcessMetric(Application application, MetricContext metricContext, long j, int i) {
        File file = new File(FileDomainStorage.path(application) + FileDomainStorage.makeFileName(IDomainStorage.SIMPLE_DATE_FORMAT.format(new Date()), j));
        if (Build.VERSION.SDK_INT < 30 || !Switcher.isSwitchOn(Switcher.SWITCH_APP_EXIT_METRIC) || j == -1 || !file.exists()) {
            return;
        }
        MetricProcessorManager.getInstance().record(Switcher.SWITCH_APP_EXIT_METRIC, new AppExitMetricProcessor(metricContext, new FileDomainStorage(application, "applicationExitMetrics", j), new ApplicationExitCollector(application, i)));
    }

    private static void initMetric(Application application, MetricContext metricContext) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_APP_TIME_METRIC)) {
            MetricProcessorManager.getInstance().record(Switcher.SWITCH_APP_TIME_METRIC, new AppFgTimeMetricProcessor(metricContext, new SpDomainStorage(application, "applicationTimeMetrics"), new AppTimeCollector()));
        }
        if (Switcher.isSwitchOn(Switcher.SWITCH_MEMORY_METRIC)) {
            MetricProcessorManager.getInstance().record(Switcher.SWITCH_MEMORY_METRIC, (MetricProcessor<?, ?>) new MemoryMetricProcessor(metricContext, new SpDomainStorage(application, "memoryMetrics"), new SpDomainStorage(application, "gcMetrics"), new MemoryCollector(application)));
        }
        if (Switcher.isSwitchOn(Switcher.SWITCH_REACHABILITY_OBJECT_METRIC)) {
            ReachabilityObjectCollector reachabilityObjectCollector = new ReachabilityObjectCollector(metricContext.getDefaultInnerHandler());
            ReachabilityWatcher.getInstance().setReal(reachabilityObjectCollector);
            MetricProcessorManager.getInstance().record(Switcher.SWITCH_REACHABILITY_OBJECT_METRIC, new LeakMetricProcessor(metricContext, new SpDomainStorage(application, "gcMetrics"), reachabilityObjectCollector));
        }
        if (Switcher.isSwitchOn(Switcher.SWITCH_CPU_LOAD_METRIC)) {
            final CpuUsageCollector cpuUsageCollector = new CpuUsageCollector(application.getPackageName(), metricContext.getDefaultInnerHandler());
            CpuMonitor.setCpuMonitor(new IProperty<String, Integer, Void>() { // from class: com.taobao.metrickit.MetricLauncher.1
                @Override // com.taobao.metrickit.IProperty
                public Void onProperty(@NonNull String str, Integer num) {
                    cpuUsageCollector.addMonitorThread(str, num.intValue());
                    return null;
                }
            });
            MetricProcessorManager.getInstance().record(Switcher.SWITCH_CPU_LOAD_METRIC, (MetricProcessor<?, ?>) new CpuLoadProcessor(metricContext, new SpDomainStorage(application, "cpuMetrics"), cpuUsageCollector));
        }
        if (Switcher.isSwitchOn(Switcher.SWITCH_CPU_LOAD_ABNORMAL_METRIC)) {
            MetricProcessorManager.getInstance().record(Switcher.SWITCH_CPU_LOAD_ABNORMAL_METRIC, new CpuAbnormalProcessor(metricContext, new SpDomainStorage(application, "cpuMetrics"), new CpuAbnormalCollector(application, metricContext.getDefaultInnerHandler())));
        }
        if (Switcher.isSwitchOn(Switcher.SWITCH_BLOCK_STACK_METRIC)) {
            BlockStackCollector.setTriggerDuration(ParseUtil.parseLong(FileUtils.getStrFromFile("/data/local/tmp/.apm/.blockTriggerDuration"), BlockStackCollector.getTriggerDuration()));
            BlockStackCollector.setObserverDuration(ParseUtil.parseLong(FileUtils.getStrFromFile("/data/local/tmp/.apm/.blockObserverDuration"), BlockStackCollector.getObserverDuration()));
            MetricProcessorManager.getInstance().record(Switcher.SWITCH_BLOCK_STACK_METRIC, new BlockStackProcessor(metricContext, new BlockStackCollector(application, metricContext.getDefaultInnerHandler())));
        }
        if (Switcher.isSwitchOn(Switcher.SWITCH_POWER_CONSUME_METRIC)) {
            MetricProcessorManager.getInstance().record(Switcher.SWITCH_POWER_CONSUME_METRIC, (MetricProcessor<?, ?>) new PowerConsumeProcessor(metricContext, new SpDomainStorage(application, "batteryMetrics"), new BatteryCapacityCollector(application)));
        }
        if (Switcher.isSwitchOn(Switcher.SWITCH_BATTERY_HARDWARE_STAT_METRIC)) {
            MetricProcessorManager.getInstance().record(Switcher.SWITCH_BATTERY_HARDWARE_STAT_METRIC, new BatteryHardwareStatProcessor(metricContext, new SpDomainStorage(application, "batteryMetrics"), new DefaultCollector()));
        }
        if (Switcher.isSwitchOn(Switcher.SWITCH_POWER_SAVE_MODE_METRIC)) {
            MetricProcessorManager.getInstance().record(Switcher.SWITCH_POWER_SAVE_MODE_METRIC, new PowerSaveModeProcessor(metricContext, new SpDomainStorage(application, "metaData"), new DefaultCollector()));
        }
    }

    private static void initOuterEventManager() {
        MetricKitEventManager.setReal(new MetricKitEventManager.IEventManager() { // from class: com.taobao.metrickit.MetricLauncher.3
            @Override // com.taobao.metrickit.MetricKitEventManager.IEventManager
            public void addObserver(int i, MetricKitEventManager.IEventListener iEventListener) {
                EventCenter.getInstance().addObserver(i, iEventListener);
            }
        });
    }

    private static void initPropertyManager(Application application) {
        MetricKitPropertyManager.setPropertyManager(new IProperty<String, String, Void>(application) { // from class: com.taobao.metrickit.MetricLauncher.2
            final IDomainStorage metaStorage;
            final /* synthetic */ Application val$application;

            {
                this.val$application = application;
                this.metaStorage = new FileDomainStorage(application, "metaData", IDomainStorage.LAUNCH_SESSION);
            }

            @Override // com.taobao.metrickit.IProperty
            public Void onProperty(@NonNull String str, String str2) {
                this.metaStorage.getEditor().putString(str, str2).commit();
                return null;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$init$17(Application application, HashMap map, Handler handler) {
        long jCachedLaunchSession = SpDomainStorage.cachedLaunchSession(application);
        int iCachedPid = SpDomainStorage.cachedPid(application);
        Header.initHeader(map);
        initJsBridge();
        MetricContext metricContextCreateContext = createContext(application, handler, map);
        prepareWriteArea(application, jCachedLaunchSession);
        initMetric(application, metricContextCreateContext);
        initPropertyManager(application);
        initOuterEventManager();
        initLastProcessMetric(application, metricContextCreateContext, jCachedLaunchSession, iCachedPid);
        FlexaMetricLauncher.install(application);
        FlexaMetricLauncher.init(application, metricContextCreateContext, jCachedLaunchSession, iCachedPid);
        EventCenter.getInstance().startEventSource(metricContextCreateContext);
    }

    @SuppressLint({"ApplySharedPref"})
    private static void prepareWriteArea(Application application, long j) {
        FileDomainStorage fileDomainStorage;
        if (j != -1) {
            fileDomainStorage = new FileDomainStorage(application, FileDomainStorage.KEY_PATH_SAVE_TYPE, j);
            fileDomainStorage.getEditor().addAll(SpDomainStorage.getSharedPreferences(application).getAll()).commit();
        } else {
            fileDomainStorage = null;
        }
        SpDomainStorage.getSharedPreferences(application).edit().clear().commit();
        String str = TextUtils.equals(Switcher.getStringOrigin(Switcher.CONFIG_SP_AREA, "from"), "from") ? "to" : "from";
        Map<String, ?> all = application.getSharedPreferences(SpDomainStorage.SP_NAME_PREFIX.concat(str), 0).getAll();
        if (all != null && all.size() > 0) {
            application.getSharedPreferences(SpDomainStorage.SP_NAME_PREFIX.concat(str), 0).edit().clear().commit();
        }
        if (fileDomainStorage != null) {
            fileDomainStorage.getEditor().addAll(all).commit();
        }
    }
}
