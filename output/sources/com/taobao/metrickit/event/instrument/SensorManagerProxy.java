package com.taobao.metrickit.event.instrument;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.context.Switcher;
import com.taobao.metrickit.event.StickyEventSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SensorManagerProxy extends StickyEventSource {
    private static final String TAG = "MetricKit.SensorManager";
    public static SensorManagerProxy sProxy;

    public SensorManagerProxy(@NonNull Handler handler) {
        super(handler);
    }

    private static void dispatch(int i12, @NonNull Map<String, ?> map) {
        if (sProxy == null || !Switcher.isSwitchOn(Switcher.SWITCH_SENSOR_MANAGER_PROXY_EVENT)) {
            return;
        }
        sProxy.dispatchEvent(i12, map);
    }

    private static int getDelay(int i12) {
        if (i12 == 0) {
            return 0;
        }
        if (i12 == 1) {
            return 20000;
        }
        if (i12 == 2) {
            return 66667;
        }
        if (i12 != 3) {
            return i12;
        }
        return 200000;
    }

    @NonNull
    private static List<String> getSensorTypes(int i12) {
        ArrayList arrayList = new ArrayList();
        if ((i12 & 2) != 0) {
            arrayList.add("android.sensor.accelerometer");
        }
        if ((i12 & 8) != 0) {
            arrayList.add("android.sensor.magnetic_field");
        }
        if ((i12 & 128) != 0) {
            arrayList.add("android.sensor.orientation");
        }
        if ((i12 & 1) != 0) {
            arrayList.add("android.sensor.orientation");
        }
        if ((i12 & 4) != 0) {
            arrayList.add("android.sensor.temperature");
        }
        return arrayList;
    }

    private static String getStringType(Sensor sensor) {
        return sensor.getStringType();
    }

    public static void recordRegister(SensorEventListener sensorEventListener, Sensor sensor, int i12, Handler handler, int i13, int i14) {
        if (!Switcher.isSwitchOn(Switcher.SWITCH_SENSOR_MANAGER_PROXY_EVENT) || sensorEventListener == null) {
            return;
        }
        int delay = getDelay(i12);
        HashMap map = new HashMap();
        map.put("uniqueKey", Integer.toHexString(System.identityHashCode(sensorEventListener)));
        map.put("listener", sensorEventListener.getClass().getName());
        map.put("delayUs", Integer.valueOf(delay));
        map.put("sensorType", sensor == null ? null : getStringType(sensor));
        map.put("power", Float.valueOf(sensor == null ? -1.0f : sensor.getPower()));
        if (handler != null) {
            map.put("handler", handler.getClass().getName());
        }
        map.put("maxReportLatencyUs", Integer.valueOf(i13));
        map.put("startTime", Long.valueOf(SystemClock.uptimeMillis()));
        dispatch(21, map);
    }

    public static void recordUnregister(SensorEventListener sensorEventListener, Sensor sensor) {
        if (!Switcher.isSwitchOn(Switcher.SWITCH_SENSOR_MANAGER_PROXY_EVENT) || sensorEventListener == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("uniqueKey", Integer.toHexString(System.identityHashCode(sensorEventListener)));
        map.put("listener", sensorEventListener.getClass().getName());
        map.put("sensorType", sensor != null ? getStringType(sensor) : null);
        map.put("endTime", Long.valueOf(SystemClock.uptimeMillis()));
        dispatch(22, map);
    }

    public static boolean registerListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i12) {
        recordRegister(sensorEventListener, sensor, i12, null, 0, 0);
        return sensorManager.registerListener(sensorEventListener, sensor, i12);
    }

    public static void unregisterListener(SensorManager sensorManager, SensorEventListener sensorEventListener) {
        sensorManager.unregisterListener(sensorEventListener);
        recordUnregister(sensorEventListener, (Sensor) null);
    }

    @Override // com.taobao.metrickit.event.EventSource
    @NonNull
    public int[] dispatchTypes() {
        return new int[]{21, 22};
    }

    @Override // com.taobao.metrickit.event.EventSource
    @NonNull
    public String geTag() {
        return Switcher.SWITCH_SENSOR_MANAGER_PROXY_EVENT;
    }

    @Override // com.taobao.metrickit.event.StickyEventSource, com.taobao.metrickit.event.EventSource
    public void onStart(MetricContext metricContext) {
        super.onStart(metricContext);
        sProxy = this;
    }

    @Override // com.taobao.metrickit.event.StickyEventSource, com.taobao.metrickit.event.EventSource
    public void onStop() {
        super.onStop();
        sProxy = null;
    }

    public static boolean registerListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i12, Handler handler) {
        recordRegister(sensorEventListener, sensor, i12, handler, 0, 0);
        return sensorManager.registerListener(sensorEventListener, sensor, i12, handler);
    }

    public static void unregisterListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor) {
        sensorManager.unregisterListener(sensorEventListener, sensor);
        recordUnregister(sensorEventListener, sensor);
    }

    @RequiresApi(api = 19)
    public static boolean registerListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i12, int i13) {
        recordRegister(sensorEventListener, sensor, i12, null, i13, 0);
        return sensorManager.registerListener(sensorEventListener, sensor, i12, i13);
    }

    public static void unregisterListener(SensorManager sensorManager, SensorListener sensorListener) {
        sensorManager.unregisterListener(sensorListener);
        recordUnregister(sensorListener, CommonSearchBar.STROKE_ALPHA_OPAQUE);
    }

    @RequiresApi(api = 19)
    public static boolean registerListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i12, int i13, Handler handler) {
        recordRegister(sensorEventListener, sensor, i12, handler, i13, 0);
        return sensorManager.registerListener(sensorEventListener, sensor, i12, i13, handler);
    }

    public static void unregisterListener(SensorManager sensorManager, SensorListener sensorListener, int i12) {
        sensorManager.unregisterListener(sensorListener, i12);
        recordUnregister(sensorListener, i12);
    }

    public static void recordUnregister(SensorListener sensorListener, int i12) {
        if (!Switcher.isSwitchOn(Switcher.SWITCH_SENSOR_MANAGER_PROXY_EVENT) || sensorListener == null) {
            return;
        }
        for (String str : getSensorTypes(i12)) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(sensorListener)));
            map.put("listener", sensorListener.getClass().getName());
            map.put("sensorType", str);
            map.put("endTime", Long.valueOf(SystemClock.uptimeMillis()));
            dispatch(22, map);
        }
    }

    public static boolean registerListener(SensorManager sensorManager, SensorListener sensorListener, int i12) {
        recordRegister(sensorListener, i12, 3);
        return sensorManager.registerListener(sensorListener, i12);
    }

    public static boolean registerListener(SensorManager sensorManager, SensorListener sensorListener, int i12, int i13) {
        recordRegister(sensorListener, i12, i13);
        return sensorManager.registerListener(sensorListener, i12, i13);
    }

    public static void recordRegister(SensorListener sensorListener, int i12, int i13) {
        if (!Switcher.isSwitchOn(Switcher.SWITCH_SENSOR_MANAGER_PROXY_EVENT) || sensorListener == null) {
            return;
        }
        int delay = getDelay(i13);
        List<String> sensorTypes = getSensorTypes(i12);
        for (String str : sensorTypes) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(sensorListener)));
            map.put("listener", sensorListener.getClass().getName());
            map.put("delayUs", Integer.valueOf(delay));
            map.put("sensorType", str);
            map.put("maxReportLatencyUs", 0);
            map.put("startTime", Long.valueOf(SystemClock.uptimeMillis()));
            dispatch(21, map);
        }
        HashMap map2 = new HashMap();
        map2.put("uniqueKey", Integer.toHexString(System.identityHashCode(sensorListener)));
        map2.put("listener", sensorListener.getClass().getName());
        map2.put("delayUs", Integer.valueOf(delay));
        map2.put("sensorType", sensorTypes);
        dispatch(21, map2);
    }
}
