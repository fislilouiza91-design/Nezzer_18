package com.alibaba.aliexpress.android.search.core.wind;

import androidx.annotation.Keep;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class RcmdClickResultBeanForServerLogic implements Serializable {
    public JSONObject info;
    public JSONObject jarvisExpInfo;
    public String position;
    public JSONArray templates;
}
