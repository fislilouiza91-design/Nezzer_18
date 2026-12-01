package com.aidc.immortal;

import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p implements OConfigListener {
    @Override // com.taobao.orange.OConfigListener
    public final void onConfigUpdate(String str, Map<String, String> map) {
        q qVar = q.a.f8387a;
        try {
            String config = OrangeConfig.getInstance().getConfig(BaseMonitor.MODULE, "monitor_switch", String.valueOf(true));
            String config2 = OrangeConfig.getInstance().getConfig(BaseMonitor.MODULE, "global_switch", String.valueOf(false));
            String config3 = OrangeConfig.getInstance().getConfig(BaseMonitor.MODULE, "sync_switch", String.valueOf(false));
            String config4 = OrangeConfig.getInstance().getConfig(BaseMonitor.MODULE, "work_switch", String.valueOf(false));
            String config5 = OrangeConfig.getInstance().getConfig(BaseMonitor.MODULE, "sync_start_switch", String.valueOf(false));
            String config6 = OrangeConfig.getInstance().getConfig(BaseMonitor.MODULE, "throttled_switch", String.valueOf(true));
            String config7 = OrangeConfig.getInstance().getConfig(BaseMonitor.MODULE, "delay_switch", String.valueOf(true));
            String config8 = OrangeConfig.getInstance().getConfig(BaseMonitor.MODULE, "cancel_switch", String.valueOf(true));
            String config9 = OrangeConfig.getInstance().getConfig(BaseMonitor.MODULE, "cancel_all_switch", String.valueOf(false));
            String config10 = OrangeConfig.getInstance().getConfig(BaseMonitor.MODULE, "notification_switch", String.valueOf(true));
            String config11 = OrangeConfig.getInstance().getConfig(BaseMonitor.MODULE, "work_black_list", "honor;huawei;samsung;29;31;32");
            long j12 = Long.parseLong(OrangeConfig.getInstance().getConfig(BaseMonitor.MODULE, "delay_time", String.valueOf(3600L)));
            long j13 = Long.parseLong(OrangeConfig.getInstance().getConfig(BaseMonitor.MODULE, "throttled_interval", String.valueOf(30L)));
            long j14 = Long.parseLong(OrangeConfig.getInstance().getConfig(BaseMonitor.MODULE, "throttled_count", String.valueOf(3L)));
            long j15 = Long.parseLong(OrangeConfig.getInstance().getConfig(BaseMonitor.MODULE, "sync_interval", String.valueOf(60L)));
            long j16 = Long.parseLong(OrangeConfig.getInstance().getConfig(BaseMonitor.MODULE, "work_interval", String.valueOf(30L)));
            q.a(qVar, "global_switch", Boolean.valueOf(Boolean.parseBoolean(config2)));
            q.a(qVar, "sync_switch", Boolean.valueOf(Boolean.parseBoolean(config3)));
            q.a(qVar, "monitor_switch", Boolean.valueOf(Boolean.parseBoolean(config)));
            q.a(qVar, "work_switch", Boolean.valueOf(Boolean.parseBoolean(config4)));
            q.a(qVar, "sync_start_switch", Boolean.valueOf(Boolean.parseBoolean(config5)));
            q.a(qVar, "throttled_switch", Boolean.valueOf(Boolean.parseBoolean(config6)));
            q.a(qVar, "delay_switch", Boolean.valueOf(Boolean.parseBoolean(config7)));
            q.a(qVar, "cancel_switch", Boolean.valueOf(Boolean.parseBoolean(config8)));
            q.a(qVar, "cancel_all_switch", Boolean.valueOf(Boolean.parseBoolean(config9)));
            q.a(qVar, "notification_switch", Boolean.valueOf(Boolean.parseBoolean(config10)));
            q.a(qVar, "delay_time", Long.valueOf(j12));
            q.a(qVar, "sync_interval", Long.valueOf(j15));
            q.a(qVar, "work_interval", Long.valueOf(j16));
            q.a(qVar, "throttled_interval", Long.valueOf(j13));
            q.a(qVar, "throttled_count", Long.valueOf(j14));
            q.a(qVar, "honor;huawei;samsung;29;31;32", config11);
        } catch (Exception e12) {
            KLog.d("RemoteConfig", "[onConfigUpdate] error.", e12, new Object[0]);
        }
    }
}
