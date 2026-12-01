package com.taobao.metrickit.event.config;

import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.aliexpress.framework.pojo.b;
import com.aliexpress.sky.user.manager.q;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.context.Switcher;
import com.taobao.metrickit.event.EventSource;
import com.taobao.monitor.performance.common.ParseUtil;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.log.TLog;
import com.taobao.tao.log.TLogConstant;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ConfigEventSource extends EventSource {
    private static final String NAMESPACE = "metrickit";
    private static final String TAG = "ConfigEventSource";
    private final float computeRandomSample;

    public ConfigEventSource(@NonNull Handler handler) {
        super(handler);
        this.computeRandomSample = new Random(System.currentTimeMillis()).nextFloat();
    }

    private Boolean isHitSample(String str, Map<String, String> map) {
        float f = ParseUtil.parseFloat(map.get(str), -1.0f);
        if (f == -1.0f) {
            return null;
        }
        return Boolean.valueOf(this.computeRandomSample < f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStart$16(String str, Map map) {
        Map<String, String> configs = OrangeConfig.getInstance().getConfigs(NAMESPACE);
        if (configs == null) {
            return;
        }
        dispatchEvent(3, configs);
        defaultInnerHandler().post(new q(this, configs, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: saveConfig, reason: merged with bridge method [inline-methods] */
    public void lambda$null$15(@NonNull Map<String, String> map) {
        try {
            TLog.loge(TAG, new JSONObject(map).toString());
        } catch (NullPointerException e) {
            TLog.loge(TAG, e.toString());
        }
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        map2.put(Switcher.SWITCH_UPLOAD, isHitSample("upload_sample", map));
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                if ("on".equals(entry.getValue())) {
                    map2.put(entry.getKey(), Boolean.TRUE);
                    TLog.loge(TAG, entry.getKey() + "=true");
                }
                if (TLogConstant.TLOG_MODULE_OFF.equals(entry.getValue())) {
                    map2.put(entry.getKey(), Boolean.FALSE);
                    TLog.loge(TAG, entry.getKey() + "=false");
                }
                if (entry.getValue().startsWith("long_")) {
                    long j = ParseUtil.parseLong(entry.getValue().replace("long_", ""), 9223372036854775806L);
                    if (j != 9223372036854775806L) {
                        map3.put(entry.getKey(), Long.valueOf(j));
                        TLog.loge(TAG, b.c(new StringBuilder(), entry.getKey(), "=", j));
                    }
                }
                if (entry.getValue().startsWith("0") || entry.getValue().startsWith("1")) {
                    float f = ParseUtil.parseFloat(entry.getValue(), -1.0f);
                    if (f >= 0.0f && f <= 1.0f) {
                        map2.put(entry.getKey(), Boolean.valueOf(this.computeRandomSample < f));
                        StringBuilder sb = new StringBuilder();
                        sb.append(entry.getKey());
                        sb.append("=");
                        sb.append(this.computeRandomSample < f);
                        TLog.loge(TAG, sb.toString());
                    }
                }
            }
        }
        Switcher.update(map2, map3);
        Switcher.clearWrongDefaultValues(map);
    }

    @Override // com.taobao.metrickit.event.EventSource
    @NonNull
    public int[] dispatchTypes() {
        return new int[]{3};
    }

    @Override // com.taobao.metrickit.event.EventSource
    @NonNull
    public String geTag() {
        return TAG;
    }

    @Override // com.taobao.metrickit.event.EventSource
    public void onStart(MetricContext metricContext) {
        OrangeConfig.getInstance().registerListener(new String[]{NAMESPACE}, new OConfigListener() { // from class: xr1.a
            @Override // com.taobao.orange.OConfigListener
            public final void onConfigUpdate(String str, Map map) {
                this.a.lambda$onStart$16(str, map);
            }
        }, true);
    }

    @Override // com.taobao.metrickit.event.EventSource
    public void onStop() {
    }
}
