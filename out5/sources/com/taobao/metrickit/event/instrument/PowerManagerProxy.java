package com.taobao.metrickit.event.instrument;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.PowerManager;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.k;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.context.Switcher;
import com.taobao.metrickit.event.StickyEventSource;
import com.taobao.process.interaction.ipc.IpcMessageConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PowerManagerProxy extends StickyEventSource {
    private static final String TAG = "MetricKit.PowerManagerProxy";
    public static PowerManagerProxy sProxy;

    public PowerManagerProxy(@NonNull Handler handler) {
        super(handler);
    }

    @SuppressLint({"WakelockTimeout"})
    public static void acquire(PowerManager.WakeLock wakeLock) {
        onAcquire(wakeLock);
        wakeLock.acquire();
    }

    private static void dispatch(int i, @NonNull Map<String, ?> map) {
        if (sProxy == null || !Switcher.isSwitchOn(Switcher.SWITCH_POWER_MANAGER_PROXY_EVENT)) {
            return;
        }
        sProxy.dispatchEvent(i, map);
    }

    public static PowerManager.WakeLock newWakeLock(PowerManager powerManager, int i, String str) {
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(i, str);
        onNewWakeLock(wakeLockNewWakeLock, i, str);
        return wakeLockNewWakeLock;
    }

    public static void onAcquire(PowerManager.WakeLock wakeLock) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_POWER_MANAGER_PROXY_EVENT)) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(wakeLock)));
            map.put(IpcMessageConstants.EXTRA_START_TIME, Long.valueOf(SystemClock.uptimeMillis()));
            dispatch(19, map);
        }
    }

    public static void onNewWakeLock(PowerManager.WakeLock wakeLock, int i, String str) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_POWER_MANAGER_PROXY_EVENT)) {
            HashMap mapB = k.b("tag", str);
            mapB.put("uniqueKey", Integer.toHexString(System.identityHashCode(wakeLock)));
            mapB.put("levelAndFlags", Integer.valueOf(i));
            dispatch(18, mapB);
        }
    }

    public static void onRelease(PowerManager.WakeLock wakeLock) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_POWER_MANAGER_PROXY_EVENT)) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(wakeLock)));
            map.put("endTime", Long.valueOf(SystemClock.uptimeMillis()));
            dispatch(20, map);
        }
    }

    public static void release(PowerManager.WakeLock wakeLock) {
        onRelease(wakeLock);
        wakeLock.release();
    }

    @Override // com.taobao.metrickit.event.EventSource
    @NonNull
    public int[] dispatchTypes() {
        return new int[]{18, 19, 20};
    }

    @Override // com.taobao.metrickit.event.EventSource
    @NonNull
    public String geTag() {
        return Switcher.SWITCH_POWER_MANAGER_PROXY_EVENT;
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

    public static void acquire(PowerManager.WakeLock wakeLock, long j) {
        onAcquire(wakeLock, j);
        wakeLock.acquire(j);
    }

    @SuppressLint({"NewApi"})
    public static void release(PowerManager.WakeLock wakeLock, int i) {
        onRelease(wakeLock, i);
        wakeLock.release(i);
    }

    public static void onAcquire(PowerManager.WakeLock wakeLock, long j) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_POWER_MANAGER_PROXY_EVENT)) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(wakeLock)));
            map.put("timeout", Long.valueOf(j));
            map.put(IpcMessageConstants.EXTRA_START_TIME, Long.valueOf(SystemClock.uptimeMillis()));
            dispatch(19, map);
        }
    }

    public static void onRelease(PowerManager.WakeLock wakeLock, int i) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_POWER_MANAGER_PROXY_EVENT)) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(wakeLock)));
            map.put("flags", Integer.valueOf(i));
            map.put("endTime", Long.valueOf(SystemClock.uptimeMillis()));
            dispatch(20, map);
        }
    }
}
