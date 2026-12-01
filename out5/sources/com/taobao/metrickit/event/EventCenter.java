package com.taobao.metrickit.event;

import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.metrickit.IdleLauncher;
import com.taobao.metrickit.MetricKitEventManager;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.context.MetricThreadContext;
import com.taobao.metrickit.context.Switcher;
import com.taobao.metrickit.event.bgfg.BgFgEventSource;
import com.taobao.metrickit.event.config.ConfigEventSource;
import com.taobao.metrickit.event.frame.ScrollEventSource;
import com.taobao.metrickit.event.instrument.AlarmManagerProxy;
import com.taobao.metrickit.event.instrument.BluetoothAdapterProxy;
import com.taobao.metrickit.event.instrument.BluetoothLeScannerProxy;
import com.taobao.metrickit.event.instrument.LocationManagerProxy;
import com.taobao.metrickit.event.instrument.PowerManagerProxy;
import com.taobao.metrickit.event.instrument.SensorManagerProxy;
import com.taobao.metrickit.event.lifecycle.LaunchInteractiveEventSource;
import com.taobao.metrickit.event.lifecycle.LifecycleEventSource;
import com.taobao.metrickit.event.system.PowerConnectEventSource;
import com.taobao.metrickit.event.system.PowerSaveModeEventSource;
import com.taobao.metrickit.event.system.SystemLowMemoryEventSource;
import com.taobao.metrickit.processor.cpu.CpuLoadProcessor;
import com.taobao.metrickit.processor.memory.MemoryMetricProcessor;
import com.taobao.metrickit.utils.CollectionUtils;
import com.taobao.tao.log.TLogConstant;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class EventCenter implements IEventListener {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int EVENT_ALARM_MANAGER_SET = 24;
    public static final int EVENT_ALARM_MANAGER_SET_REPEATING = 23;
    public static final int EVENT_APM_LAUNCH_COMPLETED = 6;
    public static final int EVENT_BG_2_FG = 0;
    public static final int EVENT_BLUETOOTH_ADAPTER_CANCEL_DISCOVERY = 26;
    public static final int EVENT_BLUETOOTH_ADAPTER_START_DISCOVERY = 25;
    public static final int EVENT_BLUETOOTH_ADAPTER_START_LE_SCAN = 27;
    public static final int EVENT_BLUETOOTH_ADAPTER_STOP_LE_SCAN = 28;
    public static final int EVENT_CONFIG_CHANGE = 3;
    public static final int EVENT_CPU_HIGH_LOAD = 80;
    public static final int EVENT_CPU_LOAD = 81;
    public static final int EVENT_DEFAULT = -1;
    public static final int EVENT_FG_2_BG = 1;
    public static final int EVENT_FIRST_FRAME = 7;
    public static final int EVENT_FOR_IN_BACKGROUND = 2;
    public static final int EVENT_HONOR_KILLED = 61;
    public static final int EVENT_HONOR_POWER_THERMAL_BASIC_ELEMENT = 40;
    public static final int EVENT_HONOR_POWER_THERMAL_CPU = 41;
    public static final int EVENT_HONOR_POWER_THERMAL_NETWORK = 42;
    public static final int EVENT_HONOR_PRESSURE_CPU = 50;
    public static final int EVENT_HONOR_PRESSURE_IO = 51;
    public static final int EVENT_HONOR_PRESSURE_MEMORY = 52;
    public static final int EVENT_HONOR_PRESSURE_TEMPERATURE = 53;
    public static final int EVENT_HONOR_PRESSURE_TEMPERATURE_RISE = 54;
    public static final int EVENT_HONOR_STABILITY_ANR = 59;
    public static final int EVENT_HONOR_STABILITY_TOMBSTONE = 60;
    public static final int EVENT_LAUNCHER_IDLE = 16;
    public static final int EVENT_LAUNCH_INTERACTIVE = 17;
    public static final int EVENT_LE_PROXY_START_SCAN = 31;
    public static final int EVENT_LE_PROXY_STOP_SCAN = 32;
    public static final int EVENT_LIFECYCLE = 4;
    public static final int EVENT_LOCATION_REMOVE_UPDATES = 30;
    public static final int EVENT_MEMORY_COLLECTED = 15;
    public static final int EVENT_METRICKIT_LAUNCH_FINISH = 8;
    public static final int EVENT_POWER_CONNECTED = 90;
    public static final int EVENT_POWER_DISCONNECTED = 91;
    public static final int EVENT_POWER_MANAGER_ACQUIRE = 19;
    public static final int EVENT_POWER_MANAGER_NEW_WAKE_LOCK = 18;
    public static final int EVENT_POWER_MANAGER_RELEASE = 20;
    public static final int EVENT_POWER_SAVE_MODE_OFF = 93;
    public static final int EVENT_POWER_SAVE_MODE_ON = 92;
    public static final int EVENT_REQUEST_LOCATION_UPDATES = 29;
    public static final int EVENT_SCROLL_END = 12;
    public static final int EVENT_SCROLL_FRAME_MONITOR_CANCEL = 10;
    public static final int EVENT_SCROLL_FRAME_START = 9;
    public static final int EVENT_SCROLL_START = 11;
    public static final int EVENT_SENSOR_MANAGER_REGISTER = 21;
    public static final int EVENT_SENSOR_MANAGER_UNREGISTER = 22;
    public static final int EVENT_SYSTEM_LOW_MEMORY = 13;
    public static final int EVENT_SYSTEM_TRIM_MEMORY = 14;
    private static final EventCenter INSTANCE = new EventCenter();
    private static final String[] whitelistListeners = {"com.taobao.monitor.impl.trace.MemoryDispatcher", "com.taobao.monitor.impl.data.savemode.SaveModeMonitor"};
    private final Map<Integer, EventSourceProxy> eventSourceMap;
    private final Object lock = new Object();
    private final Map<Integer, List<IEventListener>> uncreatedEventSourceListeners = new HashMap();

    @Target({ElementType.PARAMETER, ElementType.FIELD, ElementType.METHOD})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface EventType {
    }

    private EventCenter() {
        HashMap map = new HashMap();
        this.eventSourceMap = map;
        Handler handler = new Handler(MetricThreadContext.getInstance().getInnerThread().getLooper());
        map.put(3, new EventSourceProxy(3, new ConfigEventSource(handler)));
        addEventSourceReal(new LifecycleEventSource(handler));
        addEventSourceReal(new BgFgEventSource(handler));
        addEventSourceReal(new ScrollEventSource());
        addEventSourceReal(new SystemLowMemoryEventSource(handler));
        addEventSourceReal(new LaunchInteractiveEventSource(handler));
        addEventSourceReal(new AlarmManagerProxy(handler));
        addEventSourceReal(new PowerManagerProxy(handler));
        addEventSourceReal(new SensorManagerProxy(handler));
        addEventSourceReal(new BluetoothAdapterProxy(handler));
        addEventSourceReal(new LocationManagerProxy(handler));
        addEventSourceReal(new BluetoothLeScannerProxy(handler));
        addEventSourceReal(new PowerConnectEventSource(handler));
        addEventSourceReal(new PowerSaveModeEventSource(handler));
        addEventSourceReal(new OpenEventSource(new int[]{16}, (Class<?>) IdleLauncher.class, handler));
        addEventSourceReal(new OpenEventSource(new int[]{15}, (Class<?>) MemoryMetricProcessor.class, handler));
        addEventSourceReal(new OpenEventSource(new int[]{80, 81}, (Class<?>) CpuLoadProcessor.class, handler));
        addEventSourceReal(new OpenEventSource(new int[]{54}, "com.taobao.metrickit.honor.processor.pressure.TemperatureRiseProcessor", handler));
        of(3).addListener(this);
    }

    private void addEventSourceReal(@NonNull EventSource eventSource) {
        if (Switcher.isSwitchOn(eventSource.geTag())) {
            for (int i : eventSource.dispatchTypes()) {
                if (this.eventSourceMap.get(Integer.valueOf(i)) == null) {
                    this.eventSourceMap.put(Integer.valueOf(i), new EventSourceProxy(i, eventSource));
                }
            }
        }
    }

    public static String event2Str(int i) {
        if (i == -1) {
            return "EVENT_DEFAULT";
        }
        if (i == 0) {
            return "EVENT_BG_2_FG";
        }
        if (i == 1) {
            return "EVENT_FG_2_BG";
        }
        if (i == 2) {
            return "EVENT_FOR_IN_BACKGROUND";
        }
        if (i == 3) {
            return "EVENT_CONFIG_CHANGE";
        }
        if (i == 4) {
            return "EVENT_LIFECYCLE";
        }
        if (i == 80) {
            return "EVENT_CPU_HIGH_LOAD";
        }
        if (i == 81) {
            return "EVENT_CPU_LOAD";
        }
        switch (i) {
            case 6:
                return "EVENT_APM_LAUNCH_COMPLETED";
            case 7:
                return "EVENT_FIRST_FRAME";
            case 8:
                return "EVENT_METRICKIT_LAUNCH_FINISH";
            case 9:
                return "EVENT_SCROLL_FRAME_START";
            case 10:
                return "EVENT_SCROLL_FRAME_MONITOR_CANCEL";
            case 11:
                return "EVENT_SCROLL_START";
            case 12:
                return "EVENT_SCROLL_END";
            case 13:
                return "EVENT_SYSTEM_LOW_MEMORY";
            case 14:
                return "EVENT_SYSTEM_TRIM_MEMORY";
            case 15:
                return "EVENT_MEMORY_COLLECTED";
            case 16:
                return "EVENT_LAUNCHER_IDLE";
            case 17:
                return "EVENT_LAUNCH_INTERACTIVE";
            case 18:
                return "EVENT_POWER_MANAGER_NEW_WAKE_LOCK";
            case 19:
                return "EVENT_POWER_MANAGER_ACQUIRE";
            case 20:
                return "EVENT_POWER_MANAGER_RELEASE";
            case 21:
                return "EVENT_SENSOR_MANAGER_REGISTER";
            case 22:
                return "EVENT_SENSOR_MANAGER_REGISTER_MULTI";
            case 23:
                return "EVENT_ALARM_MANAGER_SET_REPEATING";
            case 24:
                return "EVENT_ALARM_MANAGER_SET";
            case 25:
                return "EVENT_BLUETOOTH_ADAPTER_START_DISCOVERY";
            case 26:
                return "EVENT_BLUETOOTH_ADAPTER_CANCEL_DISCOVERY";
            case 27:
                return "EVENT_BLUETOOTH_ADAPTER_START_LE_SCAN";
            case 28:
                return "EVENT_BLUETOOTH_ADAPTER_STOP_LE_SCAN";
            case 29:
                return "EVENT_REQUEST_LOCATION_UPDATES";
            case 30:
                return "EVENT_LOCATION_REMOVE_UPDATES";
            case 31:
                return "EVENT_LE_PROXY_START_SCAN";
            case 32:
                return "EVENT_LE_PROXY_STOP_SCAN";
            default:
                switch (i) {
                    case 40:
                        return "EVENT_HONOR_POWER_THERMAL";
                    case 41:
                        return "EVENT_HONOR_POWER_THERMAL_CPU";
                    case 42:
                        return "EVENT_HONOR_POWER_THERMAL_NETWORK";
                    default:
                        switch (i) {
                            case 50:
                                return "EVENT_HONOR_PRESSURE_CPU";
                            case 51:
                                return "EVENT_HONOR_PRESSURE_IO";
                            case 52:
                                return "EVENT_HONOR_PRESSURE_Memory";
                            case 53:
                                return "EVENT_HONOR_PRESSURE_TEMPERATURE";
                            case 54:
                                return "EVENT_HONOR_PRESSURE_TEMPERATURE_RISE";
                            default:
                                switch (i) {
                                    case EVENT_HONOR_STABILITY_ANR /* 59 */:
                                        return "EVENT_HONOR_STABILITY_ANR";
                                    case 60:
                                        return "EVENT_HONOR_STABILITY_TOMBSTONE";
                                    case EVENT_HONOR_KILLED /* 61 */:
                                        return "EVENT_HONOR_KILLED";
                                    default:
                                        switch (i) {
                                            case EVENT_POWER_CONNECTED /* 90 */:
                                                return "EVENT_POWER_CONNECTED";
                                            case EVENT_POWER_DISCONNECTED /* 91 */:
                                                return "EVENT_POWER_DISCONNECTED";
                                            case 92:
                                                return "EVENT_POWER_SAVE_MODE_ON";
                                            case 93:
                                                return "EVENT_POWER_SAVE_MODE_OFF";
                                            default:
                                                return "EVENT_ERROR_PARSE";
                                        }
                                }
                        }
                }
        }
    }

    public static EventCenter getInstance() {
        return INSTANCE;
    }

    public void addObserver(int i, final MetricKitEventManager.IEventListener iEventListener) {
        if (CollectionUtils.contains(whitelistListeners, iEventListener.getClass().getName())) {
            addObserver(i, new IEventListener() { // from class: com.taobao.metrickit.event.EventCenter.1
                @Override // com.taobao.metrickit.event.IEventListener
                public void onEvent(int i2, @NonNull Map<String, ?> map) {
                    iEventListener.onEvent(i2, map);
                }
            });
        }
    }

    @NonNull
    public EventSourceProxy of(int i) {
        EventSourceProxy eventSourceProxy = this.eventSourceMap.get(Integer.valueOf(i));
        return eventSourceProxy == null ? new EventSourceProxy(-1, new DefaultEventSource(new Handler(MetricThreadContext.getInstance().getInnerThread().getLooper()))) : eventSourceProxy;
    }

    @Override // com.taobao.metrickit.event.IEventListener
    public void onEvent(int i, @NonNull Map<String, ?> map) {
        Iterator it = new HashSet(this.eventSourceMap.values()).iterator();
        while (it.hasNext()) {
            EventSourceProxy eventSourceProxy = (EventSourceProxy) it.next();
            if (!(eventSourceProxy.getReal() instanceof ConfigEventSource) && TextUtils.equals(String.valueOf(map.get(eventSourceProxy.geTag())), TLogConstant.TLOG_MODULE_OFF)) {
                eventSourceProxy.onStop();
                it.remove();
            }
        }
    }

    public void removeObserver(int i, @NonNull IEventListener iEventListener) {
        of(i).removeListener(iEventListener);
    }

    public void startEventSource(MetricContext metricContext) {
        Iterator it = new HashSet(this.eventSourceMap.values()).iterator();
        while (it.hasNext()) {
            ((EventSourceProxy) it.next()).onStart(metricContext);
        }
    }

    public void stopEventSource(int i) {
        if (this.eventSourceMap.containsKey(Integer.valueOf(i))) {
            this.eventSourceMap.remove(Integer.valueOf(i)).onStop();
        }
    }

    public void addObserver(int i, @NonNull IEventListener iEventListener) {
        of(i).addListener(iEventListener);
    }

    public void removeObserver(@NonNull int[] iArr, @NonNull IEventListener iEventListener) {
        for (int i : iArr) {
            removeObserver(i, iEventListener);
        }
    }

    public void startEventSource(EventSource eventSource, MetricContext metricContext) {
        if (Switcher.isSwitchOn(eventSource.geTag())) {
            addEventSourceReal(eventSource);
            for (int i : eventSource.dispatchTypes()) {
                EventSourceProxy eventSourceProxy = this.eventSourceMap.get(Integer.valueOf(i));
                if (eventSourceProxy != null) {
                    eventSourceProxy.onStart(metricContext);
                }
            }
        }
    }

    @NonNull
    public OpenEventSource of(Object obj) {
        Class<?> legitimateFrom;
        for (EventSourceProxy eventSourceProxy : this.eventSourceMap.values()) {
            if ((eventSourceProxy.getReal() instanceof OpenEventSource) && (legitimateFrom = ((OpenEventSource) eventSourceProxy.getReal()).getLegitimateFrom()) != null && legitimateFrom.isInstance(obj)) {
                return (OpenEventSource) eventSourceProxy.getReal();
            }
        }
        return new OpenEventSource(new int[]{-1}, obj.getClass(), new Handler(MetricThreadContext.getInstance().getInnerThread().getLooper()));
    }

    public void addObserver(@NonNull int[] iArr, @NonNull IEventListener iEventListener) {
        for (int i : iArr) {
            addObserver(i, iEventListener);
        }
    }
}
