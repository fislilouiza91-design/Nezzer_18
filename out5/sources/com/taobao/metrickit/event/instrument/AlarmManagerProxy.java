package com.taobao.metrickit.event.instrument;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.context.Switcher;
import com.taobao.metrickit.event.StickyEventSource;
import com.taobao.process.interaction.ipc.IpcMessageConstants;
import gv.q;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AlarmManagerProxy extends StickyEventSource {
    private static final String TAG = "MetricKit.AlarmManagerProxy";
    private static AlarmManagerProxy sProxy;

    public AlarmManagerProxy(@NonNull Handler handler) {
        super(handler);
    }

    private static void dispatch(int i, @NonNull Map<String, ?> map) {
        if (sProxy == null || !Switcher.isSwitchOn(Switcher.SWITCH_ALARM_MANAGER_PROXY_EVENT)) {
            return;
        }
        sProxy.dispatchEvent(i, map);
    }

    private static long nowInThisType(int i) {
        if (i == 0 || i == 1) {
            return System.currentTimeMillis();
        }
        if (i == 2 || i == 3) {
            return SystemClock.elapsedRealtime();
        }
        return -1L;
    }

    public static void onSetRepeating(AlarmManager alarmManager, int i, long j, long j2, PendingIntent pendingIntent) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_ALARM_MANAGER_PROXY_EVENT)) {
            HashMap map = new HashMap();
            map.put("uniqueKey", Integer.toHexString(System.identityHashCode(pendingIntent)));
            map.put("type", Integer.valueOf(i));
            map.put("nowInThisType", Long.valueOf(nowInThisType(i)));
            map.put("triggerAtMillis", Long.valueOf(j));
            map.put("intervalMillis", Long.valueOf(j2));
            map.put(IpcMessageConstants.EXTRA_START_TIME, Long.valueOf(SystemClock.uptimeMillis()));
            map.put("operation", pendingIntent.toString());
            map.put("method", "setRepeating");
            dispatch(23, map);
        }
    }

    public static void set(AlarmManager alarmManager, int i, long j, PendingIntent pendingIntent) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_ALARM_MANAGER_PROXY_EVENT) && i == 0) {
            HashMap map = new HashMap();
            map.put("uniqueKey", String.valueOf(SystemClock.uptimeMillis()));
            map.put("type", Integer.valueOf(i));
            map.put("nowInThisType", Long.valueOf(nowInThisType(i)));
            map.put("triggerAtMillis", Long.valueOf(j));
            map.put(IpcMessageConstants.EXTRA_START_TIME, Long.valueOf(SystemClock.uptimeMillis()));
            map.put("operation", pendingIntent.toString());
            map.put("method", "set_PendingIntent");
            dispatch(23, map);
        }
        alarmManager.set(i, j, pendingIntent);
    }

    public static void setRepeating(AlarmManager alarmManager, int i, long j, long j2, PendingIntent pendingIntent) {
        onSetRepeating(alarmManager, i, j, j2, pendingIntent);
        alarmManager.setRepeating(i, j, j2, pendingIntent);
    }

    @Override // com.taobao.metrickit.event.EventSource
    @NonNull
    public int[] dispatchTypes() {
        return new int[]{23, 24};
    }

    @Override // com.taobao.metrickit.event.EventSource
    @NonNull
    public String geTag() {
        return Switcher.SWITCH_ALARM_MANAGER_PROXY_EVENT;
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

    @SuppressLint({"NewApi"})
    public static void set(AlarmManager alarmManager, int i, long j, String str, AlarmManager.OnAlarmListener onAlarmListener, Handler handler) {
        if (Switcher.isSwitchOn(Switcher.SWITCH_ALARM_MANAGER_PROXY_EVENT) && i == 0) {
            HashMap map = new HashMap();
            map.put("uniqueKey", String.valueOf(SystemClock.uptimeMillis()));
            map.put("type", Integer.valueOf(i));
            map.put("nowInThisType", Long.valueOf(nowInThisType(i)));
            map.put("triggerAtMillis", Long.valueOf(j));
            map.put(IpcMessageConstants.EXTRA_START_TIME, Long.valueOf(SystemClock.uptimeMillis()));
            map.put("tag", str);
            map.put("listener", onAlarmListener.getClass().getName());
            map.put("targetHandler", handler.getClass().getName());
            map.put("method", "set_OnAlarmListener");
            dispatch(23, map);
        }
        q.b(alarmManager, i, j, str, onAlarmListener, handler);
    }
}
