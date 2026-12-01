package com.alibaba.aliexpress.android.search.activate.event;

import androidx.annotation.Keep;
import com.alibaba.fastjson.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class EventSearchDoorRefresh {
    public boolean needServerRefresh;
    public JSONObject refreshMod;

    public EventSearchDoorRefresh(JSONObject jSONObject, boolean z10) {
        this.refreshMod = jSONObject;
        this.needServerRefresh = z10;
    }
}
