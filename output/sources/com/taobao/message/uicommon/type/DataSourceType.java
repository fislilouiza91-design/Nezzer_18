package com.taobao.message.uicommon.type;

import com.aliexpress.module.share.service.ShareConstants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum DataSourceType {
    IM_CHANNEL_ID("2"),
    OFFICAL_CHANNEL_ID("3"),
    WX_CHANNEL_ID("1"),
    OFFICIAL_PRE_ID(ShareConstants.START_EXCEPTION),
    UNKNOWN("-1");

    String sourceType;

    DataSourceType(String str) {
        this.sourceType = str;
    }

    public static DataSourceType typeOf(int i12) {
        if (1 == i12) {
            return WX_CHANNEL_ID;
        }
        if (3 == i12) {
            return OFFICAL_CHANNEL_ID;
        }
        if (2 == i12) {
            return IM_CHANNEL_ID;
        }
        return -3 == i12 ? OFFICIAL_PRE_ID : UNKNOWN;
    }

    public int getIntType() {
        return Integer.parseInt(this.sourceType);
    }

    public String getType() {
        return this.sourceType;
    }

    public static DataSourceType typeOf(String str) {
        if ("1".equals(str)) {
            return WX_CHANNEL_ID;
        }
        if ("3".equals(str)) {
            return OFFICAL_CHANNEL_ID;
        }
        if ("2".equals(str)) {
            return IM_CHANNEL_ID;
        }
        if (ShareConstants.START_EXCEPTION.equals(str)) {
            return OFFICIAL_PRE_ID;
        }
        return UNKNOWN;
    }
}
