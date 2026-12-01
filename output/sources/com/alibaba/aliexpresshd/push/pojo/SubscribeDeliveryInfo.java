package com.alibaba.aliexpresshd.push.pojo;

import com.alibaba.fastjson.JSONObject;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SubscribeDeliveryInfo implements Serializable {
    public SubscribeDeliveryData data;

    public static class SubscribeDeliveryData implements Serializable {
        public String deliveryStatus;
        public JSONObject materialInfo;
        public TemplateInfo templateInfo;
    }

    public static class TemplateInfo implements Serializable {
        public String name;
        public String url;
        public String version;
    }
}
