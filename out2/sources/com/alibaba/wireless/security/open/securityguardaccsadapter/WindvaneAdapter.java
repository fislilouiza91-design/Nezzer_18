package com.alibaba.wireless.security.open.securityguardaccsadapter;

import android.content.Context;
import android.taobao.windvane.extra.uc.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class WindvaneAdapter {
    private static final boolean DEBUG = false;
    private static final String TAG = "WindvaneAdapter";
    public static Context gContext;

    public static void registerWindVaneListener(Context context) {
        WindvaneListener.WLOG.d("start registerWindVaneListener");
        gContext = context;
        a.addHttpRequestCallback(new WindvaneListener());
    }
}
