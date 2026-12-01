package com.taobao.android.tcrash;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TCrashOrange {
    private static final String ORANGE_NAMESPACE = "CrashReportSwitcher";

    public static class OrangeListener implements OConfigListener {
        private final Context mContext;

        public OrangeListener(Context context) {
            this.mContext = context;
        }

        private void onUpdate(Map<String, String> map) {
            SharedPreferences.Editor editorEdit = this.mContext.getSharedPreferences("CRASH_SDK", 0).edit();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                editorEdit.putString(entry.getKey(), entry.getValue());
            }
            editorEdit.apply();
        }

        @Override // com.taobao.orange.OConfigListener
        public void onConfigUpdate(String str, Map<String, String> map) {
            Map<String, String> configs = OrangeConfig.getInstance().getConfigs(TCrashOrange.ORANGE_NAMESPACE);
            if (configs == null || configs.size() <= 0) {
                return;
            }
            onUpdate(configs);
        }
    }

    private TCrashOrange() {
    }

    public static TCrashOrange create() {
        return new TCrashOrange();
    }

    public void init(Application application) {
        OrangeConfig.getInstance().registerListener(new String[]{ORANGE_NAMESPACE}, new OrangeListener(application), true);
    }
}
