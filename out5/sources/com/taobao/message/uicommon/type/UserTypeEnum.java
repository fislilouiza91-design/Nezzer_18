package com.taobao.message.uicommon.type;

import com.taobao.tao.image.ImageStrategyConfig;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum UserTypeEnum {
    general(0, "general"),
    shop(1, ImageStrategyConfig.SHOP),
    official(4, "official"),
    customer(-1, "customer"),
    flexible(5, "flexible");

    private final int key;
    private final String name;

    UserTypeEnum(int i, String str) {
        this.key = i;
        this.name = str;
    }

    public int getKey() {
        return this.key;
    }

    public String getName() {
        return this.name;
    }
}
