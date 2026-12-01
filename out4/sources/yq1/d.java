package yq1;

import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.taobao.analysis.v3.Constants;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.OrangeConfigListener;
import dr1.h;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements OrangeConfigListener {
    public final /* synthetic */ a a;

    public d(a aVar) {
        this.a = aVar;
    }

    public final void onConfigUpdate(String str) {
        OrangeConfig orangeConfig = OrangeConfig.getInstance();
        String str2 = h.a;
        String config = orangeConfig.getConfig("android_update", "update_enabled_interceptor", "");
        boolean zEquals = TextUtils.equals(config, "false");
        a aVar = this.a;
        if (zEquals || TextUtils.equals(config, "true")) {
            PreferenceManager.getDefaultSharedPreferences(aVar.a).edit().putString("update_enabled_interceptor", config).apply();
        }
        String config2 = OrangeConfig.getInstance().getConfig("android_update", "update_dialog_ui_v2", "true");
        if (!TextUtils.isEmpty(config2)) {
            PreferenceManager.getDefaultSharedPreferences(aVar.a).edit().putString("update_dialog_ui_v2", config2).apply();
        }
        String config3 = OrangeConfig.getInstance().getConfig("android_update", "flexa_enabled", "true");
        if (TextUtils.equals(config3, "false") || TextUtils.equals(config3, "true")) {
            aVar.a.getSharedPreferences("dynamic_features_config", 0).edit().putBoolean("flexa_enabled_" + or1.c.b(), Boolean.parseBoolean(config3)).apply();
        }
        String config4 = OrangeConfig.getInstance().getConfig("android_update", "disableFeatures", "");
        if (!TextUtils.isEmpty(config4)) {
            aVar.a.getSharedPreferences("dynamic_features_config", 0).edit().putString("disableFeatures_" + or1.c.b(), config4).apply();
        }
        String config5 = OrangeConfig.getInstance().getConfig("android_update", "download_feature_enabled", "true");
        if (TextUtils.equals(config5, "false") || TextUtils.equals(config5, "true")) {
            aVar.a.getSharedPreferences("dynamic_features_config", 0).edit().putBoolean("download_feature_enabled_" + or1.c.b(), Boolean.parseBoolean(config5)).apply();
        }
        String config6 = OrangeConfig.getInstance().getConfig("android_update", "merge_history_feature_enabled", "true");
        if (TextUtils.equals(config6, "false") || TextUtils.equals(config6, "true")) {
            aVar.a.getSharedPreferences("dynamic_features_config", 0).edit().putBoolean("merge_history_feature_enabled_" + or1.c.b(), Boolean.parseBoolean(config6)).apply();
        }
        String config7 = OrangeConfig.getInstance().getConfig("android_update", "features_should_remote_download", "");
        if (!TextUtils.isEmpty(config7)) {
            aVar.a.getSharedPreferences("dynamic_features_config", 0).edit().putStringSet("features_should_remote_download_" + or1.c.b(), new HashSet(Arrays.asList(config7.split(Constants.Symbol.COMMA)))).apply();
        }
        String config8 = OrangeConfig.getInstance().getConfig("android_update", "disable_feature_download", "");
        if (TextUtils.isEmpty(config8)) {
            return;
        }
        aVar.a.getSharedPreferences("dynamic_features_config", 0).edit().putBoolean("disable_feature_download_" + or1.c.b(), Boolean.parseBoolean(config8)).apply();
    }
}
