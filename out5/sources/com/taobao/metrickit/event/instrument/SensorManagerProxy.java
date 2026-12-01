package com.taobao.metrickit.event.instrument;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.context.Switcher;
import com.taobao.metrickit.event.StickyEventSource;
import com.taobao.process.interaction.ipc.IpcMessageConstants;
import com.taobao.tao.powermsg.common.Constant;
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

    private static void dispatch(int i, @NonNull Map<String, ?> map) {
        if (sProxy == null || !Switcher.isSwitchOn(Switcher.SWITCH_SENSOR_MANAGER_PROXY_EVENT)) {
            return;
        }
        sProxy.dispatchEvent(i, map);
    }

    private static int getDelay(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return Constant.SubscribeMode.MODE_NORMAL;
        }
        if (i == 2) {
            return 66667;
        }
        if (i != 3) {
            return i;
        }
        return 200000;
    }

    @NonNull
    private static List<String> getSensorTypes(int i) {
        ArrayList arrayList = new ArrayList();
        if ((i & 2) != 0) {
            arrayList.add("android.sensor.accelerometer");
        }
        if ((i & 8) != 0) {
            arrayList.add("android.sensor.magnetic_field");
        }
        if ((i & 128) != 0) {
            arrayList.add("android.sensor.orientation");
        }
        if ((i & 1) != 0) {
            arrayList.add("android.sensor.orientation");
        }
        if ((i & 4) != 0) {
            arrayList.add("android.sensor.temperature");
        }
        return arrayList;
    }

    private static String getStringType(Sensor sensor) {
        return sensor.getStringType();
    }

    public static void recordRegister(SensorEventListener sensorEventListener, Sensor sensor, int i, Handler handler, int i2, int i3) {
        if (!Switcher.isSwitchOn(Switcher.SWITCH_SENSOR_MANAGER_PROXY_EVENT) || sensorEventListener == null) {
            return;
        }
        int delay = getDelay(i);
        HashMap map = new HashMap();
        map.put("uniqueKey", Integer.toHexString(System.identityHashCode(sensorEventListener)));
        map.put("listener", sensorEventListener.getClass().getName());
        map.put("delayUs", Integer.valueOf(delay));
        map.put("sensorType", sensor == null ? null : getStringType(sensor));
        map.put("power", Float.valueOf(sensor == null ? -1.0f : sensor.getPower()));
        if (handler != null) {
            map.put("handler", handler.getClass().getName());
        }
        map.put("maxReportLatencyUs", Integer.valueOf(i2));
        map.put(IpcMessageConstants.EXTRA_START_TIME, Long.valueOf(SystemClock.uptimeMillis()));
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

    public static boolean registerListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i) {
        recordRegister(sensorEventListener, sensor, i, null, 0, 0);
        return sensorManager.registerListener(sensorEventListener, sensor, i);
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

    public static boolean registerListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i, Handler handler) {
        recordRegister(sensorEventListener, sensor, i, handler, 0, 0);
        return sensorManager.registerListener(sensorEventListener, sensor, i, handler);
    }

    public static void unregisterListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor) {
        sensorManager.unregisterListener(sensorEventListener, sensor);
        recordUnregister(sensorEventListener, sensor);
    }

    @RequiresApi(api = 19)
    public static boolean registerListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i, int i2) {
        recordRegister(sensorEventListener, sensor, i, null, i2, 0);
        return sensorManager.registerListener(sensorEventListener, sensor, i, i2);
    }

    public static void unregisterListener(SensorManager sensorManager, SensorListener sensorListener) {
        sensorManager.unregisterListener(sensorListener);
        recordUnregister(sensorListener, 255);
    }

    @RequiresApi(api = 19)
    public static boolean registerListener(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i, int i2, Handler handler) {
        recordRegister(sensorEventListener, sensor, i, handler, i2, 0);
        return sensorManager.registerListener(sensorEventListener, sensor, i, i2, handler);
    }

    public static void unregisterListener(SensorManager sensorManager, SensorListener sensorListener, int i) {
        sensorManager.unregisterListener(sensorListener, i);
        recordUnregister(sensorListener, i);
    }

    public static void recordUnregister(SensorListener sensorListener, int i) {
        if (!Switcher.isSwitchOn(Switcher.SWITCH_SENSOR_MANAGER_PROXY_EVENT) || sensorListener == null) {
            return;
        }
        for (String str : getSensorTypes(i)) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(sensorListener)));
            map.put("listener", sensorListener.getClass().getName());
            map.put("sensorType", str);
            map.put("endTime", Long.valueOf(SystemClock.uptimeMillis()));
            dispatch(22, map);
        }
    }

    public static boolean registerListener(SensorManager sensorManager, SensorListener sensorListener, int i) {
        recordRegister(sensorListener, i, 3);
        return sensorManager.registerListener(sensorListener, i);
    }

    public static boolean registerListener(SensorManager sensorManager, SensorListener sensorListener, int i, int i2) {
        recordRegister(sensorListener, i, i2);
        return sensorManager.registerListener(sensorListener, i, i2);
    }

    public static void recordRegister(SensorListener sensorListener, int i, int i2) {
        if (!Switcher.isSwitchOn(Switcher.SWITCH_SENSOR_MANAGER_PROXY_EVENT) || sensorListener == null) {
            return;
        }
        int delay = getDelay(i2);
        List<String> sensorTypes = getSensorTypes(i);
        for (String str : sensorTypes) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(sensorListener)));
            map.put("listener", sensorListener.getClass().getName());
            map.put("delayUs", Integer.valueOf(delay));
            map.put("sensorType", str);
            map.put("maxReportLatencyUs", 0);
            map.put(IpcMessageConstants.EXTRA_START_TIME, Long.valueOf(SystemClock.uptimeMillis()));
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
