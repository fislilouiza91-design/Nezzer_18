package com.taobao.alivfssdk.config;

import com.taobao.orange.OrangeConfig;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AliVfsConfig {
    private static final String ALIVFS_CONFIG_GROUP = "ali_database_es";
    private static final String ALIVFS_CONFIG_USE_KEY_ENCRYPTION = "use_key_encryption";
    private boolean useKeyEncryption;

    public static class SingletonHolder {
        private static AliVfsConfig configInstance = new AliVfsConfig();

        private SingletonHolder() {
        }
    }

    public static AliVfsConfig getInstance() {
        return SingletonHolder.configInstance;
    }

    public boolean useKeyEncryption() {
        return this.useKeyEncryption;
    }

    private AliVfsConfig() {
        this.useKeyEncryption = "true".equals(OrangeConfig.getInstance().getConfig(ALIVFS_CONFIG_GROUP, ALIVFS_CONFIG_USE_KEY_ENCRYPTION, "true"));
    }
}
