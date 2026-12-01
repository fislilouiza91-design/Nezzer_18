package com.taobao.metrickit.event.instrument;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.PowerManager;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.k;
import com.taobao.accs.common.Constants;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.context.Switcher;
import com.taobao.metrickit.event.StickyEventSource;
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

    private static void dispatch(int i12, @NonNull Map<String, ?> map) {
        if (sProxy == null || !Switcher.isSwitchOn(Switcher.SWITCH_POWER_MANAGER_PROXY_EVENT)) {
            return;
        }
        sProxy.dispatchEvent(i12, map);
    }

    public static PowerManager.WakeLock newWakeLock(PowerManager powerManager, int i12, String str) {
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(i12, str);
        onNewWakeLock(wakeLockNewWakeLock, i12, str);
        return wakeLockNewWakeLock;
    }

    public static void onAcquire(PowerManager.WakeLock wakeLock) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_POWER_MANAGER_PROXY_EVENT)) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(wakeLock)));
            map.put("startTime", Long.valueOf(SystemClock.uptimeMillis()));
            dispatch(19, map);
        }
    }

    public static void onNewWakeLock(PowerManager.WakeLock wakeLock, int i12, String str) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_POWER_MANAGER_PROXY_EVENT)) {
            HashMap mapB = k.b("tag", str);
            mapB.put("uniqueKey", Integer.toHexString(System.identityHashCode(wakeLock)));
            mapB.put("levelAndFlags", Integer.valueOf(i12));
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

    public static void acquire(PowerManager.WakeLock wakeLock, long j12) {
        onAcquire(wakeLock, j12);
        wakeLock.acquire(j12);
    }

    @SuppressLint({"NewApi"})
    public static void release(PowerManager.WakeLock wakeLock, int i12) {
        onRelease(wakeLock, i12);
        wakeLock.release(i12);
    }

    public static void onAcquire(PowerManager.WakeLock wakeLock, long j12) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_POWER_MANAGER_PROXY_EVENT)) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(wakeLock)));
            map.put("timeout", Long.valueOf(j12));
            map.put("startTime", Long.valueOf(SystemClock.uptimeMillis()));
            dispatch(19, map);
        }
    }

    public static void onRelease(PowerManager.WakeLock wakeLock, int i12) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_POWER_MANAGER_PROXY_EVENT)) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(wakeLock)));
            map.put(Constants.KEY_FLAGS, Integer.valueOf(i12));
            map.put("endTime", Long.valueOf(SystemClock.uptimeMillis()));
            dispatch(20, map);
        }
    }
}
