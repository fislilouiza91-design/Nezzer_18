package com.aliexpress.module.share.service.pojo;

import com.alibaba.fastjson.JSONObject;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ShareActivityPlayResp implements Serializable {
    public ActivityTemplateData data;
    public String msg;

    public static class ActivityTemplateData implements Serializable {
        public JSONObject data;
        public String shareActivityType;
        public String userStatus;
    }
}
