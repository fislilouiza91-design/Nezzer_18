package com.aliexpress.common.config;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public enum EnvConfig {
    ONLINE(0),
    PREPARE(1),
    TEST(2);

    private final int envMode;

    EnvConfig(int i) {
        this.envMode = i;
    }

    public int getEnvMode() {
        return this.envMode;
    }

    public boolean isOnline() {
        return ONLINE.getEnvMode() == getEnvMode();
    }

    public boolean isPrepare() {
        return PREPARE.getEnvMode() == getEnvMode();
    }

    public boolean isTest() {
        return TEST.getEnvMode() == getEnvMode();
    }

    public static EnvConfig valueOf(int i) {
        if (i != 1) {
            return i != 2 ? ONLINE : TEST;
        }
        return PREPARE;
    }
}
