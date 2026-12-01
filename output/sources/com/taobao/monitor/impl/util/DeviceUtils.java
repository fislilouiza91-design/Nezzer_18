package com.taobao.monitor.impl.util;

import com.taobao.monitor.impl.common.Global;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DeviceUtils {
    public static int dip2px(int i12) {
        return (int) ((i12 * Global.instance().context().getResources().getDisplayMetrics().density) + 0.5f);
    }
}
