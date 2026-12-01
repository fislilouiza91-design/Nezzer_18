package com.alibaba.aliexpress.android.search.activate.bean;

import androidx.annotation.Keep;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class ActivateRankListItemBean implements Serializable {
    public JSONObject action;

    @JSONField(name = "image")
    public JSONObject image;
    public boolean isExpose = false;
    public List<JSONObject> querys;

    @JSONField(name = "search_action_url")
    public String searchClkAction;
    public int startX;

    @JSONField(name = "sub_title")
    public JSONObject subTitle;
    public String timestamp;
    public JSONObject utLogMap;
}
