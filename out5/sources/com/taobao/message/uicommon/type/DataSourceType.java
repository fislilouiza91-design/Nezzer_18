package com.taobao.message.uicommon.type;

import org.android.agoo.message.MessageService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum DataSourceType {
    IM_CHANNEL_ID("2"),
    OFFICAL_CHANNEL_ID(MessageService.MSG_DB_NOTIFY_DISMISS),
    WX_CHANNEL_ID("1"),
    OFFICIAL_PRE_ID("-3"),
    UNKNOWN("-1");

    String sourceType;

    DataSourceType(String str) {
        this.sourceType = str;
    }

    public static DataSourceType typeOf(int i) {
        if (1 == i) {
            return WX_CHANNEL_ID;
        }
        if (3 == i) {
            return OFFICAL_CHANNEL_ID;
        }
        if (2 == i) {
            return IM_CHANNEL_ID;
        }
        return -3 == i ? OFFICIAL_PRE_ID : UNKNOWN;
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
        if (MessageService.MSG_DB_NOTIFY_DISMISS.equals(str)) {
            return OFFICAL_CHANNEL_ID;
        }
        if ("2".equals(str)) {
            return IM_CHANNEL_ID;
        }
        if ("-3".equals(str)) {
            return OFFICIAL_PRE_ID;
        }
        return UNKNOWN;
    }
}
