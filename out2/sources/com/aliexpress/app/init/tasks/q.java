package com.aliexpress.app.init.tasks;

import com.taobao.orange.OConfigListener;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class q implements OConfigListener {
    public final void onConfigUpdate(String str, Map map) {
        InitSky.registerOrangeListener$lambda$1(str, map);
    }
}
