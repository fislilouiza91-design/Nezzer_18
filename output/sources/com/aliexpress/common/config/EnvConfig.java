package com.aliexpress.common.config;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public enum EnvConfig {
    ONLINE(0),
    PREPARE(1),
    TEST(2);

    private final int envMode;

    EnvConfig(int i12) {
        this.envMode = i12;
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

    public static EnvConfig valueOf(int i12) {
        if (i12 != 1) {
            return i12 != 2 ? ONLINE : TEST;
        }
        return PREPARE;
    }
}
