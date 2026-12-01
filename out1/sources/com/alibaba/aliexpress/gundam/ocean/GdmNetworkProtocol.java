package com.alibaba.aliexpress.gundam.ocean;

import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.analytics.core.model.Log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public enum GdmNetworkProtocol {
    https(SplashScreen.track.spmD),
    spdy("1"),
    accs("2"),
    mtop(Log.DEFAULT_PRIORITY);

    private String flag;

    GdmNetworkProtocol(String str) {
        this.flag = str;
    }

    public String getFlag() {
        return this.flag;
    }
}
