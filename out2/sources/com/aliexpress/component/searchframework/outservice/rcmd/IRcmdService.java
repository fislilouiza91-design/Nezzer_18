package com.aliexpress.component.searchframework.outservice.rcmd;

import ae0.a;
import android.app.Activity;
import com.alibaba.droid.ripper.c;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.component.searchframework.rcmd.detail.DetailStoreRcmdManager;
import com.aliexpress.module.rcmd.service.widget.IRcmdModule;
import java.util.Map;
import ke.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class IRcmdService extends c {
    public abstract IRcmdModule createRcmdModule(String str, f fVar);

    public abstract String getConfigMapString(boolean z);

    public abstract Map<String, String> getRequestParams(JSONObject jSONObject, Activity activity);

    public abstract DetailStoreRcmdManager.a getStoreRcmdBuilder();

    public abstract boolean homeRcmdRequestSplit();

    public abstract void preload(f fVar, String str, Map<String, String> map, a aVar);
}
