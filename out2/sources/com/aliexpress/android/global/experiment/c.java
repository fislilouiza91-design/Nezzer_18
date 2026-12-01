package com.aliexpress.android.global.experiment;

import com.taobao.orange.OConfigListener;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements OConfigListener {
    public final void onConfigUpdate(String str, Map map) {
        AEGlobalExperimentSDK.c(str, map);
    }
}
