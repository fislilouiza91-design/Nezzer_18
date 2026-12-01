package com.aliexpress.module.aekernel.adapter.network;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public enum EnvConfig {
    ONLINE(0),
    PREPARE(1),
    TEST(2),
    PREPARE_HZ(3),
    PREPARE_RU(4),
    PREPARE_GE(5),
    PREPARE_EU(6),
    PREPARE_US(7),
    TEST_ALIPAY(8),
    PREPARE_LITTLE(9),
    PREPARE_US_EAST(10);

    private int envMode;

    EnvConfig(int i12) {
        this.envMode = i12;
    }

    public int getEnvMode() {
        return this.envMode;
    }
}
