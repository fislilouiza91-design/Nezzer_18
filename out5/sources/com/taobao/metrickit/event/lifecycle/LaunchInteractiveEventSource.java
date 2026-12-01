package com.taobao.metrickit.event.lifecycle;

import android.os.Handler;
import androidx.annotation.NonNull;
import com.taobao.application.common.Apm;
import com.taobao.application.common.ApmManager;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.context.Switcher;
import com.taobao.metrickit.event.EventSource;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LaunchInteractiveEventSource extends EventSource implements Apm.OnAppLaunchListener {
    public static int COLD = 0;
    public static int HOT = 1;
    public static int LAUNCH_COMPLETED = 4;
    public static int LAUNCH_DRAW_START = 0;
    public static int LAUNCH_INTERACTIVE = 2;
    public static int LAUNCH_SKI_INTERACTIVE = 3;
    public static int LAUNCH_VISIBLE = 1;

    public LaunchInteractiveEventSource(@NonNull Handler handler) {
        super(handler);
    }

    @Override // com.taobao.metrickit.event.EventSource
    @NonNull
    public int[] dispatchTypes() {
        return new int[]{17};
    }

    @Override // com.taobao.metrickit.event.EventSource
    @NonNull
    public String geTag() {
        return Switcher.SWITCH_LAUNCH_INTERACTIVE_EVENT;
    }

    public void onLaunchChanged(int i, int i2) {
        if (i == 0 && i2 == 2) {
            HashMap map = new HashMap();
            map.put("status", Integer.valueOf(LAUNCH_INTERACTIVE));
            dispatchEvent(17, map);
        }
    }

    @Override // com.taobao.metrickit.event.EventSource
    public void onStart(MetricContext metricContext) {
        ApmManager.addAppLaunchListener(this);
    }

    @Override // com.taobao.metrickit.event.EventSource
    public void onStop() {
        ApmManager.addAppLaunchListener(this);
    }
}
