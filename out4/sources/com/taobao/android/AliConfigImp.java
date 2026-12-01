package com.taobao.android;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.orange.OrangeConfig;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AliConfigImp implements AliConfigInterface {
    private static final String TAG = "AliConfigImp";
    private static final AliConfigImp sInstance = new AliConfigImp(OrangeConfig.getInstance());
    private final HashMap<AliConfigListener, AliConfigListenerAdapter> mAliConfigListenerAdaptersMap = new HashMap<>();
    private final OrangeConfig mOrangeConfig;

    public AliConfigImp(OrangeConfig orangeConfig) {
        this.mOrangeConfig = orangeConfig;
    }

    public static AliConfigImp getInstance() {
        return sInstance;
    }

    public String getConfig(@NonNull String str, @NonNull String str2, @Nullable String str3) {
        return TextUtils.isEmpty(str2) ? this.mOrangeConfig.getCustomConfig(str, str3) : this.mOrangeConfig.getConfig(str, str2, str3);
    }

    public Map<String, String> getConfigs(@NonNull String str) {
        Map<String, String> configs = this.mOrangeConfig.getConfigs(str);
        Objects.toString(configs);
        return configs;
    }

    public void registerListener(@NonNull String[] strArr, @NonNull AliConfigListener aliConfigListener) {
        synchronized (this.mAliConfigListenerAdaptersMap) {
            try {
                AliConfigListenerAdapter aliConfigListenerAdapter = this.mAliConfigListenerAdaptersMap.get(aliConfigListener);
                if (aliConfigListenerAdapter == null) {
                    aliConfigListenerAdapter = new AliConfigListenerAdapter(aliConfigListener);
                    this.mAliConfigListenerAdaptersMap.put(aliConfigListener, aliConfigListenerAdapter);
                }
                this.mOrangeConfig.registerListener(strArr, aliConfigListenerAdapter, false);
                Arrays.toString(strArr);
                Objects.toString(aliConfigListener);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void unregisterListener(@NonNull String[] strArr, @NonNull AliConfigListener aliConfigListener) {
        synchronized (this.mAliConfigListenerAdaptersMap) {
            try {
                AliConfigListenerAdapter aliConfigListenerAdapter = this.mAliConfigListenerAdaptersMap.get(aliConfigListener);
                if (aliConfigListenerAdapter != null) {
                    this.mOrangeConfig.unregisterListener(strArr, aliConfigListenerAdapter);
                    this.mAliConfigListenerAdaptersMap.remove(aliConfigListener);
                    Arrays.toString(strArr);
                    Objects.toString(aliConfigListener);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
