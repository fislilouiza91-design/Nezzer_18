package com.taobao.android.behavir.context;

import com.alibaba.fastjson.JSONObject;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface BHRContext {
    Map<String, Object> getExtMap();

    JSONObject getTaskConfig();

    JSONObject getTriggerEvent();
}
