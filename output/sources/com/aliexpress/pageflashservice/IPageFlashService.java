package com.aliexpress.pageflashservice;

import com.alibaba.droid.ripper.c;
import com.alibaba.fastjson.JSONObject;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class IPageFlashService extends c {
    public abstract boolean enableGetRequestParam();

    public abstract boolean enableLocalDataFromNet();

    public abstract void preLoadBatchForBiz(String str, JSONObject jSONObject);

    public abstract void saveLocalDataForBiz(String str, JSONObject jSONObject);

    public abstract void saveLocalDataForBiz(String str, JSONObject jSONObject, String str2, HashMap<String, Object> map);

    public abstract void saveLocalDataFromNetIfNeed(JSONObject jSONObject, String str, String str2);

    public abstract void saveLocalDataFromNetIfNeed(JSONObject jSONObject, String str, String str2, Map<String, String> map);
}
