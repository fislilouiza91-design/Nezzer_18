package com.taobao.metrickit.event.instrument;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.location.Criteria;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.context.Switcher;
import com.taobao.metrickit.event.EventSource;
import com.taobao.process.interaction.ipc.IpcMessageConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LocationManagerProxy extends EventSource {
    private static final String TAG = "MetricKit.LocationManagerProxy";
    private static LocationManagerProxy sProxy;

    public LocationManagerProxy(@NonNull Handler handler) {
        super(handler);
    }

    private static void dispatch(int i, @NonNull Map<String, ?> map) {
        if (sProxy == null || !Switcher.isSwitchOn(Switcher.SWITCH_LOCATION_MANAGER_PROXY_EVENT)) {
            return;
        }
        sProxy.dispatchEvent(i, map);
    }

    @SuppressLint({"MissingPermission"})
    public static void removeUpdates(LocationManager locationManager, LocationListener locationListener) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_LOCATION_MANAGER_PROXY_EVENT)) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(locationListener)));
            map.put("endTime", Long.valueOf(SystemClock.uptimeMillis()));
            map.put("listener", locationListener.getClass().getName());
            dispatch(30, map);
        }
        locationManager.removeUpdates(locationListener);
    }

    @SuppressLint({"MissingPermission"})
    public static void requestLocationUpdates(LocationManager locationManager, String str, long j, float f, LocationListener locationListener) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_LOCATION_MANAGER_PROXY_EVENT)) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(locationListener)));
            map.put(IpcMessageConstants.EXTRA_START_TIME, Long.valueOf(SystemClock.uptimeMillis()));
            map.put("provider", str);
            map.put("minTimeMs", Long.valueOf(j));
            map.put("minDistanceM", Float.valueOf(f));
            map.put("listener", locationListener.getClass().getName());
            dispatch(29, map);
        }
        locationManager.requestLocationUpdates(str, j, f, locationListener);
    }

    @Override // com.taobao.metrickit.event.EventSource
    @NonNull
    public int[] dispatchTypes() {
        return new int[]{29, 30};
    }

    @Override // com.taobao.metrickit.event.EventSource
    @NonNull
    public String geTag() {
        return Switcher.SWITCH_LOCATION_MANAGER_PROXY_EVENT;
    }

    @Override // com.taobao.metrickit.event.EventSource
    public void onStart(MetricContext metricContext) {
        sProxy = this;
    }

    @Override // com.taobao.metrickit.event.EventSource
    public void onStop() {
        sProxy = null;
    }

    public static void removeUpdates(LocationManager locationManager, PendingIntent pendingIntent) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_LOCATION_MANAGER_PROXY_EVENT)) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(pendingIntent)));
            map.put("endTime", Long.valueOf(SystemClock.uptimeMillis()));
            map.put("pendingIntent", pendingIntent.toString());
            dispatch(30, map);
        }
        locationManager.removeUpdates(pendingIntent);
    }

    @SuppressLint({"MissingPermission"})
    public static void requestLocationUpdates(LocationManager locationManager, String str, long j, float f, LocationListener locationListener, Looper looper) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_LOCATION_MANAGER_PROXY_EVENT)) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(locationListener)));
            map.put(IpcMessageConstants.EXTRA_START_TIME, Long.valueOf(SystemClock.uptimeMillis()));
            map.put("provider", str);
            map.put("minTimeMs", Long.valueOf(j));
            map.put("minDistanceM", Float.valueOf(f));
            map.put("listener", locationListener.getClass().getName());
            if (looper != null) {
                map.put("thread", looper.getThread().getName());
            }
            dispatch(29, map);
        }
        locationManager.requestLocationUpdates(str, j, f, locationListener, looper);
    }

    @SuppressLint({"MissingPermission", "NewApi"})
    public static void requestLocationUpdates(LocationManager locationManager, String str, long j, float f, Executor executor, LocationListener locationListener) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_LOCATION_MANAGER_PROXY_EVENT)) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(locationListener)));
            map.put(IpcMessageConstants.EXTRA_START_TIME, Long.valueOf(SystemClock.uptimeMillis()));
            map.put("provider", str);
            map.put("minTimeMs", Long.valueOf(j));
            map.put("minDistanceM", Float.valueOf(f));
            map.put("listener", locationListener.getClass().getName());
            if (executor != null) {
                map.put("thread", executor.getClass().getName());
            }
            dispatch(29, map);
        }
        locationManager.requestLocationUpdates(str, j, f, executor, locationListener);
    }

    @SuppressLint({"MissingPermission"})
    public static void requestLocationUpdates(LocationManager locationManager, long j, float f, Criteria criteria, LocationListener locationListener, Looper looper) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_LOCATION_MANAGER_PROXY_EVENT)) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(locationListener)));
            map.put(IpcMessageConstants.EXTRA_START_TIME, Long.valueOf(SystemClock.uptimeMillis()));
            map.put("minTimeMs", Long.valueOf(j));
            map.put("minDistanceM", Float.valueOf(f));
            map.put("criteria", criteria.toString());
            map.put("listener", locationListener.getClass().getName());
            if (looper != null) {
                map.put("thread", looper.getThread().getName());
            }
            dispatch(29, map);
        }
        locationManager.requestLocationUpdates(j, f, criteria, locationListener, looper);
    }

    @SuppressLint({"MissingPermission", "NewApi"})
    public static void requestLocationUpdates(LocationManager locationManager, long j, float f, Criteria criteria, Executor executor, LocationListener locationListener) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_LOCATION_MANAGER_PROXY_EVENT)) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(locationListener)));
            map.put(IpcMessageConstants.EXTRA_START_TIME, Long.valueOf(SystemClock.uptimeMillis()));
            map.put("minTimeMs", Long.valueOf(j));
            map.put("minDistanceM", Float.valueOf(f));
            map.put("criteria", criteria.toString());
            map.put("listener", locationListener.getClass().getName());
            if (executor != null) {
                map.put("thread", executor.getClass().getName());
            }
            dispatch(29, map);
        }
        locationManager.requestLocationUpdates(j, f, criteria, executor, locationListener);
    }

    @SuppressLint({"MissingPermission"})
    public static void requestLocationUpdates(LocationManager locationManager, String str, long j, float f, PendingIntent pendingIntent) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_LOCATION_MANAGER_PROXY_EVENT)) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(pendingIntent)));
            map.put(IpcMessageConstants.EXTRA_START_TIME, Long.valueOf(SystemClock.uptimeMillis()));
            map.put("provider", str);
            map.put("minTimeMs", Long.valueOf(j));
            map.put("minDistanceM", Float.valueOf(f));
            map.put("pendingIntent", pendingIntent.toString());
            dispatch(29, map);
        }
        locationManager.requestLocationUpdates(str, j, f, pendingIntent);
    }

    @SuppressLint({"MissingPermission"})
    public static void requestLocationUpdates(LocationManager locationManager, long j, float f, Criteria criteria, PendingIntent pendingIntent) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_LOCATION_MANAGER_PROXY_EVENT)) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(pendingIntent)));
            map.put(IpcMessageConstants.EXTRA_START_TIME, Long.valueOf(SystemClock.uptimeMillis()));
            map.put("minTimeMs", Long.valueOf(j));
            map.put("minDistanceM", Float.valueOf(f));
            map.put("criteria", criteria.toString());
            map.put("pendingIntent", pendingIntent.toString());
            dispatch(29, map);
        }
        locationManager.requestLocationUpdates(j, f, criteria, pendingIntent);
    }
}
