package com.alibaba.sdk.android.media.utils;

import com.uc.webview.export.extension.SettingKeys;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public enum NetState {
    NET_NO("no", 0),
    NET_2G("2g", 102400),
    NET_3G("3g", SettingKeys.CREATE_FLAG_RENDER_STRATEGY_ONLY_VALID_ONCE),
    NET_4G("4g", 1048576),
    NET_WIFI("wifi", 4194304);

    private String format;
    private int length;

    NetState(String str, int i12) {
        this.format = str;
        this.length = i12;
    }

    public String getFormat() {
        return this.format;
    }

    public int getLength() {
        return this.length;
    }
}
