package com.taobao.metrickit.event.bgfg;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.taobao.application.common.ApmManager;
import com.taobao.application.common.IApmEventListener;
import com.taobao.application.common.IAppPreferences;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.context.Switcher;
import com.taobao.metrickit.event.EventSource;
import com.taobao.tao.log.TLog;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BgFgEventSource extends EventSource implements IApmEventListener {
    public static final String PARAM_TIME = "time";
    private static final String TAG = "MetricKit.BgFgEventSource";
    private MetricContext metricContext;

    public BgFgEventSource(@NonNull Handler handler) {
        super(handler);
    }

    private void dispatchWitchTime(int i) {
        HashMap map = new HashMap();
        map.put("time", Long.valueOf(SystemClock.uptimeMillis()));
        dispatchEvent(i, map);
    }

    @Override // com.taobao.metrickit.event.EventSource
    @NonNull
    public int[] dispatchTypes() {
        return new int[]{1, 0, 2};
    }

    @Override // com.taobao.metrickit.event.EventSource
    @NonNull
    public String geTag() {
        return Switcher.SWITCH_BG_FG_EVENT;
    }

    public void onEvent(int i) {
        if (i == 1) {
            dispatchWitchTime(1);
            MetricContext metricContext = this.metricContext;
            if (metricContext != null) {
                metricContext.updateCurrPage(null);
            }
        }
        if (i == 2) {
            dispatchWitchTime(0);
        }
        if (i == 50) {
            dispatchWitchTime(2);
        }
    }

    @Override // com.taobao.metrickit.event.EventSource
    public void onStart(MetricContext metricContext) {
        this.metricContext = metricContext;
        ApmManager.addApmEventListener(this);
        Looper asyncLooper = ApmManager.getAsyncLooper();
        if (asyncLooper == null) {
            return;
        }
        new Handler(asyncLooper).post(new Runnable() { // from class: com.taobao.metrickit.event.bgfg.BgFgEventSource.1
            @Override // java.lang.Runnable
            public void run() {
                IAppPreferences appPreferences = ApmManager.getAppPreferences();
                if (!appPreferences.containsKey("isInBackground") || appPreferences.getBoolean("isInBackground", false)) {
                    return;
                }
                BgFgEventSource.this.onEvent(2);
                TLog.loge(BgFgEventSource.TAG, "lifecycle miss.");
            }
        });
    }

    @Override // com.taobao.metrickit.event.EventSource
    public void onStop() {
        ApmManager.removeApmEventListener(this);
    }
}
