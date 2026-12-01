package com.ut.mini.behavior.config;

import com.alibaba.analytics.core.config.i;
import com.alibaba.fastjson.JSON;
import java.util.Map;
import ph.e;
import ph.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UTBehaviorConfigListener implements i.b {
    private static final String KEY = "ut_event";
    private static final String KEY_CONFIG_DIR = "config_dir";

    private UTBehaviorConfigListener() {
    }

    public static void init() {
        i.c().e(new UTBehaviorConfigListener());
    }

    private void parseConfig(String str) {
        String str2;
        e.f("UTBehaviorConfigListener", new Object[]{"parseConfig value", str});
        String str3 = "";
        long j = 0;
        if (!m.e(str)) {
            try {
                Map map = (Map) JSON.parseObject(str, Map.class);
                if (map == null || map.size() <= 0) {
                    str2 = "";
                } else {
                    str2 = "" + map.get(KEY_CONFIG_DIR);
                }
                j = m.e(str2) ? 0L : Long.parseLong(str2.substring(str2.lastIndexOf("/") + 1));
                str3 = str2;
            } catch (Exception unused) {
            }
        }
        UTBehaviorConfigMgr.updateConfig(str3, j);
    }

    public String getKey() {
        return KEY;
    }

    public void onChange(String str) {
        parseConfig(str);
    }
}
